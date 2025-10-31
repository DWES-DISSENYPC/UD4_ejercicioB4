package com.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Estadisticas_de_usuario {
    public static void main(String[] args) {

        int numUsuarios = 0;
        double media;
        int sumaEdades = 0;
        int edadMinima;
        int edadMaxima;
        String nombreLargo = "";
        String nombreCorto = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        int longitudMayor = 0;
        int logitudMenor = 1000;
        String linea;
        int indice;
        int edadActual;
        int mayor = 0;
        int menor = 300;
        String nombreActual;


        try (BufferedReader br = new BufferedReader(new FileReader("usuarios.txt"))){

            while ((linea = br.readLine()) != null) {

                numUsuarios++;

                indice = (linea.indexOf(",")) + 2;
                //System.out.println("iiiiiiiii" + indice);
                edadActual = Integer.parseInt(linea.substring(indice, indice+2));
                //System.out.println("eeeeeeeee" + edadActual);
                
                sumaEdades = sumaEdades + edadActual;
                //System.out.println("ssssss"+ sumaEdades);

                //System.out.println("actual   " + edadActual);
               

                if (edadActual > mayor) mayor = edadActual;
                if (edadActual < menor) menor = edadActual;
                // System.out.println("mayor    " + mayor);
               // System.out.println("menor   " + menor);



                indice = (linea.indexOf(" "));

                nombreActual = linea.substring(0, indice);
                //System.out.println(nombreActual);

                if (nombreActual.length() > longitudMayor) {
                    longitudMayor = nombreActual.length();
                    nombreLargo = nombreActual;

                }
                if (nombreActual.length() < logitudMenor) {
                    
                    logitudMenor = nombreActual.length();
                    nombreCorto = nombreActual;

                }
            }

            System.out.println("Hay " + numUsuarios + " usuarios");
            System.out.println("La edd media de todos los usuarios es " + (sumaEdades / numUsuarios));
            System.out.println("La edad maxima es de : " + mayor + " años");
            System.out.println("La edad minima es: " + menor + " años");
            System.out.println("El nombre mas largo es " + nombreLargo + " con " + longitudMayor + " leras");
            System.out.println("El nombre mas corto es " + nombreCorto + " con " + logitudMenor + " leras");



        }catch (IOException e) {

            System.out.println("Fallo al leer el archivo");
        }
        
    }
}