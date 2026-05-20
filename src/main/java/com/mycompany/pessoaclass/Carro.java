/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pessoaclass;

/**
 *
 * @author gamer
 */
public class Carro {
   String Marca;
   String Modelo;
   int ano;
   
        Carro(String Marca,String Modelo, int ano){
           this.Marca = Marca;
           this.Modelo = Modelo;
           this.ano = ano;
        }
        Carro(String Marca,String Modelo){
            this.Marca = Marca;
           this.Modelo = Modelo;
           this.ano = 2020;
        }
}
