/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package planta_de_procesamiento;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author pc
 */
public class JugadorTest {
    
    public JugadorTest() {
    }

   
    @Test
    public void testGetnombre() {
        Jugador instance = new Jugador("Santiago",17,3,new byte[]{1,2,3}, new byte[]{4,5,6});
        String expResult = "Santiago";
        String result = instance.getnombre();
        assertEquals(expResult, result);
        
    }

    

    @Test
    public void testGetnumcamisa() {
        Jugador instance = new Jugador("Santiago",17,3,new byte[]{1,2,3}, new byte[]{4,5,6});
        int expResult = 17;
        int result = instance.getnumcamisa();
        assertEquals(expResult, result);
       
    }

    @Test
    public void testGetrol_y_traductor() {
        Jugador instance = new Jugador("Santiago",17,3,new byte[]{1,2,3}, new byte[]{4,5,6});
        instance.traductor(3);
        String expResult = "atacante punta";
        String result = instance.getrol();
        assertEquals(expResult, result);
        
    }

    @Test
    public void testGettabla_t() {
        Jugador instance = new Jugador("Santiago",17,3,new byte[]{1,2,3}, new byte[]{4,5,6});
        byte[] expResult = {1,2,3};
        byte[] result = instance.gettabla_t();
        assertArrayEquals(expResult, result);
        
    }

    @Test
    public void testGettabla_f() {
        
        Jugador instance = new Jugador("Santiago",17,3,new byte[]{1,2,3}, new byte[]{4,5,6});
        byte[] expResult = {4,5,6};
        byte[] result = instance.gettabla_f();
        assertArrayEquals(expResult, result);
        
    }

    
    
}
