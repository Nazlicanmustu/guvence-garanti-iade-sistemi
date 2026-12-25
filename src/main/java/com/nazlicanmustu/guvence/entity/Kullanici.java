package com.nazlicanmustu.guvence.entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "kullanicilar")
public class Kullanici {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String eposta;

    @Column(unique = true, length = 30)
    private String kullaniciAdi;

    @Column(nullable = false)
    private String sifreHash;

    @Column(nullable = false)
    private String rol;

    @ManyToOne
    @JoinColumn(name = "firma_id")
    private Firma firma;

    protected Kullanici() {
    }

    public Kullanici(String kullaniciAdi, String eposta, String sifreHash, String rol) {
        this.kullaniciAdi = kullaniciAdi;
        this.eposta = eposta;
        this.sifreHash = sifreHash;
        this.rol = rol;
    }

    public Long getId() {
        return id;
    }

    public String getEposta() {
        return eposta;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public String getSifreHash() {
        return sifreHash;
    }

    public String getRol() {
        return rol;
    }
    public Firma getFirma() {
        return firma;
    }

    public void setFirma(Firma firma) {
        this.firma = firma;
    }

}
