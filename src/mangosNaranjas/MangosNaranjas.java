package mangosNaranjas;

public class MangosNaranjas {
	int mangos;
	int naranjas;
	
	//datos con los que se va a trabajar es decir atributos
	
	public MangosNaranjas(int mangos, int naranjas) {
		super();
		this.mangos = mangos;
		this.naranjas = naranjas;
	}//constructor
	
	// Algoritmo ideal Euclides calcula el MCD
	//ciclo while se repite hasta que ya no queda residuo
	// Mientras b no sea cero
	// Guarda el valor actual de b en temp
	// b se convierte en el residuo de a entre b
	// a toma el valor que estaba en b (el guardado en temp)
	//temp variable temporal para guarda dato
	// Cuando b es cero, a es el MCD
	
    private int mcd(int a, int b) {
    	
        while (b != 0) {  
            int temp = b; 
            b = a % b;    
            a = temp;     
        }//ciclo while
        return a;         
    }//algoritmo
	
    //metodo con la informacion requerida a imprimir
    public void imprimir() {
        int cajas = mcd(mangos, naranjas);
        int mangosPorCaja = mangos / cajas;
        int naranjasPorCaja = naranjas / cajas;

        System.out.println("El número de cajas es: " + cajas);
        System.out.println("El número de mangos en una caja es: " + mangosPorCaja);
        System.out.println("El número de naranjas en una caja es: " + naranjasPorCaja);
        
    }//metodo imprimir
}//clase mangosNaranjas
