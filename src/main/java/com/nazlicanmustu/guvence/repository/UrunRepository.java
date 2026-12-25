package com.nazlicanmustu.guvence.repository;

import java.util.List;

import com.nazlicanmustu.guvence.entity.Kullanici;
import com.nazlicanmustu.guvence.entity.Urun;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrunRepository extends JpaRepository<Urun, Long> {

    List<Urun> findByKullanici(Kullanici kullanici);
}