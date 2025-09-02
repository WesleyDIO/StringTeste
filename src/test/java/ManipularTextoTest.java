import org.example.ManipularTexto;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ManipularTextoTest {

    private ManipularTexto manipulador;

    @BeforeAll
    static void setupAll() {
        System.out.println(" Iniciando os testes da classe ManipularTexto... ");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println(" Todos os testes de ManipularTexto finalizados! ");
    }

    @BeforeEach
    void setup() {
        manipulador = new ManipularTexto();
        System.out.println(" Novo teste iniciado ");
    }

    @AfterEach
    void tearDown() {
        System.out.println(" Teste finalizado ");
    }

    @Test
    public void testInverter() {
        assertEquals("aloh", manipulador.inverter("hola"));
    }

    @Test
    public void testParaMaiusculas() {
        assertEquals("TESTE", manipulador.paraMaiusculas("teste"));
    }
}
