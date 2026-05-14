import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;


public class CalendarioTeste{
    @Test
    @DisplayName("Deve exibir calendário do mês corrente quando sem parâmetros");
    public void CalendarioSemParametros(){
        Calendario calendario = new Calendario();
        String resultado = calendario.exibirCalendario();
        assertNotNull(resultado);
    }

    @Test
    @DisplayName("Deve exibir o ano completo para um ano válido")
    public void testGetCalendarioAnoValido() {
        String resultado = Calendario.getCalendario("2024");
        assertTrue(resultado.contains("January") && resultado.contains("December"));
    }

    @Test
    @DisplayName("Deve exibir um mes específico para um mês e ano válidos");
    public void testGetCalendarioMesAnoValidos() {
        String resultado = Calendario.getCalendario("2024", "2");
        assertTrue(resultado.contains("February 2024"));
    }
}