package corbaServer;

import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;
import org.omg.PortableServer.*;
import service.BanqueImpl;
import corbaBanque.*;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            // Initialisation de l'ORB
            ORB orb = ORB.init(args, null);
            
            // Récupération du RootPOA
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();
            
            // Création du servant
            BanqueImpl banqueImpl = new BanqueImpl();
            
            // Activation de l'objet
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueImpl);
            IBanqueRemote href = IBanqueRemoteHelper.narrow(ref);
            
            // Récupération du naming service
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            
            // Enregistrement de l'objet
            String name = "Banque";
            NameComponent[] path = ncRef.to_name(name);
            ncRef.rebind(path, href);
            
            System.out.println("Serveur Banque prêt et en attente...");
            
            // Attente des requêtes
            orb.run();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}