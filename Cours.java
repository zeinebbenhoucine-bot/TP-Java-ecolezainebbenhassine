package ecole;

import java.util.ArrayList;

public class Cours {

    private String intitule;
    private Enseignant enseignantResponsable;
    private ArrayList<Etudiant> etudiants;

    public Cours(String intitule, Enseignant enseignantResponsable) {
        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;
        this.etudiants = new ArrayList<Etudiant>();
    }

    public void inscrireEtudiant(Etudiant e) {
        etudiants.add(e);
    }

    public Etudiant meilleurEtudiant() {

        if (etudiants.isEmpty()) {
            return null;
        }

        Etudiant meilleur = etudiants.get(0);

        for (int i = 1; i < etudiants.size(); i++) {

            if (etudiants.get(i).calculerMoyenne()
                    > meilleur.calculerMoyenne()) {

                meilleur = etudiants.get(i);
            }
        }

        return meilleur;
    }

    public void afficherMeilleurEtudiant() {

        Etudiant meilleur = meilleurEtudiant();

        if (meilleur == null) {
            System.out.println("Aucun etudiant inscrit.");
        } else {
            System.out.println("Meilleur etudiant du cours :");
            meilleur.afficherInfos();
        }
    }
}