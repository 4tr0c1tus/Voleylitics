/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package planta_de_procesamiento;
import java.util.ArrayList;
import java.util.List;
import org.jfree.chart.ChartPanel;
import java.sql.*;
import org.jfree.util.*;
/**
 *
 * @author pc
 */

//almacenar remotamente 
public class almacenar_graficas {
    private static almacenar_graficas instance;
    private List <byte []> graficas;
    private String nombre_j;
    private String rol;
    private int edad,numero;
    //conexion
    private static String url= "jdbc:mysql://localhost:3306/prueba_voleylitics";
    private static String user="root";
    private static String password="Monigato42.";
    private static Connection con;
    public almacenar_graficas(){
        this.graficas= new ArrayList();
    }
    public static synchronized almacenar_graficas getInstance(){
        if (instance==null){
            instance= new almacenar_graficas();
        }
        return instance;
    }
    public void agregar_grafica(byte[] grafica){
        graficas.add(grafica);
    }
    public byte[] getgrafica(int index){
        return graficas.get(index);
    }
    public List<byte[]> getgraficas(){
        return graficas; 
    }
    public void constructor(String nombre,String rol,int edad, int numero){
        this.nombre_j=nombre;
        this.rol=rol;
        this.edad=edad;
        this.numero=numero;
    }
    // almacenar en la base de datos
    public static Connection conectar()
    {
        
     try{
        con=DriverManager.getConnection(url,user,password );
           
     }catch (SQLException E){
         E.printStackTrace();
     }
     return con;   
    }           
           
}
