package biblioteca.guia6.colas;

import colas.Cola;

public class Guia6Colas {

    private static Cola<String> colaPrueba;

    public static void main(String[] args) {

        colaPrueba = new Cola<>();
        System.out.println("La cola esta vacia:\t" + colaPrueba.isEmpty());
        System.out.println("Tamanio de la cola:\t" + colaPrueba.length());
    }
}
