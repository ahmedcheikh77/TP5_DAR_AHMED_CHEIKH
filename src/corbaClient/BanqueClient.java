package corbaClient;

import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;
import corbaBanque.*;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            // Initialisation de l'ORB
            ORB orb = ORB.init(args, null);
            
            // Récupération du naming service
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            
            // Récupération de la référence de l'objet distant
            String name = "Banque";
            IBanqueRemote banque = IBanqueRemoteHelper.narrow(ncRef.resolve_str(name));
            
            // Tests des opérations
            // Création de comptes
            Compte compte1 = new Compte(1, 1000.0f);
            Compte compte2 = new Compte(2, 2000.0f);
            
            banque.creerCompte(compte1);
            banque.creerCompte(compte2);
            System.out.println("Comptes créés avec succès");
            
            // Versement
            banque.verser(500.0f, 1);
            System.out.println("Versement de 500 effectué sur le compte 1");
            
            // Consultation
            Compte c = banque.getCompte(1);
            System.out.println("Solde compte 1: " + c.solde);
            
            // Conversion
            double montantConverti = banque.conversion(100.0f);
            System.out.println("100 euros = " + montantConverti + " DT");
            
            // Liste des comptes
            Compte[] tousComptes = banque.getComptes();
            System.out.println("Nombre de comptes: " + tousComptes.length);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}