package Actividad8;

public class Personaje {
	
	protected String nombre;
	private int nivel;
	private int hp;
	private int ataque;
	
	
    public Personaje() {
	}


	public Personaje(String nombre, int nivel, int hp, int ataque) {
		this.nombre = nombre;
		this.nivel = nivel;
		this.hp = hp;
		this.ataque = ataque;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public int getNivel() {
		return nivel;
	}


	public void setNivel(int nivel) {
		this.nivel = nivel;
	}


	public int getHp() {
		return hp;
	}


	public void setHp(int hp) {
		this.hp = hp;
	}


	public int getAtaque() {
		return ataque;
	}


	public void setAtaque(int ataque) {
		this.ataque = ataque;
	}

	public void mostrarInfo() {
		System.out.println( "Nombre: "+getNombre() );
		System.out.println( "nivel: "+getNivel() );
		System.out.println( "hp: "+getHp() );
		System.out.println("ataque: "+ getAtaque() );	
	}
	
	public void subirNivel() {
	    setNivel(getNivel() + 1);
	    setHp(getHp() + 10);
	    setAtaque(getAtaque() + 5);
	}
	
	public void recibirDanio(int cantidad) {
	    setHp(getHp() - cantidad);

	    if (getHp() < 0) {
	        setHp(0);
	    }
	}
	
    public boolean estaVivo() {
		    return getHp() > 0;
		}
		
    protected int getataque() {
        return ataque;
    }

}


