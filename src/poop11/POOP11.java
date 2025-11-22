/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poop11;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
/**
 *
 * @author Michel
 */
public class POOP11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    try{
        System.out.println("####### File Output Stream #######");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Escriba texto para el archivo");
        String texto = br.readLine();
        
        FileWriter fw = new FileWriter("archivo.txt");
        BufferedWriter bw = new BufferedWriter(fw);
        PrintWriter salida = new PrintWriter(bw);
        salida.println(texto);
        salida.println("Hola mundo desde el codigo");
        salida.close();
        
    }catch(IOException ex){
        System.out.println(ex.getMessage());
    }
    }
    
}
