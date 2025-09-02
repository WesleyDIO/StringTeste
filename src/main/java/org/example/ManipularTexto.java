package org.example;

public class ManipularTexto {

    public String inverter(String texto){
        return new StringBuilder(texto).reverse().toString();
    }

    public String paraMaiusculas(String texto){
        return texto.toUpperCase();
    }
}
