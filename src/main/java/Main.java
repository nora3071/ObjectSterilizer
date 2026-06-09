import dao.Archivo;
import models.Estudiante;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Archivo<ArrayList<Estudiante>> file = new Archivo<>("student.dat");
        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        System.out.print("¿Cuántos estudiantes desea ingresar?: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < cantidad; i++) {
            System.out.println("\nEstudiante #" + (i + 1));

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Edad: ");
            int edad = sc.nextInt();
            sc.nextLine();

            estudiantes.add(new Estudiante(nombre, edad));
        }

        System.out.println(file.save(estudiantes));

        ArrayList<Estudiante> listaLeida = file.read();

        if (listaLeida != null && !listaLeida.isEmpty()) {
            System.out.println("\nEstudiantes guardados:");

            for (Estudiante estudiante : listaLeida) {
                System.out.println(estudiante);
            }
        } else {
            System.out.println("Archivo vacío");
        }

        sc.close();
    }
}