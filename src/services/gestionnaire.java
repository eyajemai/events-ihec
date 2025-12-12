package services;
import java.util.ArrayList;
import java.io.*;
import models.Evenement;


public class gestionnaire  { 
    private ArrayList<Evenement> listevenements;//on creer une liste pour stocker les evenemnts

    //constructeur non parametre on initialise la liste vide
    public gestionnaire(){
        listevenements = new ArrayList<Evenement>();
    }

    public boolean ajouterEvenement(Evenement e) {
        if (e == null) {
            System.out.println("Evenement invalide, impossible de l'ajouter.");
            return false;
        }
        if (!e.validerEvenement()) {
            System.out.println("Evenement invalide, impossible de l'ajouter.");
            return false;
        }

        for(Evenement evt : listevenements) {
            if(evt.getNomEvenement().equals(e.getNomEvenement())) {
                System.out.println("Evenement avec le meme nom existe deja, impossible de l'ajouter.");
                return false;
            }
        }

        if (e.getStatut().equals("complet") && e.getNbreInscrits() < e.getCapaciteMax()) {
            System.out.println("Statut 'complet' invalide avec le nombre d'inscrits actuel, impossible de l'ajouter.");
            return false;
        }
        if( e.getStatut().equals("ouvert") && e.getNbreInscrits() >= e.getCapaciteMax()) {
            System.out.println("Statut 'ouvert' invalide avec le nombre d'inscrits actuel, impossible de l'ajouter.");
            return false;
        }
        if( e.getStatut().equals("annulé") && e.getNbreInscrits() > 0) {
            System.out.println("Statut 'annulé' invalide avec le nombre d'inscrits actuel, impossible de l'ajouter.");
            return false;
        }
        if( e.getStatut().equals("terminé") && e.getNbreInscrits() == 0) {
            System.out.println("Statut 'terminé' invalide avec le nombre d'inscrits actuel, impossible de l'ajouter.");
            return false;
        }
        if (e.getNbreInscrits() > e.getCapaciteMax()) {
            System.out.println("Nombre d'inscrits dépasse la capacité maximale, impossible de l'ajouter.");
            return false;
        }
        if (e.getCapaciteMax() <= 0) {
            System.out.println("Capacité maximale doit être un nombre positif, impossible de l'ajouter.");
            return false;
        }
        if(e.getHeureFin().compareTo(e.getHeureDebut()) <= 0) {
            System.out.println("Heure de fin doit être après l'heure de début, impossible de l'ajouter.");
            return false;
        }
        if (e.getTypeEvenement() == null || e.getTypeEvenement().isEmpty()) {
            System.out.println("Type d'événement invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getOrganisateur() == null || e.getOrganisateur().isEmpty()) {
            System.out.println("Organisateur invalide, impossible de l'ajouter.");
            return false;
        }
        if (e.getNomEvenement() == null || e.getNomEvenement().isEmpty()) {
            System.out.println("Nom d'événement invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getLieu() == null || e.getLieu().isEmpty()) {
            System.out.println("Lieu invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getDescription() == null || e.getDescription().isEmpty()) {
            System.out.println("Description invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getHeureDebut() == null || e.getHeureDebut().isEmpty()) {
            System.out.println("Heure de début invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getHeureFin() == null || e.getHeureFin().isEmpty()) {
            System.out.println("Heure de fin invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getDateEvenement() == null || e.getDateEvenement().isEmpty()) {
            System.out.println("Date d'événement invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getNomEvenement() == null || e.getNomEvenement().isEmpty()) {
            System.out.println("Nom d'événement invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getPrix() < 0) {
            System.out.println("Prix invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getCapaciteMax() <= 0) {
            System.out.println("Capacité maximale invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getNbreInscrits() < 0) {
            System.out.println("Nombre d'inscrits invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getStatut() == null || e.getStatut().isEmpty()) {
            System.out.println("Statut invalide, impossible de l'ajouter.");
            return false;
        }
        if( e.getPrix() > 0 && !e.necessiteInscription()) {
            System.out.println("Événement payant doit nécessiter une inscription, impossible de l'ajouter.");
            return false;
        }
        if( e.getPrix() == 0 && e.necessiteInscription()) {
            System.out.println("Événement gratuit ne doit pas nécessiter une inscription, impossible de l'ajouter.");
            return false;
        }
        if(e.getTypeEvenement().equals("Conférence") && e.getCapaciteMax() < 50) {
            System.out.println("Les conférences doivent avoir une capacité minimale de 50, impossible de l'ajouter.");
            return false;
        }
        if(e.getTypeEvenement().equals("Atelier") && e.getCapaciteMax() < 20) {
            System.out.println("Les ateliers doivent avoir une capacité minimale de 20, impossible de l'ajouter.");
            return false;
        }
        if(e.getTypeEvenement().equals("Evenement sociax") && e.getCapaciteMax() < 30) {
            System.out.println("Les Evénements sociaux doivent avoir une capacité minimale de 30, impossible de l'ajouter.");
            return false;
        }
        
        listevenements.add(e);
        System.out.println("Événement "+ e.getNomEvenement()+" ajouté avec succès.");
        return true;
    }
   public boolean supprimerEvenement(String nomEvenement) {
    for(int i=0; i < listevenements.size(); i++) {
        if(listevenements.get(i).getNomEvenement().equals(nomEvenement)) {
            listevenements.remove(i);
            System.out.println("Evenement avec le nom = " + nomEvenement + " supprimé avec succès.");
            return true;  // ← CHANGÉ ICI
        }
    }
    System.out.println("Aucun evenement trouvé avec le nom = " + nomEvenement);
    return false;  // ← CHANGÉ ICI
}
public boolean modifierEvenement(String nomEvenement, Evenement nouvelEvenement) {
    if(nouvelEvenement == null || !nouvelEvenement.validerEvenement()) {
        System.out.println("Nouvel evenement invalide, impossible de modifier.");
        return false;
    }

    
    
    for(int i=0; i < listevenements.size(); i++) {
        if(listevenements.get(i).getNomEvenement().equals(nomEvenement)) {
            Evenement ancienEvenement = listevenements.get(i);
            ancienEvenement.setNomEvenement(nouvelEvenement.getNomEvenement());
            ancienEvenement.setLieu(nouvelEvenement.getLieu());
            ancienEvenement.setDateEvenement(nouvelEvenement.getDateEvenement());
            ancienEvenement.setHeureDebut(nouvelEvenement.getHeureDebut());
            ancienEvenement.setHeureFin(nouvelEvenement.getHeureFin());
            ancienEvenement.setDescription(nouvelEvenement.getDescription());
            ancienEvenement.setTypeEvenement(nouvelEvenement.getTypeEvenement());
            ancienEvenement.setOrganisateur(nouvelEvenement.getOrganisateur());
            ancienEvenement.setPrix(nouvelEvenement.getPrix());
            ancienEvenement.setCapaciteMax(nouvelEvenement.getCapaciteMax());
            ancienEvenement.setNbreInscrits(nouvelEvenement.getNbreInscrits());
            ancienEvenement.setStatut(nouvelEvenement.getStatut());
            System.out.println("Evenement avec le nom = " + nomEvenement + " modifié avec succès.");
            return true;
        }
    }
    System.out.println("Aucun evenement trouvé avec le nom = " + nomEvenement);
    return false;


}

public Evenement consulterEvenement(String nomEvenement) {
    for(Evenement e : listevenements) {
        if(e.getNomEvenement().equals(nomEvenement)) {
            System.out.println("Evenement trouvé : ");
            e.afficherDetails();
            return e;
        }
    }
    System.out.println("Aucun evenement trouvé avec le nom = " + nomEvenement);
    return null;
}
public void afficherTousEvenements() {
    if(listevenements.isEmpty()) {
        System.out.println("Aucun evenement disponible.");
        return;
    }
    System.out.println("\n========================================");
    System.out.println("📋 LISTE DE TOUS LES ÉVÉNEMENTS (" + listevenements.size() + ")");
    System.out.println("========================================\n");
    for(int i=0; i< listevenements.size(); i++) {
        System.out.println("Événement " + (i + 1) + " :");
        listevenements.get(i).afficherDetails();
        System.out.println("----------------------------------------\n");
    }
}
// Getter pour la liste (pour pouvoir sauvegarder)
public ArrayList<Evenement> getListeEvenements() {
    return listevenements;
}

// Setter pour charger les événements depuis JSON
public void setListeEvenements(ArrayList<Evenement> liste) {
    this.listevenements = liste;
}
public void sauvegarderEvenements(String fichier) {
    try (PrintWriter writer = new PrintWriter(new FileWriter(fichier))) {
        for (Evenement e : listevenements) {
            // Format: nom|date|heureDebut|heureFin|lieu|description|capacite|inscrits|type|org|statut|prix
            writer.println(
                e.getNomEvenement() + "|" +
                e.getDateEvenement() + "|" +
                e.getHeureDebut() + "|" +
                e.getHeureFin() + "|" +
                e.getLieu() + "|" +
                e.getDescription() + "|" +
                e.getCapaciteMax() + "|" +
                e.getNbreInscrits() + "|" +
                e.getTypeEvenement() + "|" +
                e.getOrganisateur() + "|" +
                e.getStatut() + "|" +
                e.getPrix()
            );
        }
        System.out.println("Événements sauvegardés avec succès dans " + fichier);
    } catch (IOException e) {
        System.out.println("Erreur lors de la sauvegarde : " + e.getMessage());
    }
}

// Méthode pour charger (tu devras créer les objets Conference/Atelier/Social selon le type)
public void chargerEvenements(String fichier) {
    try (BufferedReader reader = new BufferedReader(new FileReader(fichier))) {
        String ligne;
        while ((ligne = reader.readLine()) != null) {
            String[] parts = ligne.split("\\|");
            if (parts.length == 12) {
                // Tu devras créer l'objet approprié selon parts[8] (type)
                // Et l'ajouter à la liste
                System.out.println("Événement chargé : " + parts[0]);
            }
        }
        System.out.println("Événements chargés depuis " + fichier);
    } catch (IOException e) {
        System.out.println("Erreur lors du chargement : " + e.getMessage());
    }
}

}