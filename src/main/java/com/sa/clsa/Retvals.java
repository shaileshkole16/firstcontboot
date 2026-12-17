package com.sa.clsa;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "retvals")
public class Retvals {

    @Id
    private int id;

    @Column(length = 500)
    private String valsent;

    @Column(length = 50)
    private String sname;

    public Retvals() {
    }

    public Retvals(int id, String valsent, String sname) {
        this.id = id;
        this.valsent = valsent;
        this.sname = sname;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getValsent() {
        return valsent;
    }

    public void setValsent(String valsent) {
        this.valsent = valsent;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}