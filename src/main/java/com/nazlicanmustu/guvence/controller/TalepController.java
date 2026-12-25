package com.nazlicanmustu.guvence.controller;

import java.security.Principal;
import java.util.List;
import java.util.Base64;
import java.io.IOException;

import com.nazlicanmustu.guvence.entity.Kullanici;
import com.nazlicanmustu.guvence.entity.Talep;
import com.nazlicanmustu.guvence.entity.Urun;
import com.nazlicanmustu.guvence.repository.KullaniciRepository;
import com.nazlicanmustu.guvence.repository.TalepRepository;
import com.nazlicanmustu.guvence.repository.UrunRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class TalepController {

    private final KullaniciRepository kullaniciRepository;
    private final UrunRepository urunRepository;
    private final TalepRepository talepRepository;

    public TalepController(KullaniciRepository kullaniciRepository,
                           UrunRepository urunRepository,
                           TalepRepository talepRepository) {
        this.kullaniciRepository = kullaniciRepository;
        this.urunRepository = urunRepository;
        this.talepRepository = talepRepository;
    }

    @GetMapping("/talepler")
    public String taleplerim(Model model, Principal principal) {
        Kullanici kullanici = kullaniciRepository
                .findByEposta(principal.getName()).orElse(null);

        if (kullanici == null) {
            return "redirect:/giris";
        }

        List<Urun> urunler = urunRepository.findByKullanici(kullanici);
        List<Talep> talepler = talepRepository.findByUrunKullanici(kullanici);

        model.addAttribute("urunler", urunler);
        model.addAttribute("talepler", talepler);

        return "talepler";
    }

    @PostMapping("/talepler")
    public String talepOlustur(@RequestParam Long urunId,
                               @RequestParam String tur,
                               @RequestParam String gerekce,
                               @RequestParam(required = false) MultipartFile fotograf,
                               Principal principal) {

        Kullanici kullanici = kullaniciRepository
                .findByEposta(principal.getName()).orElse(null);
        Urun urun = urunRepository.findById(urunId).orElse(null);

        if (kullanici == null || urun == null || urun.getKullanici() == null) {
            return "redirect:/talepler";
        }

        if (!urun.getKullanici().getId().equals(kullanici.getId())) {
            return "redirect:/talepler";
        }

        if (!tur.equals("IADE") && !tur.equals("DEGISIM")
                && !tur.equals("ONARIM")) {
            return "redirect:/talepler";
        }

        if (gerekce.isBlank() || gerekce.length() > 1000) {
            return "redirect:/talepler?hata=gerekce";
        }

        Talep talep = new Talep(urun, tur, gerekce.trim());

        if (fotograf != null && !fotograf.isEmpty()) {
            String turu = fotograf.getContentType();
            if (fotograf.getSize() > 1_000_000
                    || (!"image/jpeg".equals(turu) && !"image/png".equals(turu))) {
                return "redirect:/talepler?hata=fotograf";
            }
            try {
                String veri = Base64.getEncoder().encodeToString(fotograf.getBytes());
                talep.setFotograf("data:" + turu + ";base64," + veri);
            } catch (IOException e) {
                return "redirect:/talepler?hata=fotograf";
            }
        }

        talepRepository.save(talep);

        return "redirect:/talepler";
    }
}
