package ecole;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("Ali", "Ben Salah", "ali@gmail.com", 1001);
        Etudiant e2 = new Etudiant("Sara", "Trabelsi", "sara@gmail.com", 1002);

        e1.ajouterNote(15);
        e1.ajouterNote(12);
        e1.ajouterNote(18);

        e2.ajouterNote(14);
        e2.ajouterNote(16);
        e2.ajouterNote(10);

        Enseignant ens1 = new Enseignant("Ahmed", "Mansouri", "ahmed@gmail.com", "Informatique", 20);
        Enseignant ens2 = new Enseignant("Fatma", "Ben Ali", "fatma@gmail.com", "Gestion", 18);

        Personne[] personnes = {e1, e2, ens1, ens2};

        for (int i = 0; i < personnes.length; i++) {

        	personnes[i].afficherInfos();
            System.out.println("-------------------------");
        }
    }
}