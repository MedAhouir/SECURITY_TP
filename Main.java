import java.util.Scanner;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Main {

    
    // CHIFFREMENT VIGENERE

    public static String chiffrerVigenere(String text, String key) {
        String result = "";
        key = key.toLowerCase();
        int j = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';

                int shift = key.charAt(j % key.length()) - 'a';

                char encrypted = (char) ((c - base + shift) % 26 + base);
                result += encrypted;

                j++;
            } else {
                result += c;
            }
        }

        return result;
    }

    
    // DECHIFFREMENT
    
    public static String dechiffrerVigenere(String text, String key) {
        String result = "";
        key = key.toLowerCase();
        int j = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';

                int shift = key.charAt(j % key.length()) - 'a';

                char decrypted = (char) ((c - base - shift + 26) % 26 + base);
                result += decrypted;

                j++;
            } else {
                result += c;
            }
        }

        return result;
    }

    
    // SHA-256
    
    public static String sha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes());

            StringBuilder hexString = new StringBuilder();

            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    
    // MAIN (MENU)

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Chiffrer un texte (cle)");
            System.out.println("2. Dechiffrer un texte");
            System.out.println("3. Calculer SHA-256");
            System.out.println("4. Comparer deux hash");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");

            choix = sc.nextInt();
            sc.nextLine(); // vider buffer

            switch (choix) {

                // CHIFFRER
                case 1:
                    System.out.print("Texte : ");
                    String t1 = sc.nextLine();

                    System.out.print("Cle : ");
                    String key1 = sc.nextLine();

                    System.out.println("Resultat : " + chiffrerVigenere(t1, key1));
                    break;

                // DECHIFFRER
                case 2:
                    System.out.print("Texte chiffre : ");
                    String t2 = sc.nextLine();

                    System.out.print("Cle : ");
                    String key2 = sc.nextLine();

                    System.out.println("Resultat : " + dechiffrerVigenere(t2, key2));
                    break;

                // SHA-256
                case 3:
                    System.out.print("Texte : ");
                    String t3 = sc.nextLine();

                    System.out.println("SHA-256 : " + sha256(t3));
                    break;

                // COMPARAISON
                case 4:
                    System.out.print("Hash 1 : ");
                    String h1 = sc.nextLine();

                    System.out.print("Hash 2 : ");
                    String h2 = sc.nextLine();

                    if (h1.equals(h2)) {
                        System.out.println("Identiques (aucune modification)");
                    } else {
                        System.out.println("Differents (modification detectee)");
                    }
                    break;

                case 0:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);

        sc.close();
    }
}