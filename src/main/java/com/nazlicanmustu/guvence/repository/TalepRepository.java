package com.nazlicanmustu.guvence.repository;

import java.util.List;

import com.nazlicanmustu.guvence.entity.Firma;
import com.nazlicanmustu.guvence.entity.Kullanici;
import com.nazlicanmustu.guvence.entity.Talep;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TalepRepository extends JpaRepository<Talep, Long> {

    List<Talep> findByUrunKullanici(Kullanici kullanici);

    List<Talep> findByUrunFirma(Firma firma);
}