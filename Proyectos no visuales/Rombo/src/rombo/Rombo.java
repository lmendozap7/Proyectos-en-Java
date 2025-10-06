package rombo;

import java.util.Scanner;

public class Rombo {

    static final String asteriscoSimple = "* ";
    static String asteriscos = asteriscoSimple;
    static final String espacioSimple = " ";
    static String espacios = espacioSimple;

    static void parteSuperior(int unLado) {
        while (unLado > 0) {
            for (int i = 0; i < unLado - 1; i++) {
                System.out.print(espacioSimple);
            }
            unLado--;
            System.out.println(asteriscos);
            asteriscos += asteriscoSimple;
        }
        asteriscos = asteriscos.substring(0, (asteriscos.length() - 2));
    }

    static void parteInferior(int otroLado) {
        int resguardo = otroLado;
        otroLado = otroLado - 1;

        while ((otroLado > 0) && (asteriscos.length() >= 2)) {

            for (int i = 1; i < otroLado; i++) {
                if (asteriscos.length() <= 2) {
                    break;
                }
                System.out.print(espacios);
                espacios += espacioSimple;
                asteriscos = asteriscos.substring(0, asteriscos.length() - 2);
                System.out.println(asteriscos);

            }
            otroLado--;
        }
        if (resguardo == 2) {
            System.out.println(" *");
        }
        System.out.println("Hecho por lui$m@");
    }

    public static void main(String[] args) {
        System.out.println("Entre la longitud del lado del rombo: ");
        Scanner leer = new Scanner(System.in);
        int lado = leer.nextInt();
        parteSuperior(lado);
        parteInferior(lado);
    }

}
