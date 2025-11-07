public class App {
    public static void main(String[] args) throws Exception {
        boolean correcto = false;
        int altura = 0;
        while (!correcto) {
            try {
                altura = Integer.parseInt(System.console().readLine("Por favor, introduzca la altura del rombo: "));
                correcto = (altura >= 3 && altura % 2 != 0) ? true : false;
                if (!correcto) 
                    System.out.println("Datos incorrectos. Debe introducir una altura impar mayor o igual a 3.");
            } catch (NumberFormatException ex) {
                System.out.println("Introduzca un número valido.");
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error inesperado");
            }
        }
        int espaciosFuera = (int) Math.floor(altura / 2.0);
        int espaciosDentro = 0;
        int medio = 0;

        while (medio != altura) {
            for (int i = 0; i < espaciosFuera; i++) {
                System.out.print(" ");
            }
            System.out.print("*");
            for (int j = 0; j < espaciosDentro; j++) {
                System.out.print(" ");
            }

            if (medio > 0 && medio < altura - 1)
                System.out.print("*");
            System.out.println("");
            int sumaDentro = 0;
            medio++;
            if (medio > 1 && medio < altura - 1) {
                sumaDentro = 2;
            } else
                sumaDentro = 1;
            int sumaFuera = (medio >= (int) Math.ceil(altura / 2.0)) ? 1 : -1;
            sumaDentro *= (medio >= (int) Math.ceil(altura / 2.0)) ? -1 : 1;
            espaciosFuera += sumaFuera;
            espaciosDentro += sumaDentro;
        }
    }
}
