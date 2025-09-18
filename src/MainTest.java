import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testSzyfrujCezaremJezeliKluczDodatniMniejszyOdDlugosciAlfabetu() {
        Assertions.assertEquals("def", Main.szyfrujCezarem("abc", 3));
    }
    @Test
    void testSzyfrujCezaremJezeliLiteryIKluczWychodzaPozaAlfabet() {
        Assertions.assertEquals("abc", Main.szyfrujCezarem("xyz", 3));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczUjemny() {
        Assertions.assertEquals("xyz", Main.szyfrujCezarem("abc", -3));
    }
    @Test
    void testSzyfrujCezaremJezeliSpacjaWTekscie() {
        Assertions.assertEquals("cd ef", Main.szyfrujCezarem("ab cd", 2));
    }


}