package tiposCamiones;

public class Camion {
	// Campos o atributos
	private String idCamion;
	private String marca;
	private String modelo;
	private int año;
	
	// Nuevo atributo para branches1 - usoCamionRama1
    private int carga;
    
	// A partir de esta parte están los Métodos Constructores
	public Camion() {
	}


	
	public Camion(String idCamion, String marca, String modelo, int año, int carga) {
		this.idCamion = idCamion;
		this.marca = marca;
		this.modelo = modelo;
		this.año = año;
		this.carga = carga;  // En bramches1 - usoCamionRama1
	}


	// Método constructor de escritura y lectura (set/get)
	public String getIdCamion() {
		return idCamion;
	}

	public void setIdCamion(String idCamion) {
		this.idCamion = idCamion;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getAño() {
		return año;
	}

	public void setAño(int año) {
		this.año = año;
	}
	
	// En bramches1 - usoCamionRama1
	public int getCarga() {
        return carga;
    }
	
	 public void setCarga(int carga) {
	        this.carga = carga;
	}


	@Override
	 //Método toString
	public String toString() {
		return "Camion IdCAMIÓN=" + idCamion + 
				"\tMARCA=" + marca + 
				"\tMODELO=" + modelo + 
				"\tAÑO=" + año + 
				"\tCARGA=" + carga + "kg\n]";
	}
}
