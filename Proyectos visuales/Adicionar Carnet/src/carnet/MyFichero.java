package carnet;

import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

public class MyFichero {

    static String nomFichero = "C:/Temp/CarnetBD.txt";
    private ArrayList<Carnet> car;

    public MyFichero() {
        car = new ArrayList<Carnet>();
    }

    public void addCarnet(Carnet d) {
        car.add(d);
    }

    public void removeCarnet(Carnet d) {
        car.add(d);
    }

    public void saveCarnet() throws Exception {
        PrintWriter file = new PrintWriter(new BufferedWriter(new FileWriter(nomFichero)));
        file.println(car.size());

        for (Carnet v : car) {
            file.print(v.getCI() + ",");
            file.print(v.getNombre() + ",");
            file.print(v.getPeso() + ",");
            file.print(v.getColor() + ",");
            file.println(v.getDirecc() + ",");
        }

        file.close();
    }

    public static ArrayList<Carnet> LoadCarnet() throws Exception {
        DataInputStream file = new DataInputStream(new FileInputStream(nomFichero));


        int cant = Integer.parseInt(file.readLine());

        ArrayList<Carnet> ca = new ArrayList<Carnet>(cant);


        for (int i = 0; i < cant; i++) {
            String line = file.readLine();
            String[] elements = line.split(",");

            ca.add(new Carnet(elements[0], elements[1], elements[2], elements[3], elements[4]));
        }


        file.close();
        return ca;
    }

    public void setCar(ArrayList<Carnet> c) {
        this.car = c;
    }

    public ArrayList<Carnet> getCar() {
        return car;
    }

    public Object[][] getDatos() {
        Object[][] datos = new Object[car.size()][5];
        for (int i = 0; i < car.size(); i++) {
            datos[i][0] = car.get(i).getNombre();
            datos[i][1] = car.get(i).getDirecc();
            datos[i][2] = car.get(i).getCI();
            datos[i][3] = car.get(i).getPeso();
            datos[i][4] = car.get(i).getColor();
        }
        return datos;
    }
}
