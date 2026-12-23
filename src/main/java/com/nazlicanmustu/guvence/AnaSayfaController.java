package com.nazlicanmustu.guvence;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AnaSayfaController {

    private final FirmaRepository firmaRepository;
    private final UrunRepository urunRepository;

    public AnaSayfaController(FirmaRepository firmaRepository,
                              UrunRepository urunRepository) {
        this.firmaRepository = firmaRepository;
        this.urunRepository = urunRepository;
    }

    @GetMapping("/")
    public String anaSayfa(Model model) {
        model.addAttribute("firmalar", firmaRepository.findAll());
        model.addAttribute("urunler", urunRepository.findAll());
        return "index";
    }

    @PostMapping("/urunler")
    public String urunEkle(
            @RequestParam String ad,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate satinAlmaTarihi,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate garantiBitisTarihi,
            @RequestParam Long firmaId) {

        Firma firma = firmaRepository.findById(firmaId).orElseThrow();
        urunRepository.save(new Urun(ad, satinAlmaTarihi,
                garantiBitisTarihi, firma));
        return "redirect:/";
    }
}