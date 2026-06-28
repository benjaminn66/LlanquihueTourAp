package ui;

import data.GestorServicios;
import model.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA LLANQUIHUE TOUR - SEMANA 6 ===");
        System.out.println("Cargando servicios turísticos...\n");

        GestorServicios gestor = new GestorServicios();
        ServicioTuristico[] listaServicios = gestor.obtenerServiciosDePrueba();

        // Recorremos el arreglo imprimiendo los datos automáticamente mediante toString()
        for (ServicioTuristico servicio : listaServicios) {
            System.out.println(servicio.toString());
        }
    }
}