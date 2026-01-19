package models;

public class Atelier extends Evenement {
    private String materielNecessaire;
    private String niveau; // débutant, intermédiaire, avancé
    public Atelier(String nomEvenement, String heureDebut, String heureFin, String lieu, String description,
            int capaciteMax, int nbreInscrits, String typeEvenement, String organisateur, String statut, float prix,
             String date, String materielNecessaire, String niveau) {
        super(nomEvenement, heureDebut, heureFin, lieu, description, capaciteMax, nbreInscrits, typeEvenement,
                organisateur, statut, prix, date);
        this.materielNecessaire = materielNecessaire;
        this.niveau = niveau;
    }
    public String getMaterielNecessaire() {
        return materielNecessaire;
    }
    public void setMaterielNecessaire(String materielNecessaire) {
        this.materielNecessaire = materielNecessaire;
    }
    public String getNiveau() {
        return niveau;
    }
    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }
    @Override
    public void afficherDetails(){
        System.out.println("Atelier de niveau: " + niveau + " nécessitant le matériel suivant: " + materielNecessaire + ".");
    }
    @Override
    public boolean necessiteInscription(){
        return true; // car un atelier nécessite d'inscription
    }
}
