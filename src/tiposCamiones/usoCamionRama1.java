package tiposCamiones;
import java.util.ArrayList;

public class usoCamionRama1 {
	 // Inicialización de elementos de la branches1 = usoCamionesRama1
	 public static void main(String[] args) {
	        Camion miCamion = new Camion();
	        System.out.println("Probando el uso de Camion desde UsoCamion1");

	 // Ejemplo de nueva funcionalidad
	 miCamion.setCarga(5000);
	 System.out.println("Camion con carga de: " + miCamion.getCarga() + " kg");
	    }
}
