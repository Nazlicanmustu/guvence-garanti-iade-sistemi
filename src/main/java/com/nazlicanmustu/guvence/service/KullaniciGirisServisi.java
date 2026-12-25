package com.nazlicanmustu.guvence.service;

import com.nazlicanmustu.guvence.entity.Kullanici;
import com.nazlicanmustu.guvence.repository.KullaniciRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class KullaniciGirisServisi implements UserDetailsService {

    private final KullaniciRepository kullaniciRepository;

    public KullaniciGirisServisi(KullaniciRepository kullaniciRepository) {
        this.kullaniciRepository = kullaniciRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String girilenAd) {
        String aranan = girilenAd.trim().toLowerCase();
        Kullanici kullanici = kullaniciRepository.findByKullaniciAdi(aranan).orElse(null);

        // Gecis bitene kadar eski hesaplar e-postayla da giris yapabilir.
        if (kullanici == null) {
            kullanici = kullaniciRepository.findByEposta(aranan).orElse(null);
        }
        if (kullanici == null) {
            throw new UsernameNotFoundException("Kullanici bulunamadi");
        }

        // Uygulamanin diger bolumleri hesabi e-postasiyla bulmaya devam eder.
        return User.withUsername(kullanici.getEposta())
                .password(kullanici.getSifreHash())
                .roles(kullanici.getRol())
                .build();
    }
}
