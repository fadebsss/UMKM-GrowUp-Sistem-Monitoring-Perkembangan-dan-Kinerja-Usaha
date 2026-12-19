package com.growup.controller;
import com.growup.model.Business;
import com.growup.model.User;
import com.growup.repo.BusinessRepo;
import com.growup.repo.UserRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller public class AuthController{
private final UserRepo users;
private final BusinessRepo businesses;
private final PasswordEncoder enc;
public AuthController(UserRepo u,BusinessRepo b,PasswordEncoder e){users=u;businesses=b;enc=e;}
@GetMapping({"/","/login"}) String login(){return "login";}
@PostMapping("/login") String signin(@RequestParam String email,@RequestParam String password,HttpSession s,Model m){User u=users.findByEmail(email.trim()).orElse(null);if(u==null||!enc.matches(password,u.getPassword())){m.addAttribute("error","Email atau password salah.");return "login";}s.setAttribute("uid",u.getId());s.setAttribute("name",u.getName());s.setAttribute("role",u.getRole());return "redirect:"+ (u.getRole().equals("ADMIN")?"/admin/dashboard":"/client/dashboard");}
@GetMapping("/register") String register(){return "register";}
@PostMapping("/register") String create(@RequestParam String name,@RequestParam String email,@RequestParam String password,@RequestParam String businessName,@RequestParam String category,@RequestParam String city,@RequestParam(required=false) String description,Model m){if(password.length()<6){m.addAttribute("error","Password minimal 6 karakter.");return "register";}if(users.findByEmail(email).isPresent()){m.addAttribute("error","Email sudah digunakan.");return "register";}User user=users.save(new User(name,email,enc.encode(password),"CLIENT"));businesses.save(new Business(user,businessName.trim(),category,city.trim(),description==null||description.isBlank()?"Usaha berdasarkan opsi Asia dan UMKM lokal.":description.trim()));m.addAttribute("success","Pendaftaran berhasil. Silakan login.");return "login";}
@GetMapping("/logout") String logout(HttpSession s){s.invalidate();return "redirect:/login";}
}