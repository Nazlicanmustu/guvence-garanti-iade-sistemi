package com.nazlicanmustu.guvence.repository;

import java.util.Optional;

import com.nazlicanmustu.guvence.entity.Kullanici;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KullaniciRepository extends JpaRepository<Kullanici, Long> {

    Optional<Kullanici> findByEposta(String eposta);

    Optional<Kullanici> findByKullaniciAdi(String kullaniciAdi);

    boolean existsByEposta(String eposta);

    boolean existsByKullaniciAdi(String kullaniciAdi);
}
