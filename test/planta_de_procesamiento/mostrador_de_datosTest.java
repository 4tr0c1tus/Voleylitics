/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package planta_de_procesamiento;

import org.jfree.chart.JFreeChart;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author pc
 */
public class mostrador_de_datosTest {
    
    public mostrador_de_datosTest() {
    }

    @Test
    public void testSetdatostabla() {
        
        String prueba = "prueba fisica";
        double dato1 = 1.0;
        double dato2 = 2.0;
        double dato3 = 3.0;
        double dato4 = 4.0;
        double dato5 = 5.0;
        double dato6 = 6.0;
        int op = 1;
        mostrador_de_datos instance = new mostrador_de_datos();
        try{
            instance.setdatostabla(prueba, dato1, dato2, dato3, dato4, dato5, dato6, op);
        }catch(Exception e){
            fail("error inesperado a la hora de ingresar datos al constructor");
        }
        instance.setdatostabla(prueba, dato1, dato2, dato3, dato4, dato5, dato6, op);
        
    }

    @Test
    public void testSetdatos2() {
        
        String prueba = "prueba liberos";
        double dato1 = 2.0;
        double dato2 = 3.0;
        int op = 2;
        mostrador_de_datos instance = new mostrador_de_datos();
        try{
        instance.setdatos2(prueba, dato1, dato2, op);
        }catch(Exception e){
            fail("error inesperado a la hora de ingresar datos");
        }
    }

    @Test
    public void testSetdatos3() {
        
        String prueba = "prueba armadores";
        double dato1 = 1.0;
        double dato2 = 2.0;
        double dato3 = 3.0;
        double dato4 = 4.0;
        int op = 3;
        mostrador_de_datos instance = new mostrador_de_datos();
        try{
        instance.setdatos3(prueba, dato1, dato2, dato3, dato4, op);
        }catch(Exception e){
        fail("error inesperado a la hora de ingresar datos ");
        }
    }

    @Test
    public void testSetdatos4() {
        
        String prueba = "prueba atacantes";
        double dato1 = 1.0;
        double dato2 = 2.0;
        double dato3 = 3.0;
        double dato4 = 4.0;
        double dato5 = 5.0;
        int op = 4;
        mostrador_de_datos instance = new mostrador_de_datos();
        try{
        instance.setdatos4(prueba, dato1, dato2, dato3, dato4, dato5, op);
        }catch (Exception e){
        fail("error inesperado a la hora de ingresar datos ");
        }
    }

    @Test
    public void testRun_y_generaciondegraficas() {
        
        mostrador_de_datos instance = new mostrador_de_datos();
        try{
        for(int i=1;i<=4;i++){
        instance.setdatos4("grafica prueba",1,1,1,1,1,i);
        instance.run();
        }
        }catch(Exception e){
            fail("no se generaron las graficas correctamente");
        }
        
    }

    
    
}
