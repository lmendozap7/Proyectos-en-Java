package problema1120;

public class Problema1120 {

    public static void main(String[] args) {
        String cadena = "";
        for (int i = 1; i < 5175; i++) {
            for (int j = 1; j < i; j++) {
                cadena = cadena.concat(String.valueOf(j));
            }
        }
//        System.out.println(cadena);
        System.out.println(cadena.length());
    }

}
