package com.JoekerC7.app;

import java.util.Scanner;

public class Main {
	
	public static void exercicio1() {
		 Scanner scanner = new Scanner(System.in);
	        
	        
	        String[] meses = {
	            "", "Janeiro", "Fevereiro", "Março", "Abril",
	            "Maio", "Junho", "Julho", "Agosto",
	            "Setembro", "Outubro", "Novembro", "Dezembro"
	        };
	        
	        int numero;
	        
	        
	        numero = scanner.nextInt();
	        
	        
	        while (numero != 0) {
	            if (numero < 1 || numero > 12) {
	                System.out.println("mês inválido");
	            } else {
	                System.out.println(meses[numero]);
	            }
	            
	            numero = scanner.nextInt();
	        }
	        scanner.close();
	}
	public static void exercicio2() {
		
		        Scanner scanner = new Scanner(System.in);
		        
		        int contador = 0;  
		        
		        
		        for (int i = 1; i <= 10; ++i) {
		            int idade = scanner.nextInt();
		            
		            if (idade >= 18) {
		                contador++;
		            }
		        }
		        System.out.println(contador);
		        
		        scanner.close();
		    }
    public static void main(String[] args) {
    	exercicio2();	
    }
}