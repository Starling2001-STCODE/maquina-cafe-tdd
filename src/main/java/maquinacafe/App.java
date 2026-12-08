package maquinacafe;

import java.util.Scanner;

/**
 * Versión funcional en consola: 1) seleccionar el vaso, 2) seleccionar el azúcar, 3) recoger el vaso.
 * Vaso pequeño = 3 oz, mediano = 5 oz y grande = 7 oz, como pide la guía.
 */
public class App {

    private static final String[] TAMANOS = {"pequeno", "mediano", "grande"};
    private static final String[] NOMBRES = {"Pequeño (3 oz)", "Mediano (5 oz)", "Grande (7 oz)"};
    private static final int MAX_AZUCAR = 5;

    public static void main(String[] args) {
        MaquinaDeCafe maquina = new MaquinaDeCafe();
        maquina.setVasosPequeno(new Vaso(5, 3));
        maquina.setVasosMediano(new Vaso(5, 5));
        maquina.setVasosGrande(new Vaso(5, 7));
        maquina.setCafetera(new Cafetera(40));
        maquina.setAzucarero(new Azucarero(20));

        Scanner in = new Scanner(System.in);
        System.out.println("=== MÁQUINA DE CAFÉ ===");
        while (true) {
            mostrarInventario(maquina);
            System.out.println();
            System.out.println("1) Seleccione el tamaño del vaso");
            for (int i = 0; i < NOMBRES.length; i++) {
                System.out.println("   " + (i + 1) + ". " + NOMBRES[i]);
            }
            System.out.println("   0. Salir");
            int opcion = leerEntero(in, "Opción: ", 0, 3);
            if (opcion == 0) {
                System.out.println("¡Hasta luego!");
                return;
            }

            int azucar = leerEntero(in, "2) Cucharadas de azúcar (0-" + MAX_AZUCAR + "): ", 0, MAX_AZUCAR);

            Vaso vaso = maquina.getTipoDeVaso(TAMANOS[opcion - 1]);
            String resultado = maquina.getVasoDeCafe(vaso, 1, azucar);

            System.out.println();
            if (MaquinaDeCafe.FELICITACIONES.equals(resultado)) {
                System.out.println("Preparando café " + NOMBRES[opcion - 1] + " con " + azucar + " cucharada(s) de azúcar...");
                System.out.print("3) Su café está listo. Presione Enter para recoger el vaso. ");
                if (in.hasNextLine()) {
                    in.nextLine();
                }
                System.out.println(resultado + ", disfrute su café.");
            } else {
                System.out.println(">> " + resultado + ". El pedido se canceló sin gastar nada.");
            }
        }
    }

    private static void mostrarInventario(MaquinaDeCafe m) {
        System.out.println();
        System.out.println("Inventario: vasos P/M/G = "
                + m.getVasosPequeno().getCantidadVasos() + "/"
                + m.getVasosMediano().getCantidadVasos() + "/"
                + m.getVasosGrande().getCantidadVasos()
                + " | café = " + m.getCafetera().getCantidadCafe() + " oz"
                + " | azúcar = " + m.getAzucarero().getCantidadAzucar() + " cdas");
    }

    private static int leerEntero(Scanner in, String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            if (!in.hasNextLine()) {
                System.exit(0);
            }
            String linea = in.nextLine().trim();
            try {
                int valor = Integer.parseInt(linea);
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException ignorada) {
                // se vuelve a preguntar
            }
            System.out.println("Valor inválido, escriba un número entre " + min + " y " + max + ".");
        }
    }
}
