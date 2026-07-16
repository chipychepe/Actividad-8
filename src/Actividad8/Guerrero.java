package Actividad8;

public class Guerrero extends Personaje{
	
	private String arma;

	public Guerrero(String nombre, int nivel, int hp, int ataque, String arma) {
		super( nombre,  nivel,  hp,  ataque);
		this.arma = arma;
	}
	
	public String getArma() {
		return arma;
	}

	public void setArma(String arma) {
		this.arma = arma;
	}

	public void atacar(Personaje objetivo) {
	    objetivo.recibirDanio(getAtaque());
	    
	    if (!objetivo.estaVivo()) {
	        System.out.println(objetivo.getNombre() + " ha sido derrotado.");
	    }
	}
	
	public void mostrarInfo() {
		System.out.println( "Nombre: "+getNombre() );
		System.out.println( "nivel: "+getNivel() );
		System.out.println( "hp: "+getHp() );
		System.out.println("ataque: "+ getAtaque() );	
		System.out.println("arma: "+ getArma() );
	}

}
