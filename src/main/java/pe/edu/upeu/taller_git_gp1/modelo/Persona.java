package pe.edu.upeu.taller_git_gp1.modelo;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Persona {
    private final StringProperty nombres = new SimpleStringProperty();
    private final StringProperty apellidos = new SimpleStringProperty();
    private final IntegerProperty dni = new SimpleIntegerProperty();

    public Persona() {
    }

    public Persona(String nombres, String apellidos, int dni) {
        setNombres(nombres);
        setApellidos(apellidos);
        setDni(dni);
    }

    public final int getDni() {
        return dni.get();
    }

    public final void setDni(int value) {
        dni.set(value);
    }

    public final IntegerProperty dniProperty() {
        return dni;
    }


    public final String getApellidos() {
        return apellidos.get();
    }

    public final void setApellidos(String value) {
        apellidos.set(value);
    }

    public final StringProperty apellidosProperty() {
        return apellidos;
    }

    public final String getNombres() {
        return nombres.get();
    }

    public final void setNombres(String value) {

        nombres.set(value);
    }

    public final StringProperty nombresProperty() {

        return nombres;
    }
}
