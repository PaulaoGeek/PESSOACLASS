/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pessoaclass;

/**
 *
 * @author gamer
 */
public class PESSOACLASS {

    public static void main(String[] args) {
       Carro novoCarro = new Carro("BMW","BMW 320i", 2011);
       Carro segundoCarro = new Carro("Fiat","BMW 220i");
            System.out.println(novoCarro.Marca);
            System.out.println(novoCarro.Modelo);
            System.out.println(novoCarro.ano);
            System.out.println(segundoCarro.Marca);
            System.out.println(segundoCarro.Modelo);
            System.out.println(segundoCarro.ano);
    }
}
