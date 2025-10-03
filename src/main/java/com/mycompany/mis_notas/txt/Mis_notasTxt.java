/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mis_notas.txt;

/**
 *
 * @author Luis Caicedo
 */
import java.io.*;

public class Mis_notasTxt {

    public static void main(String[] args) {
        
        String nombreArchivo = "mis_notas.txt";

        
        System.out.println("Escribiendo en el archivo...");
        try (FileWriter fileWriter = new FileWriter(nombreArchivo);
             PrintWriter printWriter = new PrintWriter(fileWriter)) {

            
            printWriter.println("Hoy aprendi como manejar archivos de texto en Java.");
            printWriter.println("Es importante cerrar los recursos para evitar fugas de memoria.");
            printWriter.println("La programacion me permite resolver problemas de forma logica y creativa.");

            

        } catch (IOException e) {
            
            System.err.println("Error al escribir en el archivo: " + e.getMessage());
        }

        
        System.out.println("\nLeyendo el archivo:");
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(nombreArchivo))) {

            String linea;
            
            while ((linea = bufferedReader.readLine()) != null) {
                
                System.out.println("Nota: " + linea);
            }

            

        } catch (IOException e) {
            
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}