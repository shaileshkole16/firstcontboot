package com.sa.clsa;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "books")
public class Books {

    @Id
    @Column(name = "bId")
    private int bId;

    @Column(name = "bName")
    private String bName;

    @Column(name = "bAuth")
    private String bAuth;

    @Column(name = "bPub")
    private String bPub;

    public Books() {
    }

    public Books(int bId, String bName, String bAuth, String bPub) {
        this.bId = bId;
        this.bName = bName;
        this.bAuth = bAuth;
        this.bPub = bPub;
    }

    public int getbId() {
        return bId;
    }

    public void setbId(int bId) {
        this.bId = bId;
    }

    public String getbName() {
        return bName;
    }

    public void setbName(String bName) {
        this.bName = bName;
    }

    public String getbAuth() {
        return bAuth;
    }

    public void setbAuth(String bAuth) {
        this.bAuth = bAuth;
    }

    public String getbPub() {
        return bPub;
    }

    public void setbPub(String bPub) {
        this.bPub = bPub;
    }
    
    @Override
    public String toString() {
        return "Book ID: " + bId +
               ", Book Name: " + bName +
               ", Author: " + bAuth +
               ", Publisher: " + bPub;
    }
}