package com.nazlicanmustu.guvence.controller;

import com.nazlicanmustu.guvence.entity.Kullanici;
import com.nazlicanmustu.guvence.repository.KullaniciRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class KayitController {

    private final KullaniciRepository kullaniciRepository;
    private final PasswordEncoder sifreleme;

    public KayitController(KullaniciRepository kullaniciRepository,
                           PasswordEncoder sifreleme) {
        this.kullaniciRepository = kullaniciRepository;
        this.sifreleme = sifreleme;
    }

    @GetMapping("/kayit")
    public String kayitSayfasi() {
        return "kayit";
    }

    @GetMapping("/giris")
    public String girisSayfasi() {
        return "giris";
    }

    @PostMapping("/kayit")
    public String kayitOl(@RequestParam String kullaniciAdi,
                          @RequestParam String eposta,
                          @RequestParam String sifre,
                          Model model) {

        kullaniciAdi = kullaniciAdi.trim().toLowerCase();
        eposta = eposta.trim().toLowerCase();

        if (kullaniciAdi.length() < 3 || kullaniciAdi.length() > 30
                || kullaniciAdi.contains(" ") || kullaniciAdi.contains("@")) {
            model.addAttribute("hata", "Kullanici adi 3-30 karakter olmali; bosluk ve @ icermemeli.");
            return "kayit";
        }

        if (kullaniciRepository.existsByKullaniciAdi(kullaniciAdi)) {
            model.addAttribute("hata", "Bu kullanici adi zaten kayitli.");
            return "kayit";
        }

        if (eposta.isBlank() || !eposta.contains("@")) {
            model.addAttribute("hata", "Gecerli bir e-posta yazin.");
            return "kayit";
        }

        if (kullaniciRepository.existsByEposta(eposta)) {
            model.addAttribute("hata", "Bu e-posta zaten kayitli.");
            return "kayit";
        }

        if (sifre == null || sifre.length() < 8) {
            model.addAttribute("hata", "Sifre en az 8 karakter olmali.");
            return "kayit";
        }

        String sifreHash = sifreleme.encode(sifre);
        Kullanici kullanici = new Kullanici(kullaniciAdi, eposta, sifreHash, "KULLANICI");
        kullaniciRepository.save(kullanici);

        return "redirect:/giris";
    }
}
