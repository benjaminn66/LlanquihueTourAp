package data;

import model.ServicioTuristico;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;

public class GestorServicios {

    public ServicioTuristico[] obtenerServiciosDePrueba() {
        ServicioTuristico[] servicios = new ServicioTuristico[6];

        //  Rutas Gastronómicas
        servicios[0] = new RutaGastronomica("Sabores de Frutillar", 4, 3);
        servicios[1] = new RutaGastronomica("Circuito Asados Patagónicos", 6, 2);

        //  Paseos Lacustres
        servicios[2] = new PaseoLacustre("Navegación Todos los Santos", 3, "Catamarán");
        servicios[3] = new PaseoLacustre("Aventura en Kayak Lago Llanquihue", 2, "Kayak");

        //  Excursiones Culturales
        servicios[4] = new ExcursionCultural("Ruta Colonos Alemanes", 5, "Museo Colonial Alemán");
        servicios[5] = new ExcursionCultural("Mitos de Chiloé (Tour Corto)", 8, "Iglesia de Castro");

        return servicios;
    }
}