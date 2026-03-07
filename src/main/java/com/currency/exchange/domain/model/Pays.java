package com.currency.exchange.domain.model;

import com.currency.exchange.domain.exception.CodePaysInvalide;
import com.currency.exchange.domain.exception.DevisePaysInvalide;
import com.currency.exchange.domain.exception.NomPaysInvalide;

public class Pays {
    private String code;
    private String nom;
    private String devise;


    public Pays(String code, String nom, String devise) {
        if(code == null || code.length() != 2) {
            throw new CodePaysInvalide("Le code doit être égal à 2");
        }
        if(!code.matches("[A-Z]{2}")) {
            throw new CodePaysInvalide("Le code doit être composé de 2 lettres majuscules");
        }
        if(nom == null || nom.trim().isEmpty()) {
            throw new NomPaysInvalide("Le nom ne peut pas être vide");
        }
        if(devise == null) {
            throw new DevisePaysInvalide("La devise ne doit pas être null");
        }
        this.code = code;
        this.nom = nom;
        this.devise = devise;
    }

    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public String getDevise() {
        return devise;
    }

    @Override
    public String toString() {
        return "Pays{" +
                "code='" + code + '\'' +
                ", nom='" + nom + '\'' +
                ", devise='" + devise + '\'' +
                '}';
    }
}
