package pe.cibertec.hotel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ReservaServiceTest {

    @Mock
    ReservaRepository reservaRepository;

    @InjectMocks
    ReservaService reservaService;

    // Caso 1: Validar número de habitación inválido
    @Test
    void shouldReturnErrorWhenRoomNumberIsInvalid() {

        // Preparar
        String numeroHabitacion = "400";
        String nombreCliente = "Juan";
        LocalDate fechaReserva = LocalDate.now().plusDays(1);

        // Ejecutar
        String resultado = reservaService.registrarReserva(
                numeroHabitacion,
                nombreCliente,
                fechaReserva
        );

        // Verificar
        assertEquals("Ingrese una habitación valida", resultado);
    }
}
