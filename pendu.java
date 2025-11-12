import java.util.*;

public class pendu {

  // Création de la liste qui contient les différents mots
  public static String[] list = {"voiture", "chien", "informatique", "repas", "chat"};

  // 
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Random rand = new Random();

    // Prendre un mot aléatoire dans la liste
    String mot = list[rand.nextInt(list.length)];
    char motCache = new char [mot.length()];

    // Le mot qui est à trouver est affiché et caché avec des "_"
    Arrays.fill(motCache, "_"); 

    int essai = 7; // Nombre d'essai possible
    boolean gagne = false;

    System.out.println("Début du jeu :");
    while (gagne != true && essai != 0 ) {
      // Renvoie le mot caché sous forme de chaîne de caractère
      System.out.println("Mot : " + String.valueOf(motCache)); 
      // Affiche le nombre d'essai restant
      System.out.print("Essai restant :" + essai);
      // On demande une lettre a l'utilisateur
      System.out.print("Entre une lettre : ");
      // On récupère cette lettre grâce au Scanner
      char lettre = scanner.next().toLowerCase().charAt(0);

      boolean trouve = false;
      for(int i = 0; i < mot.length(); i++) {
        if(mot.charAt(i) == lettre && motCache[i] == '_') {
          motCache[i] = lettre;
          trouve = true;
        }
      }
      if (!trouve) {
        System.out.println("Lettre non valide");
        essai = essai - 1;
      }

      // On vérifie si le mot que l'on cherche est complet ou non, s'il est complet alors c'est gagné
      gagne = true;
      for(char l: motCache) {
        if(l == '_') {
          gagne = false;
          break;
        }
      }
    }
    if(gagne){
      System.out.println("Bravo, vous avez trouvé le mot : " + mot);
    } else {
      System.out.println("Vous avez perdu, le mot était : " + mot);
    }
    scanner.close;

  }
}



