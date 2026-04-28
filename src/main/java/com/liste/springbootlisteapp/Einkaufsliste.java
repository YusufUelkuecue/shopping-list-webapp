package com.liste.springbootlisteapp;

public class Einkaufsliste {
    private Long id;
    private String item;
    private boolean abgehakt;

    public Einkaufsliste(Long id, String item, boolean abgehakt){
        this.id = id;
        this.item = item;
        this.abgehakt = abgehakt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public boolean isAbgehakt() {
        return abgehakt;
    }

    public void setAbgehakt(boolean abgehakt) {
        this.abgehakt = abgehakt;
    }
}
