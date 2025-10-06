package problema1483;

import java.util.Scanner;

public class Problema1483 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        if ("square".equals(entrada.next())) {
            System.out.println((int)Math.pow(entrada.nextInt(), 2));
        } else {
            System.out.println((int)entrada.nextInt()*entrada.nextInt());
        }
    }

}
