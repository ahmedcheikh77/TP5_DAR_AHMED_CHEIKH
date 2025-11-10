package service;

import corbaBanque.*;
import java.util.*;

public class BanqueImpl extends IBanqueRemotePOA {
    private Map<Integer, Compte> comptes = new HashMap<>();  // Change to Integer
    private int dernierCode = 0;  // Change to int
    
    @Override
    public void creerCompte(Compte cpte) {
        int nouveauCode = ++dernierCode;  // Change to int
        
        Compte nouveauCompte = new Compte();
        nouveauCompte.code = nouveauCode;
        nouveauCompte.solde = cpte.solde;
        
        comptes.put(nouveauCode, nouveauCompte);
        System.out.println("Compte créé - Code: " + nouveauCode + ", Solde initial: " + cpte.solde);
    }
    
    @Override
    public void verser(float mt, int code) {  // Change to int
        Compte compte = comptes.get(code);
        if (compte != null) {
            compte.solde += mt;
            System.out.println("Versement de " + mt + " sur le compte " + code + ". Nouveau solde: " + compte.solde);
        } else {
            System.out.println("Compte " + code + " non trouvé!");
        }
    }
    
    @Override
    public void retirer(float mt, int code) {  // Change to int
        Compte compte = comptes.get(code);
        if (compte != null) {
            if (compte.solde >= mt) {
                compte.solde -= mt;
                System.out.println("Retrait de " + mt + " du compte " + code + ". Nouveau solde: " + compte.solde);
            } else {
                System.out.println("Fonds insuffisants sur le compte " + code);
            }
        } else {
            System.out.println("Compte " + code + " non trouvé!");
        }
    }
    
    @Override
    public Compte getCompte(int code) {  // Change to int
        Compte compte = comptes.get(code);
        if (compte != null) {
            System.out.println("Consultation du compte " + code + " - Solde: " + compte.solde);
        } else {
            System.out.println("Compte " + code + " non trouvé!");
        }
        return compte;
    }
    
    
    @Override
    public Compte[] getComptes() {
        System.out.println("Consultation de tous les comptes - Total: " + comptes.size() + " comptes");
        return comptes.values().toArray(new Compte[0]);
    }
    
    @Override
    public double conversion(float mt) {
        double resultat = mt * 3.25;
        System.out.println("Conversion: " + mt + "€ = " + resultat + " DT");
        return resultat;
    }
}