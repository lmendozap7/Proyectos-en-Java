/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package Model;

import java.util.ArrayList;

public class Clase {
 private String modificador;
 private String nombre;
 private boolean hereda;
 private String claseHereda;
 private String tipoClase;
 private String tipoOtraClase;
 private ArrayList<Variable> atributos;
 public Clase(String modificador, String nombre, boolean hereda,String tipoClase,String tipoOtraClase, String claseHereda) {
	super();
	this.modificador=modificador;
	this.nombre = nombre;
	this.hereda = hereda;
	this.tipoClase=tipoClase;
	this.claseHereda = claseHereda;
        this.tipoOtraClase=tipoOtraClase;
	atributos = new ArrayList<Variable>();
}

public Clase() {
	super();
	// TODO Auto-generated constructor stub
}


public ArrayList<Variable> getAtributos() {
	return atributos;
}

public String getTipoOtraClase() {
	return tipoOtraClase;
}

public void setTipoOtraClase(String tipoOtraClase) {
	this.tipoOtraClase = tipoOtraClase;
}

public String getNombre() {
	return nombre;
}
public void setNombre(String nombre) {
	this.nombre = nombre;
}
public boolean isHereda() {
	return hereda;
}
public void setHereda(boolean hereda) {
	this.hereda = hereda;
}
public String getClaseHereda() {
	return claseHereda;
}
public void setClaseHereda(String claseHereda) {
	this.claseHereda = claseHereda;
}

public String getModificador() {
	return modificador;
}

public void setModificador(String modificador) {
	this.modificador = modificador;
}

public String getTipoClase() {
	return tipoClase;
}

public void setTipoClase(String tipoClase) {
	this.tipoClase = tipoClase;
}

@Override
public String toString(){
	if(isHereda()==true &&tipoOtraClase.equalsIgnoreCase("Interface"))
		return  modificador+ " " + tipoClase+ " " + nombre + " implements " +claseHereda;
	if(isHereda()==true && tipoOtraClase.equalsIgnoreCase("Clase"))
		return  modificador+ " "+ tipoClase+ " " + nombre + " extends " +claseHereda;
	return modificador+ " " + tipoClase+ " " + nombre  ;
}



}
