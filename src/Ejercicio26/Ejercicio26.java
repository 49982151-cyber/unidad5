package Ejercicio26;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Ejercicio26 {
	
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {

		
	ArrayList <Integer>nums=	ingresarNumeros();
		ordenarBurbuja(nums);
		mostrarLista(nums);
		medirTiempo(nums);
		
	
	}
	

	private static void mostrarLista(ArrayList <Integer>nums) {
		System.out.println("Esta es su lista oredenada:");
		for (int i = 0; i < nums.size(); i++) {
            System.out.println("Índice " + i + ": " + nums.get(i));
        }
	}

	private static void ordenarBurbuja(ArrayList<Integer> nums) {		   
			    int n = nums.size();
			    for (int i = 0; i < n-1; i++) {
			        for (int j = 0; j < n-i-1; j++) {
			            if (nums.get(j) > nums.get(j+1)) {
			                int aux = nums.get(j);
			                nums.set(j,   nums.get(j+1));
			                nums.set(j+1, aux);
			            }
			        }
			    }
			  
	}

	private static void medirTiempo (ArrayList<Integer> nums) {
		long inicio = System.nanoTime();

		ordenarBurbuja(nums); 

		long fin = System.nanoTime();
		long tiempoNs = fin - inicio;

		System.out.println("Tiempo: " + tiempoNs + " ns");
		System.out.println("Tiempo: " + tiempoNs / 1_000_000.0 + " ms");
	}





	private static ArrayList<Integer> ingresarNumeros() {
		ArrayList<Integer> numeros = new ArrayList<>();
		System.out.println("----BIENVENIDO----");
		System.out.println("Ingrese 4 numeros enteros:");
		for(int i = 0 ; i<4; i++) {
			System.out.println("Numeros:");
		
	int numerosIngresados=entrada.nextInt();
	
	numeros.add(numerosIngresados);
	}
		System.out.println("Esta es su lista:"+numeros);
	return numeros;
	}

}
