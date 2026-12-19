package com.growup.controller;
import com.growup.model.*; import com.growup.repo.*; import jakarta.servlet.http.HttpSession; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*; import java.util.*;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
@Controller public class PagesController{
private final UserRepo users;private final BusinessRepo businesses;private final EntryRepo entries;
public PagesController(UserRepo u,BusinessRepo b,EntryRepo e){users=u;businesses=b;entries=e;}
List<Business> owned(HttpSession s){return businesses.findByOwnerId((Long)s.getAttribute("uid"));}
List<Entry> rows(List<Business> b){return b.isEmpty()?List.of():entries.findByBusinessIdInOrderByEntryDateDesc(b.stream().map(Business::getId).toList());}
double sum(List<Entry> e,String type){return e.stream().filter(x->x.getType().equals(type)).mapToDouble(Entry::getAmount).sum();}
String rupiah(double value){
    DecimalFormatSymbols symbols=new DecimalFormatSymbols(new Locale("id","ID"));
    symbols.setGroupingSeparator('.');
    symbols.setDecimalSeparator(',');
    DecimalFormat format=new DecimalFormat("Rp #,##0",symbols);
    format.setMaximumFractionDigits(0);
    format.setGroupingUsed(true);
    return format.format(Math.round(value));
}
@GetMapping("/client/dashboard") String client(HttpSession s,Model m){var b=owned(s);var e=rows(b);double i=sum(e,"PENJUALAN"),o=sum(e,"PENGELUARAN");m.addAttribute("userName",s.getAttribute("name"));m.addAttribute("businesses",b);m.addAttribute("entries",e.stream().limit(6).toList());m.addAttribute("income",i);m.addAttribute("expense",o);m.addAttribute("profit",i-o);return "client-dashboard";}
@GetMapping("/client/usaha") String usaha(HttpSession s,Model m){m.addAttribute("businesses",owned(s));return "business";}
@GetMapping("/client/transaksi") String transaksi(HttpSession s,Model m){m.addAttribute("businesses",owned(s));m.addAttribute("entries",rows(owned(s)));return "transactions";}
@GetMapping("/client/laporan") String laporan(HttpSession s,Model m){
    var businessesOwned=owned(s);
    var entries=rows(businessesOwned);
    double income=sum(entries,"PENJUALAN");
    double expense=sum(entries,"PENGELUARAN");
    m.addAttribute("incomeText",rupiah(income));
    m.addAttribute("expenseText",rupiah(expense));
    m.addAttribute("profitText",rupiah(income-expense));
    m.addAttribute("entryCount",entries.size());
    m.addAttribute("incomeCount",entries.stream().filter(x->"PENJUALAN".equals(x.getType())).count());
    m.addAttribute("expenseCount",entries.stream().filter(x->"PENGELUARAN".equals(x.getType())).count());

    List<Map<String,Object>> reportEntries=new ArrayList<>();
    for(Entry entry:entries){
        Map<String,Object> row=new LinkedHashMap<>();
        row.put("date",entry.getEntryDate());
        row.put("business",entry.getBusiness().getName());
        row.put("title",entry.getTitle());
        row.put("type",entry.getType());
        row.put("amount",rupiah(entry.getAmount()));
        row.put("notes",entry.getNotes()==null||entry.getNotes().isBlank()?"-":entry.getNotes());
        reportEntries.add(row);
    }
    m.addAttribute("reportEntries",reportEntries);

    List<Map<String,Object>> businessSummaries=new ArrayList<>();
    for(Business business:businessesOwned){
        var businessEntries=entries.stream().filter(x->x.getBusiness().getId().equals(business.getId())).toList();
        double businessIncome=sum(businessEntries,"PENJUALAN");
        double businessExpense=sum(businessEntries,"PENGELUARAN");
        Map<String,Object> row=new LinkedHashMap<>();
        row.put("name",business.getName());
        row.put("income",rupiah(businessIncome));
        row.put("expense",rupiah(businessExpense));
        row.put("profit",rupiah(businessIncome-businessExpense));
        businessSummaries.add(row);
    }
    m.addAttribute("businessSummaries",businessSummaries);
    return "report";
}
@GetMapping("/admin/dashboard") String admin(Model m){var b=businesses.findAll();var e=entries.findAll();double i=sum(e,"PENJUALAN"),o=sum(e,"PENGELUARAN");m.addAttribute("businesses",b);m.addAttribute("entries",e);m.addAttribute("income",i);m.addAttribute("expense",o);m.addAttribute("clients",users.countByRole("CLIENT"));return "admin-dashboard";}
@GetMapping("/admin/umkm") String umkm(Model m){m.addAttribute("businesses",businesses.findAll());return "admin-businesses";}
@GetMapping("/admin/users") String user(Model m){m.addAttribute("users",users.findAll());return "admin-users";}
@PostMapping("/client/usaha/add") String addBusiness(HttpSession s,@RequestParam String name,@RequestParam String category,@RequestParam String city,@RequestParam(required=false) String description){var user=users.findById((Long)s.getAttribute("uid")).orElseThrow();businesses.save(new com.growup.model.Business(user,name,category,city,description==null||description.isBlank()?"Usaha UMKM khas Asia dan lokal.":description));return "redirect:/client/usaha";}
}