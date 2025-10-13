/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package planta_de_procesamiento;

import java.sql.Connection;
import java.sql.SQLException;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author pc
 */
public class almacenar_graficasTest {
    
    public almacenar_graficasTest() {
    }

    @Test
    public void testGetInstance() {
        
        
        almacenar_graficas result = almacenar_graficas.getInstance();
        assertNotNull("la instancia no deberia sr nula",result);
        
    }

    @Test
    public void testAgregar_grafica_y_getgrafica() {
        
        byte[] grafica = {10,20,30,40,50,60};
        almacenar_graficas instance = almacenar_graficas.getInstance();
        instance.agregar_grafica(grafica);
        byte[] result=instance.getgrafica(0);
        assertArrayEquals("la grafica no coincide",grafica, result);
    }

    @Test
    public void testGetgraficas() {
        
        
        almacenar_graficas instance = almacenar_graficas.getInstance();
        List<byte[]> graficas = instance.getgraficas();
        byte[] result = instance.getgrafica(0);
        assertNotNull("la lista de graficas no deberia ser nula ",graficas);
        assertTrue("debe contener minimo una grafica ", graficas.size()>0);
        
    }

    


    @Test
    public void testConstructor() {
        
        String nombre = "Santiago ";
        String rol = "armador";
        int edad = 20;
        int numero = 17;
        almacenar_graficas instance = new almacenar_graficas();
        instance.constructor(nombre, rol, edad, numero);
       
    }

    @Test
    public void testConectar() {
        
    
        Connection result = almacenar_graficas.conectar();
        try {
            assertFalse("La conexion debe estar abierta ", result.isClosed());
            assertNotNull("la conexion no debe ser nula", result);
        } catch (SQLException ex) {
            Logger.getLogger(almacenar_graficasTest.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
}
