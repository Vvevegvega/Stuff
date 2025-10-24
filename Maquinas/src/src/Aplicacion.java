package src;

import java.util.ArrayList;
import java.util.Scanner;

public class Aplicacion {
	
	private boolean pararAplicacion;
	private boolean listadoDetallado;
	
	private Scanner scan;
	
	private ArrayList<MaquinaVending> maquinas;
	private MaquinaVending maquinaSelecionada;
	
	public Aplicacion() {
		pararAplicacion = false;
		listadoDetallado = false;
		
		scan = new Scanner(System.in);
		maquinas = new ArrayList<MaquinaVending>();
	}
	
	public static void main(String[] args) {
		Aplicacion aplicacion = new Aplicacion();
		aplicacion.execute();
	}

	/**
	 * Método principal que ejecuta la aplicación
	 * Muestra la lista de maquinas a usar y permite elegir con
	 * cual trabajar
	 */
	private void execute() {
		mostrarIntroAplicación();
		printSeparador();
		while(pararAplicacion == false) {
			if(maquinaSelecionada == null) {
				mostrarListadoMaquinas();
				mostrarOpcionesDeMaquinas();
				realizarOpcionesDeMaquinas();
				
			}else {
				mostrarMáquina(maquinaSelecionada);
				mostrarOpciones();
				selecOpcion();
			}
			printSeparador();
		}
		mostrarExitAplicacion();
	}


	/**
	 * Muestra el listado de opciones que pueden ser ejecutadas
	 * asi como sus respectivos comandos para usarlas
	 */
	private void mostrarOpcionesDeMaquinas() {
		System.out.println("");
		System.out.println("Escriba la operación que desee realizar:");
		System.out.println("1 - Borrar máquina");
		System.out.println("2 - Crear máquina");
		System.out.println("3 - Mostra detalle de maquinas");
		System.out.println("4 - Usar maquina");
		System.out.println("");
		System.out.println("0 - Salir");
	}
	/**
	 * Lee y ejecuta el comando especificado por pantalla
	 */
	private void realizarOpcionesDeMaquinas() {
		int opcion = scan.nextInt();
		
		switch(opcion) {
		case 1:{
			borrarMaquina();
			break;
		}
		case 2 :{
			crearMaquina();
			break;		
		}
		case 3:{
			cambiarDetalleListadoMaquinas();
			break;
		}
		case 4:{
			selectMaquina();
			break;
		}
		case 0:{
			salirDeMaquinaSelecionada();
			cerrarAplicación();
			break;	
		}
		default:
			System.out.println("Instruccion desconocida, por favor pruebe otra vez");
			realizarOpcionesDeMaquinas();
			break;
		}
	}

	/**
	 * Método que cierra la aplicación dejando el valor de salir del bucle a true
	 */
	private void cerrarAplicación() {
		this.pararAplicacion = true;
	}

	/**
	 * Cambia el modo en que se muestra el listad od e maquinas del menu principal
	 */
	private void cambiarDetalleListadoMaquinas() {
		listadoDetallado = listadoDetallado 
				? false
				: true;
	}

	/**
	 * Método que se encarga de eliminar una máquina dado su
	 * identificador
	 */
	private void borrarMaquina() {
		System.out.println("Escriba el ID de la máquina a borrar");
		System.out.println("(Cancelar: c)");
		String idMaquina = scan.next();
		
		if(idMaquina.equals("c") || idMaquina.equals("Cancelar")) {
			System.out.println("Borrado cancelado");
		}else {
			MaquinaVending borrar = getMaquina(idMaquina); 
			if(borrar == null) {
				System.out.println("No se ha podido encontrar una máquina con ID: " + idMaquina);
				System.out.println("Por favor compruebe el id y pruebe de nuevo");
				borrarMaquina();
			}else {
				maquinas.remove(borrar);
				System.out.println("La máquina con ID: " + idMaquina + " ha sido borrada");
			}
		}
	}
	
	/**
	 * Método que, dado un Id, devuelve la maquina existente con dicho id
	 * o null en caso de que no exista
	 * @param idMaquina maquina a buscar
	 * @return máquina con el id provisto
	 * @return null en caso de no encontrar maquina
	 */
	private MaquinaVending getMaquina(String idMaquina) {
		for(MaquinaVending m : maquinas) {
			if(m.getId().equals(idMaquina)) {
				return m;
			}
		}
		return null;
	}

	/**
	 * Metodo encargado de la creación de una nueva máquina. Llama por separado
	 * a los metodos para crear cada atributo de la maquina de manera correcta
	 * usando el input del usuario
	 */
	private void crearMaquina() {
		String id = crearMaquinaId();
		
		System.out.println("Capacidad de golosinas:");
		int maxGominolas = crearMaquinaCapacidad();
		
		System.out.println("Capacidad de refrescos:");
		int maxRefrescos = crearMaquinaCapacidad();
		
		maquinas.add(new MaquinaVending(id, maxGominolas, maxRefrescos));
		System.out.println("Máquina con id: " + id + " ha sido añadida exitosamente");
	}

	/**
	 * Metodo que se encarga de obtener el valor de capacidad de almacenaje por
	 * el usuario. El valor debe ser positivo, permitimos valor 0 en caso de que
	 * no se desee vender un tipo de producto
	 * @return int numero maximo de capacidad
	 */
	private int crearMaquinaCapacidad() {
		System.out.println("Por favor, escriba el valor maximo de almacenamiento");
		int capacidad = scan.nextInt();
		
		if(capacidad < 0) {
			System.out.println("La capacidad debe ser positiva");
			return crearMaquinaCapacidad();
		}
		return capacidad;
	}

	/**
	 * Metodo recursivo que obtiene del usuario el id para la nueva maquina y comprueba que
	 * es correcto y que no esta ya en uso por otra máquina
	 * @return id correcto obtenido del usuario
	 */
	public String crearMaquinaId() {
		System.out.println("Por favor introduzca el identificador unico de la maquina");
		String id = scan.next();
		
		if(id.isBlank() || !id.equals(id.trim())) {
			System.out.println("ID invalido: No se pueden usar espacios en blanco");
			return crearMaquinaId();
		}
		
		if(getMaquina(id) != null) {
			System.out.println("ID inválido: El ID ya esta en uso");
			return crearMaquinaId();
		}
		return id;
	}

	/**
	 * Muestra por pantalla el listado de maquinas que se pueden utilizar
	 * asi como su estado actual. Dependiendo del nivel de detalle seleccionado 
	 * de la aplicacion, se mostrara una informacion u otra
	 */
	private void mostrarListadoMaquinas() {
		for(MaquinaVending m : maquinas) {
			mostrarMáquina(m);
		}
	}

	/**
	 * Método que muestra por pantalla la info de la maquina deseada
	 * @param m maquina a mostrar 
	 */
	private void mostrarMáquina(MaquinaVending m) {
		if(listadoDetallado) {
			System.out.println(m.toString());
		}else {
			System.out.print(m.getId() + " ");
		}
	}
	
	/**
	 * Método que se encarga de seleccionar una máquina para hacer uso de ella
	 * @param id
	 */
	private void selectMaquina() {
		System.out.println("Escriba el ID de la máquina que desea manejar.");
		System.out.println("(Cancelar c)");
		String id = scan.next();
		if(id.equals("c")) {
			System.out.println("Operación cancelada");
		}else {
			
			maquinaSelecionada = getMaquina(id);
			if(maquinaSelecionada == null) {
				System.out.println("No se ha encontrado máquina con ID: "+ id);
				System.out.println("Por favor compruebe el ID y pruebe de nuevo");
				selectMaquina();
			}else {
				System.out.println("Máquina " + id + " encontrada con éxito");
			}
		}

	}

	/**
	 * Metodo que muestra por pantalla las acciones que se puedes
	 * realizar con la maquina
	 */
	private void mostrarOpciones() {
		System.out.println("");
		System.out.println("Escriba la operación que desee realizar:");
		System.out.println("1 - Comprar");
		System.out.println("2 - Mostrar detalle de maquinas");
		System.out.println("3 - Recargar");
		System.out.println("");
		System.out.println("9 - Volver");
		System.out.println("0 - Salir");

	}
	
	/**
	 * Método que se encarga de realizar una opcion seleccionada por el
	 * usuario
	 */
	private void selecOpcion() {
		int opcion = scan.nextInt();
		
		switch(opcion) {
		case 1:{
			comprar();
			break;
		}
		case 2 :{
			cambiarDetalleListadoMaquinas();
			break;
		}
		case 3:{
			recargar();
			break;
		}
		case 9:{
			salirDeMaquinaSelecionada();
			break;
		}
		case 0:{
			salirDeMaquinaSelecionada();
			cerrarAplicación();
			break;
		}
		default:
			System.out.println("Instruccion desconocida, por favor pruebe otra vez");
			realizarOpcionesDeMaquinas();
			break;
		}
	}

	/**
	 * Método que se encarga de salir del menu especifico de maquina para volver
	 * al listado general de las máquinas 
	 */
	private void salirDeMaquinaSelecionada() {
		this.maquinaSelecionada = null;
	}

	/**
	 * Método que se encarga de recargar la maquina que esta seleccionada.
	 * Se podrá recargar una cantidad especifica, o recargar por completo
	 */
	private void recargar() {
		System.out.println("Elija el tipo de recarga que desea");
		System.out.println("1 - Entera");
		System.out.println("2 - Parcial");
		System.out.println("");
		System.out.println("9 - Volver");
		System.out.println("0 - Salir");
		
		int opcion = scan.nextInt();
		switch(opcion) {
		case 1:{
			maquinaSelecionada.recargaCompleta();
			break;	
		}
		case 2:{
			recargaParcial();
			break;
		}
		case 9:{
			salirDeMaquinaSelecionada();;
			break;
		}
		case 0:{
			salirDeMaquinaSelecionada();
			cerrarAplicación();
			break;
		}
		default:
			System.out.println("Elemento no encontrado por favor pruebe otra vez");
			break;
		}
	}
	
	private void recargaParcial() {
		System.out.println("Selecione que producto quiere recargar:");
		System.out.println("1 - Golosinas");
		System.out.println("2 - Refrescos");
		System.out.println("");
		System.out.println("9 - Volver");
		System.out.println("0 - Salir");
		
		
		int opcion = scan.nextInt();
		switch (opcion) {
		case 1: {
			int cantidad = getCantidadRecarga();
			maquinaSelecionada.recargarGominolas(cantidad);
			break;
		}
		case 2:{
			int cantidad = getCantidadRecarga();
			maquinaSelecionada.recargarRefrescos(cantidad);
			break;
		}
		case 9:{
			salirDeMaquinaSelecionada();
			break;
		}
		case 0:{
			salirDeMaquinaSelecionada();
			cerrarAplicación();
			break;
		}
		default:
			System.out.println("Elemento no encontrado, pruebe otra vez");;
		}
	}

	private int getCantidadRecarga() {
		System.out.println("Elija la cantidad a recargar");
		int cantidad = scan.nextInt();
		
		if(cantidad <= 0) {
			System.out.println("La cantidad a recargar tiene que ser mayor que zero");
			cantidad = getCantidadRecarga();
		}
		return cantidad;
	}

	/**
	 * Metodo que se encarga de comprar un elemento de la maquina seleccionada
	 */
	private void comprar() {
		System.out.println("Elija el producto que quiere comprar");
		System.out.println("1 - Golosinas");
		System.out.println("2 - Refrescos");
		System.out.println("");
		System.out.println("9 - Volver");
		System.out.println("0 - Salir");
		
		
		int opcion = scan.nextInt();
		switch(opcion) {
		case 1:{
			maquinaSelecionada.comprarGominola();
			break;
		}
		case 2:{
			maquinaSelecionada.comprarRefresco();
			break;
		}
		case 9:{
			break;
		}
		case 0:{
			break;
		}
		default:
			System.out.println("Elemento no encontrado por favor pruebe otra vez");
			break;
		}
	}

	/**
	 * Metodo que muestra por pantalla mesaje de inicio de aplicacion
	 */
	private void mostrarIntroAplicación() {
		System.out.println("Bienvenido a la aplicación de Maquinas Vending.");
		System.out.println("A continuacion, seleccione la maquina a la que quiere acceder");
	}
	
	/**
	 * Muestar un mensaje de que se esta cerrando la aplicación
	 */
	private void mostrarExitAplicacion() {
		System.out.println("Cerrando aplicación");
	}
	
	private void printSeparador() {
		System.out.println("---------------------------------------------------------------------");
	}

//	private void exercise1() {
//		MaquinaVending maquinaA33401 = new MaquinaVending("A33401", 3, 3);
//		System.out.println(maquinaA33401.toString());
//		
//		maquinaA33401.recargaCompleta();
//		System.out.println(maquinaA33401.toString());
//		
//		//Compramos 4 veces a ver si funciona correctamente
//		maquinaA33401.comprarGominola();
//		maquinaA33401.comprarGominola();
//		maquinaA33401.comprarGominola();
//		maquinaA33401.comprarGominola();
//
//		
//		maquinaA33401.comprarRefresco();
//		maquinaA33401.comprarRefresco();
//		
//		System.out.println(maquinaA33401.toString());
//		
//		maquinaA33401.recargarGominolas(1);
//		System.out.println(maquinaA33401.toString());
//		
//		maquinaA33401.recargarRefrescos(5);
//		System.out.println(maquinaA33401.toString());
//	}

}
