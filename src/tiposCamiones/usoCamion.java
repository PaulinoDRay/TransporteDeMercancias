package tiposCamiones;
import java.util.ArrayList;

public class usoCamion {
	// En esta sección se Inicializan los elementos de la lista de tipo de Camiones.	
	public static void main(String[] args) {
	ArrayList<Camion> listaCamiones = new ArrayList<Camion>();
	
	// A continuación se añaden 5 cAmiones.
	listaCamiones.add(new Camion("CAMION 001","VOLVO     ","HT-600    ", 2010,0));
	listaCamiones.add(new Camion("CAMION 002","DODGE     ","D1000     ", 1990,0));
	listaCamiones.add(new Camion("CAMION 003","TOYOTA    ","HINO      ", 2018,0));
	listaCamiones.add(new Camion("CAMION 004","HYUNDAI   ","FT 4700   ", 2003,0));
	listaCamiones.add(new Camion("CAMION 005","FORD      ","PICKU UP  ", 2015,0));
	
	// Listar los camiones
		for(Camion ObjCA:listaCamiones)
			System.out.print(ObjCA.toString());
	}
}
