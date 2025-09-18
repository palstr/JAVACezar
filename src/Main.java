import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        System.out.println("Hello world!");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj slowo: ");
        String slowo = scanner.next();
        System.out.println("Podaj klucz: ");
        int klucz = scanner.nextInt();

        System.out.println("Zaszyfrowane: " + szyfrujCezarem(slowo, klucz));
    }
    public static String szyfrujCezarem(String slowo, int klucz){
        String zaszyfrowaneSlowo = "";

        String alfabet = "abcdefghijklmnopqrstuvwxyz";
        String alfabetPrzesuniety;

        if(klucz > 26){
            klucz = klucz%26;
        }

        if(klucz == 0){
            return slowo;
        }

        if(klucz>0){
            alfabetPrzesuniety = alfabet.substring(klucz)+alfabet.substring(0, klucz);
        }
        else{
            klucz = klucz *-1;
            alfabetPrzesuniety = alfabet.substring(alfabet.length() - klucz)+alfabet.substring(0, alfabet.length()-klucz);
        }

        for (int i = 0; i <= slowo.length()-1; i++) {
            char aktualnaLitera = slowo.charAt(i);

            if(aktualnaLitera == ' '){
                zaszyfrowaneSlowo+=' ';
                continue;
            }

            int indeksLiteryWAlfabecie = alfabet.indexOf(aktualnaLitera);

            char literaWPrzesunietym = alfabetPrzesuniety.charAt(indeksLiteryWAlfabecie);

            zaszyfrowaneSlowo+= literaWPrzesunietym;
        }

        return zaszyfrowaneSlowo;
    }
}