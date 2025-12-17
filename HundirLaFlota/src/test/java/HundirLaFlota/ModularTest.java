package HundirLaFlota;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModularTest {

    @Test
    void inputNumeroBarcos() {
        assertAll(
                () -> assertTrue(Modular.inputNumeroBarcos(5)), // Test para número válido
                () -> assertFalse(Modular.inputNumeroBarcos(11)) // Test para número invalido mayor que 10
        );
    }

    @Test
    void inputTamanosBarcos() {
        assertAll(
                () -> {
                    System.setIn(new java.io.ByteArrayInputStream("2 3 4\n".getBytes()));
                    Modular.entrada = new java.util.Scanner(System.in);
                    assertArrayEquals(new int[]{2, 3, 4}, Modular.inputTamanosBarcos(3));// Test para tamaños válidos
                },
                () -> {
                    System.setIn(new java.io.ByteArrayInputStream("2 -3 4\n".getBytes()));
                    Modular.entrada = new java.util.Scanner(System.in);
                    assertNull(Modular.inputTamanosBarcos(3)); // Test para tamaños no válidos
                }
        );
    }

    @Test
    void crearTablero() {
        assertAll(
                () -> assertNull(Modular.crearTablero(0)), // Test para tamaño de tablero 0
                () -> assertNull(Modular.crearTablero(129)), // Test para tamaño de tablero demasiado grande
                () -> assertEquals(5, Modular.crearTablero(5).length), // Test para tamaño de tablero 5
                () -> assertEquals(10, Modular.crearTablero(10).length) // Test para tamaño de tablero 10
        );
    }

    @Test
    void colocarBarcos() {
        assertAll(
                () -> {
                    String[][] tablero = Modular.crearTablero(5);
                    int[] tamanos = {2, 3};
                    Modular.colocarBarcos(tablero, tamanos);
                    int contadorBarcos = 0;
                        for (String[] fila : tablero) {
                            for (String celda : fila) {
                                if (celda.equals("1")) {
                                    contadorBarcos++;
                                }
                            }
                        }
                        assertEquals(5, contadorBarcos); // Verifica que se colocaron 5 partes de barcos
                    // Aquí podrías agregar más verificaciones para asegurar que los barcos se colocaron correctamente
                }
        );
    }

    @Test
    void mostrarTablero() {
        assertAll(
                () -> {
                    String[][] tablero = Modular.crearTablero(5);
                    Modular.mostrarTablero(tablero);
                    assertEquals(5, tablero.length);// Verifica que el tablero tiene el tamaño correcto
                },
                () -> {
                    String[][] tablero =  Modular.crearTablero(20);
                    Modular.mostrarTablero(tablero);
                    assertEquals(20, tablero.length);// Verifica que el tablero tiene el tamaño correcto

                }
        );
    }

    @Test    void esValido() {
        assertAll(
                () -> {
                    String[][] tableroValido = {
                            {"0", "0", "0"},
                            {"0", "1", "1"},
                            {"1", "0", "0"},
                    };
                    assertTrue(Modular.esValido(tableroValido)); // Test para tablero válido

                    String[][] tableroInvalido = {
                            {"0", "0", "1"},
                            {"0", "1", "1"},
                            {"0", "0", "0"},
                    };
                    assertFalse(Modular.esValido(tableroInvalido)); // Test para tablero no válido
                }
        );
    }
}