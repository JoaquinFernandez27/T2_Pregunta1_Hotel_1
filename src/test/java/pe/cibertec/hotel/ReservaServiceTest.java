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
    // Caso 2: Validar nombre del cliente con menos de cuatro caracteres
    @Test
    void shouldReturnErrorWhenClientNameIsInvalid() {

        // Preparar
        String numeroHabitacion = "205";
        String nombreCliente = "Luz";
        LocalDate fechaReserva = LocalDate.now().plusDays(1);

        // Ejecutar
        String resultado = reservaService.registrarReserva(
                numeroHabitacion,
                nombreCliente,
                fechaReserva
        );

        // Verificar
        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                resultado
        );
    }
}
