package com.danbdi.mercato;

public class merce {
    private String nome;
    private int quantita;
    private int costo;
    private String valuta;

    //costruttore
    public merce(String nome, int quantita, int costo, String valuta) {
        this.nome = nome;
        this.quantita = quantita;
        this.costo = costo;
        this.valuta = valuta;
    }

    // Getters and setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }

    public String getValuta() {
        return valuta;
    }

    public void setValuta(String valuta) {
        this.valuta = valuta;
    }

    @Override
    public String toString() {
        return "[" + nome + ", quantita=" + quantita + ", costo=" + costo + " " + valuta + "]";
    }

    
}
