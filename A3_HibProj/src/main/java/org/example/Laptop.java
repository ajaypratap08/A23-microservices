package org.example;

import jakarta.persistence.*;

@Entity
public class Laptop {

    @Id
    private int lid;
    private String brand;
    private String modal;
    private String ram;

    // No mapping to Alien needed, it's mapped by @JoinColumn in Alien
    // Optional: You can add @ManyToOne if you want bidirectional

    // --- Getters and Setters ---
    public int getLid() { return lid; }
    public void setLid(int lid) { this.lid = lid; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModal() { return modal; }
    public void setModal(String modal) { this.modal = modal; }

    public String getRam() { return ram; }
    public void setRam(String ram) { this.ram = ram; }

    @Override
    public String toString() {
        return "Laptop{" +
                "lid=" + lid +
                ", brand='" + brand + '\'' +
                ", modal='" + modal + '\'' +
                ", ram='" + ram + '\'' +
                '}';
    }
}
