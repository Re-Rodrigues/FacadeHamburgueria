package org.hamburgueria;

public class Main {
    public static void main(String[] args) {

        HamburgueriaFacade facade = new HamburgueriaFacade();

        String resultado = facade.fazerPedido("X-Bacon", 25.0);

        System.out.println(resultado);
    }
}