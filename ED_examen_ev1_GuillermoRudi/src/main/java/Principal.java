

import java.util.Scanner;


public class Principal {
	
	public static void main(String[] args) 
	{
	Scanner scan = new Scanner(System.in);
	
	System.out.println("Codigo de referencia: ");
	String codigoReferencia = scan.nextLine();
	
	System.out.println("Modelo: ");
	String modelo = scan.nextLine();
	
	System.out.println("Categoria: ");
	String categoria = scan.nextLine();
	
	System.out.println("El precio es: ");
	String precioBase = scan.nextLine();
	
	System.out.println("Tenemos de stock: ");
	String stock = scan.nextLine();
	
	System.out.println("¿Es reacondicionado?: ");
	String reacondicionado = scan.nextLine();
	
	
	ComponentePC comp1 = new ComponentePC();
	
	System.out.println("Código de referencia: " + comp1.getCodigoReferencia());
	System.out.println("Modelo: " + comp1.getModelo());
	System.out.println("Categoria: " + comp1.getCategoria());
	System.out.println("El precio es: " + comp1.CalcularPrecioFinal());
	System.out.println("Tenemos de stock: " + comp1.getStock());
	System.out.println("¿Es reacondicionado?: " + comp1.isReacondicionado());
	
    System.out.println(comp1);
    System.out.println(comp1.toString());
    
ComponentePC comp2 = new ComponentePC();
	
	System.out.println("Código de referencia: " + comp2.getCodigoReferencia());
	System.out.println("Modelo: " + comp2.getModelo());
	System.out.println("Categoria: " + comp2.getCategoria());
	System.out.println("El precio es: " + comp2.CalcularPrecioFinal());
	System.out.println("Tenemos de stock: " + comp2.getStock());
	System.out.println("¿Es reacondicionado?: " + comp2.isReacondicionado());
	
    System.out.println(comp2);
    System.out.println(comp2.toString());

    System.out.println("\n\n");

    System.out.println(comp1.equals(comp2));
    
    System.out.println("¿Cuántas unidades desea adquirir de comp2? ");
    
    if (comp2 < stock) 
	{
		System.out.println("Se ha cancelado el pedido.");

	}
	else 
	{
		System.out.println("El pedido se ha confirmado.");
	}
    
    }
	}


