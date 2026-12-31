import org.example.bd.BaseDeDonnees;
import org.example.dao.LienDao;
import org.example.exception.LienIntrouvableException;
import org.example.modele.Lien;
import org.example.service.LienService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LienServiceTest {

    private BaseDeDonnees bd;
    private LienService service;

    @BeforeEach
    void preparer() throws Exception {
        bd = new BaseDeDonnees("jdbc:h2:mem:test");
        service = new LienService(new LienDao(bd));
    }

    @AfterEach
    void nettoyer() {
        bd.fermer();
    }

    @Test
    void urlValide() {
        Lien lien = service.creer("https://github.com");
        assertEquals(6, lien.getCode().length());
    }

    @Test
    void urlInvalide() {
        assertThrows(IllegalArgumentException.class, () -> service.creer("abc"));
    }

    @Test
    void codeInexistant() {
        assertThrows(LienIntrouvableException.class, () -> service.statistiques("xxxxxx"));
    }
}
