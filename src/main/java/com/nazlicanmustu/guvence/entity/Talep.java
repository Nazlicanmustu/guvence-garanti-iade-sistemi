package com.nazlicanmustu.guvence.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Talep {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "urun_id")
    private Urun urun;

    private String tur;
    @Column(length = 1000)
    private String gerekce;
    private String durum;
    private LocalDate olusturmaTarihi;

    @Column(columnDefinition = "TEXT")
    private String fotograf;

    @Column(length = 500)
    private String firmaNotu;

    protected Talep() {
    }

    public Talep(Urun urun, String tur, String gerekce) {
        this.urun = urun;
        this.tur = tur;
        this.gerekce = gerekce;
        this.durum = "BEKLEMEDE";
        this.olusturmaTarihi = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public Urun getUrun() {
        return urun;
    }

    public String getTur() {
        return tur;
    }

    public String getGerekce() {
        return gerekce;
    }

    public String getDurum() {
        return durum;
    }

    public LocalDate getOlusturmaTarihi() {
        return olusturmaTarihi;
    }

    public void setDurum(String durum) {
        this.durum = durum;
    }

    public String getFotograf() {
        return fotograf;
    }

    public void setFotograf(String fotograf) {
        this.fotograf = fotograf;
    }

    public String getFirmaNotu() {
        return firmaNotu;
    }

    public void setFirmaNotu(String firmaNotu) {
        this.firmaNotu = firmaNotu;
    }
}
