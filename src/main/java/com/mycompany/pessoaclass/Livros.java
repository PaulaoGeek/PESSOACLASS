/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pessoaclass;

/**
 *
 * @author gamer
 */
public class Livros {
    String titulo;
    String autor;
    int npaginas;
    
    
        Livros(){
            this.autor = " ";
            this.titulo = " ? ";
            this.npaginas = 150;
        }
        Livros(String titulo, String autor, int npaginas){
            this.autor = autor;
            this.titulo = titulo;
            this.npaginas = npaginas;
        }
}
