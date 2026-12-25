package com.nazlicanmustu.guvence.controller;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

import com.nazlicanmustu.guvence.entity.Firma;
import com.nazlicanmustu.guvence.entity.Kullanici;
import com.nazlicanmustu.guvence.entity.Urun;
import com.nazlicanmustu.guvence.repository.FirmaRepository;
import com.nazlicanmustu.guvence.repository.KullaniciRepository;
import com.nazlicanmustu.guvence.repository.UrunRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AnaSayfaController {

    private final FirmaRepository firmaRepository;
    private final UrunRepository urunRepository;
    private final KullaniciRepository kullaniciRepository;

    public AnaSayfaController(FirmaRepository firmaRepository,
                              UrunRepository urunRepository,
                              KullaniciRepository kullaniciRepository) {
        this.firmaRepository = firmaRepository;
        this.urunRepository = urunRepository;
        this.kullaniciRepository = kullaniciRepository;
    }

    @GetMapping("/")
    public String anaSayfa(Model model, Principal principal) {
        String eposta = principal.getName();
        Kullanici kullanici = kullaniciRepository.findByEposta(eposta).orElse(null);

        if (kullanici == null) {
            return "redirect:/giris";
        }

        if ("FIRMA".equals(kullanici.getRol())) {
            return "redirect:/firma/talepler";
        }

        List<Firma> firmalar = firmaRepository.findAll();
        List<Urun> urunler = urunRepository.findByKullanici(kullanici);

        model.addAttribute("firmalar", firmalar);
        model.addAttribute("urunler", urunler);

        return "index";
    }

    @PostMapping("/urunler")
    public String urunEkle(@RequestParam String ad,
                           @RequestParam String satinAlmaTarihi,
                           @RequestParam String garantiBitisTarihi,
                           @RequestParam Long firmaId,
                           Principal principal) {

        Kullanici kullanici = kullaniciRepository
                .findByEposta(principal.getName()).orElse(null);
        Firma firma = firmaRepository.findById(firmaId).orElse(null);

        if (kullanici == null || firma == null) {
            return "redirect:/";
        }

        LocalDate satinAlma = LocalDate.parse(satinAlmaTarihi);
        LocalDate garantiBitis = LocalDate.parse(garantiBitisTarihi);

        if (satinAlma.isAfter(LocalDate.now())
                || garantiBitis.isBefore(satinAlma)) {
            return "redirect:/?hata=tarih";
        }

        Urun urun = new Urun(ad, satinAlma, garantiBitis, firma);
        urun.setKullanici(kullanici);
        urunRepository.save(urun);

        return "redirect:/";
    }
}
