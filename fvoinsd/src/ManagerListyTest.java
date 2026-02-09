import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ManagerListyTest {
   private ManagerListy managerlisty;
    @BeforeEach
    void setUp(){
        managerlisty = new ManagerListy();
    }
    @Test
    void testDodajElementPoprawnie() {
        managerlisty.dodajElement("element");
        managerlisty.dodajElement("element2");
        managerlisty.dodajElement("element3");
    int elementy = managerlisty.pobierzRozmiar();
    assertEquals(3, elementy, "Wartosc 3 ma byc");
    }
}