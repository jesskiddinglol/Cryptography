

public class CaesarCipher
{
    public static void main (String [] args) {
        System.out.println(encode("2hello you", 4));
         System.out.println(decode("Migyncgym cn cm nby jyijfy hi ihy wuh cguachy uhsnbcha iz qbi xi nby nbcham hi ihy wuh cguachy."));
    }
    
    public static String encode(String plainText, int key) {
        //Character.isUpperCase();
        
       
        String b = "";
     for(int i = 0; i < plainText.length(); i++) {
         
        char letter = plainText.charAt(i);
         int n = letter - 65;
         int p = letter - 97;
        if(Character.isLetter(letter)) {
         if(Character.isUpperCase(letter)) {
        
         //subtract the 65 but then u have to put it back
         n = (n+key) % 26; //wrap around
         n += 65; //put the base back in so theyre numbered correctly
         //change it back to the original 
         char newLetter = (char)n; //so this works
         b = b + newLetter;
     } else {
         
         p = (p+key) % 26;
         p += 97;
         
         char newLetter2 = (char)p;
         b = b + newLetter2;
         
         
     }
    }else {
         b = b + letter;
     }
     
     //wheres the 2
    }
        return b;
}
    //could put lemon into an array then use the mod
    
public static String decode (String cipherText) {
       
   
         int key = 0;
         
         while(key < 26) {
               String b = "";
     for(int i = 0; i < cipherText.length(); i++) {
         
        char letter = cipherText.charAt(i);
         int n = letter - 65;
         int p = letter - 97;
         
        if(Character.isLetter(letter)) {
         if(Character.isUpperCase(letter)) {
        
         //subtract the 65 but then u have to put it back
         
         n = (n + 26 - key) % 26; //wrap around
         n += 65; //put the base back in so theyre numbered correctly
         //change it back to the original 
         char newLetter = (char)n; //so this works
         b = b + newLetter;
     } else {
         
         p = (p + 26 - key) % 26; 
         // wraparound and make sure n is not a negative number
         //ex) 30 - 10 = (30+350)-360
         p += 97;
         
         char newLetter2 = (char)p;
         b = b + newLetter2; 
         
         
     }
    }else {
         b = b + letter;
     }
    } 
    System.out.println(b);
    key++;
}
    return "";
    }
    //add 24 instead of -2 for key to decode add 26-key
    
}