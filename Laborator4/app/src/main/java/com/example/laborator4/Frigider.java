package com.example.laborator4;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "frigidere")

public class Frigider {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String marca;
    private int capacitate;
    private boolean areCongelator;
    private String tip;
    private String clasaEnergetica;
    private float rating;
    private boolean estePornit;

    public Frigider(String marca, int capacitate, boolean areCongelator, String tip, String clasaEnergetica, float rating, boolean estePornit) {
        this.marca = marca;
        this.capacitate = capacitate;
        this.areCongelator = areCongelator;
        this.tip = tip;
        this.clasaEnergetica = clasaEnergetica;
        this.rating = rating;
        this.estePornit = estePornit;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getCapacitate() {
        return capacitate;
    }

    public void setCapacitate(int capacitate) {
        this.capacitate = capacitate;
    }

    public boolean isAreCongelator() {
        return areCongelator;
    }

    public void setAreCongelator(boolean areCongelator) {
        this.areCongelator = areCongelator;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public String getClasaEnergetica() {
        return clasaEnergetica;
    }

    public void setClasaEnergetica(String clasaEnergetica) {
        this.clasaEnergetica = clasaEnergetica;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean EstePornit() {
        return estePornit;
    }

    public boolean isEstePornit() {
        return estePornit;
    }

    public void setEstePornit(boolean estePornit) {
        this.estePornit = estePornit;
    }

    @Override
    public String toString() {
        return "Frigider{" +
                "marca='" + marca + '\'' +
                ", capacitate=" + capacitate +
                ", areCongelator=" + areCongelator +
                ", tip='" + tip + '\'' +
                ", clasaEnergetica='" + clasaEnergetica + '\'' +
                ", rating=" + rating +
                ", estePornit=" + estePornit +
                '}';
    }
}