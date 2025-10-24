package src;

public class MaquinaVending {
	
	private final String id;
	
	private final int capacidadGominolas;
	private int numGominolas;
	private int gominolasVendidas;
	
	private final int capacidadRefrescos;
	private int numRefrescos;
	private int refrescosVendidos;
	
	/**
	 * Constructor basico de la clase que deja la
	 * capacidad maxima de gominalas y refrescos a 10.
	 * La máquina comienza completamente vacía.
	 */
	public MaquinaVending(String id) {
		this(id, 10,10);
	}
	
	/**
	 * Constructor que permite configurar la capacidad máxima de de
	 * refrescos y gominolas de la máquina.
	 * La máquina cominenza completamente vacía.
	 * @param capacidadGominolas
	 * @param capacidadRefrescos
	 */
	public MaquinaVending(String id, int capacidadGominolas, int capacidadRefrescos) {
		this.id = id;
				
		this.capacidadGominolas = capacidadGominolas;
		this.capacidadRefrescos = capacidadRefrescos;
		
		this.numGominolas = 0;
		this.gominolasVendidas = 0;
		
		this.numRefrescos = 0;
		this.refrescosVendidos = 0;
	}
	
	/**
	 * Método que recarga por completo los suministros de gominolas
	 * y refrescos hasta llenar el máximo de almacenaje de ambos
	 */
	public void recargaCompleta() {
		recargarGominolas(capacidadGominolas);
		recargarRefrescos(capacidadRefrescos);
	}
	
	/**
	 * Getter para el campo id de la maquina
	 * @return String con el ID
	 */
	public String getId() {
		return this.id;
	}
	
	/**
	 * Método que recarga la cantidad de refrescos especificada. En caso
	 * de que se supere la capacidad máxima de almacenaje, solo se 
	 * almacenarán los refrescos hasta llenar la máquina
	 * @param cantidad numero de refrescos a recargar
	 */
	public void recargarRefrescos(int cantidad) {
		numRefrescos += cantidad;
		
		numRefrescos = (numRefrescos > capacidadRefrescos)
			? capacidadRefrescos
			: numRefrescos;
	}

	/**
	 * Método que recarga la cantidad de gominolas especificada. 
	 * En cado se que supere la capacidad máxima de almacenaje, solo se
	 * almacenarán las gominolas hasta llenar la máquina
	 * @param cantidad
	 */
	public void recargarGominolas(int cantidad) {
		numGominolas += cantidad;
		
		numGominolas = (numGominolas > capacidadGominolas)
				? capacidadGominolas
				: numGominolas;
	}

	/**
	 * Metodo que devuelve el estado del objeto a modod de String
	 * @return String 
	 */
	public String toString() {
		return "Máquina "+ id + ": "+ java.time.LocalDate.now() + " " + java.time.LocalTime.now() +"\n"
				+ "----------------------------------------------------------\n"
				+ "Gominolas: \t" + numGominolas + "\n"
				+ "Refrescos: \t" + numRefrescos + "\n"
				+ "Total vendido: \t" + (gominolasVendidas+refrescosVendidos) + "\t" 
				+ "("+gominolasVendidas+" gominolas) " + "("+refrescosVendidos+" refrescos)\n";
		
		
	}
	
	/**
	 * Método que permite al cliente comprar una unidad de
	 * gominola de la máquina
	 * @return boolean true si quedan existencias
	 * @return boolean false si no quedan existencias
	 */
	public boolean comprarGominola() {
		if(numGominolas > 0) {
			gominolasVendidas ++;
			numGominolas--;
			System.out.println("Se ha comprado una gominola");
			return true;
		}
		System.out.println("No se ha podido comprar una gominola porque no quedan.");
		
		return false;
	}
	
	/**
	 * Método que permite al cliente comprar una unidad de
	 * refresco de la máquina
	 * @return boolean true si quedan existencias
	 * @return boolean false si no quedan existencias
	 */
	public boolean comprarRefresco() {
		if(numRefrescos > 0) {
			refrescosVendidos ++;
			numRefrescos--;
			System.out.println("Se ha comprado un refresco.");
			return true;
		}
		System.out.println("No se ha podido comprar un refresco porque no quedan.");
		return false;
	}
	
//	/**
//	 * Metodo auxiliar para reusar el codigo de compra de
//	 * la máquina.
//	 * Comprueba que queden existencias y en caso de que haya, 
//	 * resta una al total.
//	 * @param cantidad, el objeto integer con la cantidad 
//	 * que queda en la máquina
//	 * @return boolean true si quedan existencias
//	 * @return boolean false si no quedan existencias
//	 */
//	private boolean comprar(int[] cantidad) {
//		if(cantidad[0] > 0) {
//			cantidad[0]--;
//			return true;
//		}
//		return false;
//	}

}
