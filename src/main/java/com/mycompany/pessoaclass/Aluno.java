/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pessoaclass;

/**
 *
 * @author gamer
 */
public class Aluno {
    private String nome;
    private double nota; 
    
    double getnota(){
        return this.nota;
    }
        void setnota(double nota){
            if(nota > 0 && nota <= 10){
                this.nota = nota;
            }else{
                System.out.println("Nota Invalida! ");
            }  
        }
}
