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
    void testGetCalendarioAnoValido() {
        String resultado = Calendario.getCalendario("2024");
        assertTrue(resultado.contains("January") && resultado.contains("December"));
    }
}