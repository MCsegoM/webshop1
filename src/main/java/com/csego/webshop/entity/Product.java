package com.csego.webshop.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nev;
    private int raktaron;
    private int ar;

    // Alapértelmezett (no-argument) konstruktor, amely kötelező JPA entitásoknak
    public Product() {
    }

    // Paraméteres konstruktor
    public Product(String nev, int raktaron, int ar) {
        this.nev = nev;
        this.raktaron = raktaron;
        this.ar = ar;
    }

    public Long getId() {
        return id;
    }

    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }

    public int getRaktaron() {
        return raktaron;
    }

    public void setRaktaron(int raktaron) {
        this.raktaron = raktaron;
    }

    public int getAr() {
        return ar;
    }

    public void setAr(int ar) {
        this.ar = ar;
    }
}
