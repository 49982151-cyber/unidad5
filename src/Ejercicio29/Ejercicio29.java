package Ejercicio29;

import java.util.Scanner;

public class Ejercicio29 {
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		int[] nums = {1,3,4,5,7,8,9};
		int pos = busquedaBinaria(nums);

		mostrarResultado(nums);

	}

	private static void mostrarResultado(int[]nums, ) {
		System.out.println("Este es su resultado:");
		for (int i = 0; i < nums.length; i++) {
            System.out.println("Índice " + i + ": " + nums.length);
	}	
	}
	

	private static int busquedaBinaria(int[] nums) {
		System.out.println("Escriba el numero que desea buscar:");
		int objetivo=entrada.nextInt();
		  int inicio = 0;
		    int fin    = nums.length - 1;
		    
		    while (inicio <= fin) {
		        int medio = (inicio + fin) / 2;
		        
		        if (nums[medio] == objetivo)
		            return medio;
		        
		        else if (nums[medio] < objetivo)
		            inicio = medio + 1;
		        else
		            fin = medio - 1;
		    }
		    return -1;
	}
}


