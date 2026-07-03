package Ejercicio30;

import java.net.MulticastSocket;
import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio30 {
	static Scanner entrada = new Scanner(System.in);
	static ArrayList<String> nombreAlumno = new ArrayList<>();
	static ArrayList<Integer> notaAlumno = new ArrayList<>();

	public static void main(String[] args) {
		menu();
	}

	private static void cargarDatos(ArrayList<Integer> notaAlumno, ArrayList<String> nombreAlumno) {
		System.out.println("----BIENVENIDO----");
		System.out.println("Cuando desea terminar esciba fin");
		while (true) {
			System.out.println("Por favor Ingrese el nombre del alumno:");
			String nombre = entrada.next();
			if (nombre.equalsIgnoreCase("fin")) {
				menu();
				break;
			}
			nombreAlumno.add(nombre);
			System.out.println("Ingrese su nota:");
			int notas = entrada.nextInt();
			notaAlumno.add(notas);
		}

	}

	private static void ordenar(ArrayList<String> nombreAlumno, ArrayList<Integer> notaAlumno) {
		for (int i = 1; i < notaAlumno.size(); i++) {
			int notaActual = notaAlumno.get(i);
			String nombreActual = nombreAlumno.get(i);
			int j = i - 1;

			// Mayor a menor: movemos cuando la nota de la izq es MENOR
			while (j >= 0 && notaAlumno.get(j) < notaActual) {
				notaAlumno.set(j + 1, notaAlumno.get(j)); // mover nota
				nombreAlumno.set(j + 1, nombreAlumno.get(j)); // mover nombre (mismo índice)
				j--;
			}
			notaAlumno.set(j + 1, notaActual); // insertar nota en su lugar
			nombreAlumno.set(j + 1, nombreActual); // insertar nombre en su lugar
		}
		System.out.println("Ranking:");
		int alumno = nombreAlumno.size();
		for (int i = 0; i < alumno; i++) {
			System.out.println((i + 1) +"."+ nombreAlumno.get(i));
		
			System.out.println("Nota: " + notaAlumno.get(i));
		}
	    menu();
	}

	private static void buscarAlumno(ArrayList<String> nombreAlumno, ArrayList<Integer> notaAlumno) {
	
			System.out.print("Escriba el nombre del alumno que quiera encontrar:");
		
	
		String alumnoBuscado =entrada.next();

	    int pos = nombreAlumno.indexOf(alumnoBuscado);  // búsqueda lineal

	    if (pos != -1) {
	        System.out.println(alumnoBuscado + " → nota: " + notaAlumno.get(pos));
	    } else {
	        System.out.println("No se encontró ese alumno.");
	    }
	
	    menu();
	}



	private static void mostraRanking(ArrayList<String> nombreAlumno, ArrayList<Integer> notaAlumno) {
		int nota = notaAlumno.size();
		for (int i = 0; i < nota; i++) {
			System.out.println((i + 1) + "." + nombreAlumno.get(i));
			System.out.println("Nota: " + notaAlumno.get(i));
			System.out.println();
		}
		menu();
	}

	private static void menu() {
		System.out.println("---BIENVENIDO CRACK---");
		System.out.println("Seleccione la opcion que desea:");
		System.out.println("1.Cargar lista de alumnos y notas");
		System.out.println("2.Mostrar Ranking");
		System.out.println("3.Buscar alumno dentro de la lista");
		System.out.println("4.SALIR");
		int opciones = entrada.nextInt();
		switch (opciones) {
		case 1:
			cargarDatos(notaAlumno, nombreAlumno);
			break;
		case 2:
			ordenar(nombreAlumno,notaAlumno);
			break;
		case 3:
			buscarAlumno(nombreAlumno,notaAlumno);
			break;
		case 4:
		
			break;
		
		default:
			System.out.println("Opción no válida.");
			break;
		}

	}
	

}
