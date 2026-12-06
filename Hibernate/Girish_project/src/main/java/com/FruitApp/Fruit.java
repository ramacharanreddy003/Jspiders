package com.FruitApp;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Fruit {

    @Id
    private int fid;

    private String fname;
    private String ftaste;

    public int getFid() {
        return fid;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getFtaste() {
        return ftaste;
    }

    public void setFtaste(String ftaste) {
        this.ftaste = ftaste;
    }
}