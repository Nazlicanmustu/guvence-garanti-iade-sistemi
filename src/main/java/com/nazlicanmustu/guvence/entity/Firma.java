package com.nazlicanmustu.guvence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Firma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ad;

    protected Firma() {
    }

    public Firma(String ad) {
        this.ad = ad;
    }

    public Long getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }
}