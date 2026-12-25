package com.nazlicanmustu.guvence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;

@Entity
public class Urun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ad;
    private LocalDate satinAlmaTarihi;
    private LocalDate garantiBitisTarihi;

    @ManyToOne
    @JoinColumn(name = "firma_id")
    private Firma firma;

    @ManyToOne
    @JoinColumn(name = "kullanici_id")
    private Kullanici kullanici;
    protected Urun() {
    }

    public Urun(String ad, LocalDate satinAlmaTarihi,
                LocalDate garantiBitisTarihi, Firma firma) {
        this.ad = ad;
        this.satinAlmaTarihi = satinAlmaTarihi;
        this.garantiBitisTarihi = garantiBitisTarihi;
        this.firma = firma;
    }

    public Long getId() { return id; }
    public String getAd() { return ad; }
    public LocalDate getSatinAlmaTarihi() { return satinAlmaTarihi; }
    public LocalDate getGarantiBitisTarihi() { return garantiBitisTarihi; }
    public Firma getFirma() { return firma; }
    public boolean isGarantiAktif() {
        return garantiBitisTarihi != null && !garantiBitisTarihi.isBefore(LocalDate.now());
    }
    public Kullanici getKullanici() {
        return kullanici;
    }

    public void setKullanici(Kullanici kullanici) {
        this.kullanici = kullanici;
    }
}
