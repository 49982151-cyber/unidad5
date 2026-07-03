package Ejercicio27;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio27 {
	static Scanner entrada = new Scanner(System.in);
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <Integer>nums=	ingresarNumeros();
		ordenarInsercion(nums);
		mostrarLista(nums);
		medirTiempo(nums);
		
	
	}
		
	
	private static void mostrarLista(ArrayList <Integer>nums) {
		System.out.println("Esta es su lista oredenada:");
		for (int i = 0; i < nums.size(); i++) {
            System.out.println("Índice " + i + ": " + nums.get(i));
        }
	}

	private static void ordenarInsercion(ArrayList<Integer> nums) {		   
		for (int i = 1; i < nums.size(); i++) {
	        int actual = nums.get(i);
	        int j = i - 1;
	        while (j >= 0 &&
	               nums.get(j) > actual) {
	            nums.set(j+1, nums.get(j));
	            j--;
	        }
	        nums.set(j+1, actual);
	    }
			            
			  	  
	}

	private static void medirTiempo (ArrayList<Integer> nums) {
		long inicio = System.nanoTime();

		ordenarInsercion(nums); 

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


