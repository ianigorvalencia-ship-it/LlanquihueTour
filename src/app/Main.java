package app;

import model.Direccion;
import model.Persona;
import model.GuiaTuristico;

public class Main {

    public static void main(String[] args) {

        Direccion direccion1 =
                new Direccion("Los Alerces 123", "Llanquihue");

        Direccion direccion2 =
                new Direccion("San Martin 450", "Puerto Varas");

        Persona cliente =
                new Persona(
                        "Juan Perez",
                        "12.345.678-9",
                        direccion1);

        GuiaTuristico guia =
                new GuiaTuristico(
                        "Maria Soto",
                        "11.111.111-1",
                        direccion2,
                        "Tours culturales");

        Persona proveedor =
                new Persona(
                        "Pedro Rojas",
                        "22.222.222-2",
                        direccion1);

        System.out.println(cliente);
        System.out.println();

        System.out.println(guia);
        System.out.println();

        System.out.println(proveedor);
    }
}