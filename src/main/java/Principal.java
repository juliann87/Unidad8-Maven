import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		//Mensaje inicial
		System.out.println("Este programa es una utilidad basica para manejar el stock y las ventas de la tienda PCComponentesDAM.");
		
		//Declaraciones iniciales
		ComponentePC comp1 = new ComponentePC("HW-1924","Nvidia 5090","GPU",123.6,5,false); //Primer componente ya creado por defecto
		Scanner scanner = new Scanner(System.in);
		
		//Obtener segundo componente de usuario y crear segundo componente
		System.out.println("\nEl primer componene ya viene creado, vamos a crear el segundo.");
		
		System.out.print("Introduce un código de referencia: ");
		String codigoReferencia = scanner.nextLine();
		
		System.out.print("Introduce un modelo: ");
		String modelo = scanner.nextLine();
		
		System.out.print("Introduce una categoria (CPU, GPU, RAM, PLACA): ");
		String categoria = scanner.nextLine();
		
		System.out.print("Introduce un precio base (€): ");
		double precioBase = Float.parseFloat(scanner.nextLine());
		
		System.out.print("Introduce un stock: ");
		int stock = Integer.parseInt(scanner.nextLine());
		
		System.out.print("Introduce si es reacondicionado (true o false): ");
		boolean reacondicionado = Boolean.parseBoolean(scanner.nextLine());
		
		ComponentePC comp2 = new ComponentePC(codigoReferencia,modelo,categoria,precioBase,stock,reacondicionado);
		
		//Mostrar ficha completa
		System.out.println("\nFicha completa de los dos componentes:");
		System.out.println(comp1);
		System.out.println(comp2);
		
		//Control de dulicados
		System.out.print("\nControl de duplicados: ");
		
		if(comp1.equals(comp2)) {
			//Mensaje en caso de dulicados
			System.out.println("Ambos componentes son el mismo.");
		} else {
			//Mensaje en caso de NO dulicados
			System.out.println("Ambos componentes NO son el mismo.");
		}
		
		
		//Simulación de venta
		System.out.println("\nIniciando simulación de venta.");
		
		System.out.print("Introduce cuanta cantidad desas comprar del 2º componente: ");
		String unidadesStr = scanner.nextLine();
		int unidades = Integer.parseInt(unidadesStr);
		
		if(comp2.procesarVenta(unidades)) {
			//Mensaje venta correcta
			System.out.println("El pedido ha quedado confirmado.");
		} else {
			//Mensaje venta fallida
			System.out.println("El pedido ha sido cancelado.");
		}
		
		//Final del programa
		System.out.println("\nFinal del programa alcanzado...");
		scanner.close();
	}

}