package com.nazlicanmustu.guvence.controller;

import java.security.Principal;
import java.util.List;

import com.nazlicanmustu.guvence.entity.Firma;
import com.nazlicanmustu.guvence.entity.Kullanici;
import com.nazlicanmustu.guvence.entity.Talep;
import com.nazlicanmustu.guvence.repository.KullaniciRepository;
import com.nazlicanmustu.guvence.repository.TalepRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FirmaTalepController {

    private final KullaniciRepository kullaniciRepository;
    private final TalepRepository talepRepository;

    public FirmaTalepController(KullaniciRepository kullaniciRepository,
                                TalepRepository talepRepository) {
        this.kullaniciRepository = kullaniciRepository;
        this.talepRepository = talepRepository;
    }

    @GetMapping("/firma/talepler")
    public String firmaTalepleri(Model model, Principal principal) {
        Kullanici kullanici = kullaniciRepository
                .findByEposta(principal.getName()).orElse(null);

        if (kullanici == null || kullanici.getFirma() == null) {
            return "redirect:/";
        }

        Firma firma = kullanici.getFirma();
        List<Talep> talepler = talepRepository.findByUrunFirma(firma);

        model.addAttribute("firma", firma);
        model.addAttribute("talepler", talepler);

        return "firma-talepler";
    }

    @PostMapping("/firma/talepler/durum")
    public String durumDegistir(@RequestParam Long talepId,
                                @RequestParam String durum,
                                @RequestParam(required = false) String firmaNotu,
                                Principal principal) {

        Kullanici kullanici = kullaniciRepository
                .findByEposta(principal.getName()).orElse(null);
        Talep talep = talepRepository.findById(talepId).orElse(null);

        if (kullanici == null || kullanici.getFirma() == null || talep == null) {
            return "redirect:/firma/talepler";
        }

        Long firmaId = kullanici.getFirma().getId();
        Long talepFirmaId = talep.getUrun().getFirma().getId();

        if (!firmaId.equals(talepFirmaId)) {
            return "redirect:/firma/talepler";
        }

        if (!durum.equals("INCELEMEDE")
                && !durum.equals("EK_BELGE")
                && !durum.equals("KABUL")
                && !durum.equals("RED")) {
            return "redirect:/firma/talepler";
        }

        if (firmaNotu != null && firmaNotu.length() > 500) {
            return "redirect:/firma/talepler";
        }

        talep.setDurum(durum);
        talep.setFirmaNotu(firmaNotu == null ? "" : firmaNotu.trim());
        talepRepository.save(talep);

        return "redirect:/firma/talepler";
    }
}
