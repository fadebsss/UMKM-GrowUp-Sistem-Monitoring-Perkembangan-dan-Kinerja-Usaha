
package com.growup.config;

import com.growup.model.*;
import com.growup.repo.*;
import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class Seed {

    @Bean
    CommandLineRunner loadSeedData(
            UserRepo ur,
            BusinessRepo br,
            EntryRepo er,
            PasswordEncoder enc) {

        return args -> {
            ur.findByEmail("admin@growup.test").orElseGet(() ->
                    ur.save(new User("Administrator", "admin@growup.test",
                            enc.encode("admin123"), "ADMIN")));
            User andi = ur.findByEmail("andi@growup.test").orElseGet(() ->
                    ur.save(new User("Andi Pratama", "andi@growup.test",
                            enc.encode("client123"), "CLIENT")));
            User siti = ur.findByEmail("siti@growup.test").orElseGet(() ->
                    ur.save(new User("Siti Rahma", "siti@growup.test",
                            enc.encode("client123"), "CLIENT")));
            User ria = ur.findByEmail("ria@growup.test").orElseGet(() ->
                    ur.save(new User("Ria Kusuma", "ria@growup.test",
                            enc.encode("client123"), "CLIENT")));

            Business kopi = br.findByName("Kedai Kopi Andalan")
                    .orElseGet(() -> br.save(new Business(andi,
                            "Kedai Kopi Andalan", "Kuliner", "Makassar",
                            "Kedai kopi dan minuman kekinian.")));
            Business craft = br.findByName("Nusa Craft")
                    .orElseGet(() -> br.save(new Business(siti,
                            "Nusa Craft", "Kerajinan", "Parepare",
                            "Produk kerajinan lokal dan souvenir.")));
            Business fashion = br.findByName("Gaya Lokal")
                    .orElseGet(() -> br.save(new Business(ria,
                            "Gaya Lokal", "Fashion", "Makassar",
                            "Butik pakaian dan aksesoris buatan UMKM lokal.")));
            br.findByName("Warung Makan Nusantara")
                    .orElseGet(() -> br.save(new Business(andi,
                            "Warung Makan Nusantara", "Kuliner", "Makassar",
                            "Makanan rumahan, catering harian, dan pesanan acara.")));
            br.findByName("Toko Sayur Segar")
                    .orElseGet(() -> br.save(new Business(andi,
                            "Toko Sayur Segar", "Sembako", "Makassar",
                            "Toko sayur, buah, dan bahan pokok kebutuhan sehari-hari.")));
            br.findByName("Batik Nusantara")
                    .orElseGet(() -> br.save(new Business(siti,
                            "Batik Nusantara", "Kerajinan", "Parepare",
                            "Pakaian dan souvenir batik khas Indonesia.")));
            br.findByName("Rias Pengantin Indonesia")
                    .orElseGet(() -> br.save(new Business(ria,
                            "Rias Pengantin Indonesia", "Jasa", "Makassar",
                            "Jasa rias pengantin dan acara adat Indonesia.")));
            br.findByName("Warung Ramen Nusantara")
                    .orElseGet(() -> br.save(new Business(andi,
                            "Warung Ramen Nusantara", "Kuliner", "Makassar",
                            "Ramen khas Jepang dengan cita rasa lokal Indonesia.")));
            br.findByName("Korean Fried Chicken")
                    .orElseGet(() -> br.save(new Business(andi,
                            "Korean Fried Chicken", "Kuliner", "Makassar",
                            "Ayam goreng Korea dengan berbagai pilihan saus.")));
            br.findByName("Thai Street Food")
                    .orElseGet(() -> br.save(new Business(andi,
                            "Thai Street Food", "Kuliner", "Makassar",
                            "Jajanan Thailand seperti tom yum dan mango sticky rice.")));
            br.findByName("Dimsum Mandarin")
                    .orElseGet(() -> br.save(new Business(andi,
                            "Dimsum Mandarin", "Kuliner", "Makassar",
                            "Dim sum kukus dan goreng untuk acara maupun harian.")));
            br.findByName("Batik Pekalongan")
                    .orElseGet(() -> br.save(new Business(siti,
                            "Batik Pekalongan", "Kerajinan", "Pekalongan",
                            "Batik tulis dan batik cap khas Indonesia.")));
            br.findByName("Seoul Fashion Store")
                    .orElseGet(() -> br.save(new Business(siti,
                            "Seoul Fashion Store", "Fashion", "Makassar",
                            "Pakaian dan aksesoris bergaya Korea.")));
            br.findByName("Tokyo Bento")
                    .orElseGet(() -> br.save(new Business(siti,
                            "Tokyo Bento", "Kuliner", "Makassar",
                            "Bento Jepang lengkap untuk makan siang dan pesanan.")));
            br.findByName("Henna Arabia")
                    .orElseGet(() -> br.save(new Business(ria,
                            "Henna Arabia", "Jasa", "Makassar",
                            "Jasa seni henna untuk acara pernikahan dan festival.")));
            br.findByName("K-Beauty Shop")
                    .orElseGet(() -> br.save(new Business(ria,
                            "K-Beauty Shop", "Kosmetik", "Makassar",
                            "Perawatan dan kosmetik inspirasi Korea.")));
            br.findByName("Toko Rempah India")
                    .orElseGet(() -> br.save(new Business(ria,
                            "Toko Rempah India", "Sembako", "Makassar",
                            "Rempah dan bahan masakan khas India.")));

            if (er.count() == 0) {
                er.save(new Entry(kopi, "PENJUALAN",
                        "Penjualan kopi harian", 1850000,
                        LocalDate.now().minusDays(1), "Penjualan kedai"));
                er.save(new Entry(kopi, "PENJUALAN",
                        "Pesanan kantor", 2750000,
                        LocalDate.now().minusDays(3), "55 cup"));
                er.save(new Entry(kopi, "PENGELUARAN",
                        "Pembelian bahan baku", 850000,
                        LocalDate.now().minusDays(2), "Kopi, susu, gula"));
                er.save(new Entry(kopi, "PENGELUARAN",
                        "Biaya operasional", 400000,
                        LocalDate.now().minusDays(5), "Listrik dan kemasan"));

                er.save(new Entry(craft, "PENJUALAN",
                        "Penjualan souvenir", 1250000,
                        LocalDate.now().minusDays(1), "Penjualan online"));
                er.save(new Entry(craft, "PENGELUARAN",
                        "Bahan kerajinan", 450000,
                        LocalDate.now().minusDays(4), "Bahan produksi"));

                er.save(new Entry(fashion, "PENJUALAN",
                        "Penjualan paket lebaran", 3200000,
                        LocalDate.now().minusDays(2), "Pesanan 20 produk"));
                er.save(new Entry(fashion, "PENGELUARAN",
                        "Pembelian kain dan aksesoris", 980000,
                        LocalDate.now().minusDays(6), "Stok produksi"));
            }
        };
    }

}
