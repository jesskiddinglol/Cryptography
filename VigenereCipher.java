import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class VigenereCipher
{
    public static void main (String [] args) {
        System.out.println(encode("Attack At Dawn", "leMON"));
        
        
        try{
        File nameFile = new File ("words.txt");
        Scanner reader = new Scanner (nameFile);
        while(reader.hasNextLine()) {
            String name = reader.nextLine();
            if(name.equals("lemon")) { //just to test it out
          System.out.println(decode("Uiegvne ioaew fc ncqifrdxxs", name));
        }
          
        }
        reader.close();
    } catch(FileNotFoundException e) {
        System.out.println("Error: File not found.");
        e.printStackTrace();
    }
        
    }

    
    public static String encode(String plainText, String keyword) {
        String z = "";
        String cipherText = "";

        int i = 0;
        int k = 0;
        
        while( k < plainText.length()) { 

            if(Character.isLetter(plainText.charAt(k))) {
                z = z + keyword.substring(i, i+1);
                if(z.length() == plainText.length()) {
                    break;
                }
                i = (i+1)% keyword.length();
                k++;
            } else {
                z = z + plainText.substring(k, k+1);
                if(z.length() == plainText.length()) {
                    break;
                }
                k++;
            }

        }
        for(int q = 0; q < z.length(); q ++) {
            char letter = plainText.charAt(q);
            int base = 97;
            int keybase = 97;

            if(Character.isLetter(letter)) {

                if(Character.isUpperCase(letter)) {
                    base = 65;
                } 

                int n = letter - base;
                
                
                char keyletter = z.charAt(q);
                
                if(Character.isUpperCase(keyletter)) {
                    keybase = 65;
                }
               int keyn = keyletter - keybase;

                 

                n = (n+keyn) %26;
                n += base;
                char newLetter = (char)n;
                cipherText+= newLetter;
            } else {
                cipherText += letter;
            }
        }
        return cipherText;

    }

    public static String decode (String cipherText, String keyword) {
        String z = "";
        String decodeText = "";

        int i = 0;
        int k = 0;
        while( k < cipherText.length()) { 

            if(Character.isLetter(cipherText.charAt(k))) {
                z = z + keyword.substring(i, i+1);
                if(z.length() == cipherText.length()) {
                    break;
                }
                i = (i+1)% keyword.length();
                k++;
            } else {
                z = z + cipherText.substring(k, k+1);
                if(z.length() == cipherText.length()) {
                    break;
                }
                k++;
            }

        }
        for(int q = 0; q < z.length(); q ++) {
            char letter = cipherText.charAt(q);
            int base = 97;
            int keybase = 97;
            if(Character.isLetter(letter)) {
                if(Character.isUpperCase(letter)) {
                    base = 65;
                
                } 

                int n = letter - base;
                
                char keyletter = z.charAt(q);
                
               if(Character.isUpperCase(keyletter)) {
                   keybase = 65;
               }
                
                int keyn = keyletter - keybase;
                
               

                n = (n + 26 - keyn) %26; 
                n += base;
                    
                char newLetter = (char)n;
                decodeText+= newLetter;
            } else {
                decodeText += letter;
            }
        }
        return decodeText;
    }

}