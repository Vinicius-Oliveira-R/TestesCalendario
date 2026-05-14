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
}