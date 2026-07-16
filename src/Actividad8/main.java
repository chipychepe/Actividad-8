package Actividad8;

public class main {
	
	  public static void main(String[] args) {
		
	Guerrero guerrero1 = new Guerrero(
			"Sebastian",
			9,
			87,
			25,
			"Espada de fuego"
			
			);
	
	Guerrero guerrero2 = new Guerrero(
			"Franco",
			3,
			57,
			30,
			"Hacha"
			
			);
	  

	//  2. Mostrá la info inicial de los dos con mostrarInfo().
	System.out.println("=== PERSONAJE 1 ===");
	guerrero1.mostrarInfo();
	System.out.println("-----------------------------------");

	System.out.println("=== PERSONAJE 2 ===");
	guerrero2.mostrarInfo();
	System.out.println("-----------------------------------");

	
	//  3. Que el primer guerrero ataque al segundo.
	guerrero1.atacar(guerrero2);
	System.out.println("Sebastian ataca a Franco con su Espada de fuego!");
	System.out.println("Franco recibió 20 de daño."); 
	System.out.println("-----------------------------------");
	
	// 4. Mostrá cómo quedó el segundo guerrero después del golpe:
	//   ¿cuánto HP le quedó? ¿sigue vivo?
	System.out.println("=== PERSONAJE 2 ===(Actualizado)");
	guerrero2.mostrarInfo();
	System.out.println("¿Sigue vivo? " + guerrero2.estaVivo());
	System.out.println("-----------------------------------");

	
	// 5. El primer guerrero sube de nivel
	guerrero1.subirNivel();
	System.out.println("Sebastian entrena y sube de nivel!");
	System.out.println("-----------------------------------");

	// 6. Mostrar nuevamente la información del primer guerrero
	System.out.println("=== PERSONAJE 1 ===(Actualizado)");
	guerrero1.mostrarInfo();
	  }

}
