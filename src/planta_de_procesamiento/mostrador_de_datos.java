/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package planta_de_procesamiento;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.*;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.SpiderWebPlot;
import org.jfree.data.category.DefaultCategoryDataset;
/**
 *
 * @author p
 */
    public class mostrador_de_datos implements Runnable{
    
    
    
    protected JFreeChart graficabarras;
    protected String prueba;
    public double dato1;
    public double dato2;
    public double dato3;
    public double dato4;
    protected double dato5;
    protected double dato6;
    protected double dato7;
    protected double dato8;
    
    protected int op;
    //fisico
    public void setdatostabla( String prueba,double dato1, double dato2, double dato3, double dato4,double dato5,double dato6, int op){
        this.dato1=dato1;
        this.dato2=dato2;
        this.dato3=dato3;
        this.dato4=dato4;
        this.dato5=dato5;
        this.dato6=dato6;
        this.prueba=prueba;
        this.op=op;
        
    }
    //tecnico libero
    public void setdatos2(String prueba,double dato1, double dato2, int op){
        this.dato1=dato1;
        this.dato2=dato2;
        this.prueba=prueba;
        this.op=op;
    }
    //tecnico armador
    public void setdatos3(String prueba, double dato1, double dato2, double dato3, double dato4, int op){
        this.prueba=prueba;
        this.dato1=dato1;
        this.dato2=dato2;
        this.dato3=dato3;
        this.dato4=dato4;
       
     
        this.op=op;
    }
    //tecnico atacante
    public void setdatos4(String prueba, double dato1, double dato2, double dato3, double dato4,double dato5, int op){
        this.prueba=prueba;
        this.dato1=dato1;
        this.dato2=dato2;
        this.dato3=dato3;
        this.dato4=dato4;
        this.dato5=dato5;
        this.op=op;
    }
    @Override
    public void run(){
        if (op==1){
            generagraficaV();
        }if (op==2){
            generargraficaH();
        }
        if(op==3){
            generargraficaS();
        }
        if (op==4){
            generargraficaS2();
        }
    }
    
    //desempeño fisico
    public void generagraficaV(){
        DefaultCategoryDataset datos= new DefaultCategoryDataset();
        datos.setValue(dato1, prueba, "fuerza brazo");
        datos.setValue(dato2,prueba,"velocidad");
        datos.setValue(dato3, prueba, "fuerza pierna");
        datos.setValue(dato4,prueba,"alcance vertical");
        datos.setValue(dato5,prueba,"altura");
        datos.setValue(dato6, prueba, "peso");
        graficabarras= ChartFactory.createBarChart(prueba, "pruebas", "desempeño en la prueba", datos, PlotOrientation.VERTICAL, true, true, false);
        
    }
    //desempeño tecnico libero
    public void generargraficaH(){
        DefaultCategoryDataset datos= new DefaultCategoryDataset();
        datos.addValue(dato1, prueba, "defensas "+dato1+"%");
        datos.addValue(dato2,prueba,"recepciones "+dato2+"%");
         
        graficabarras= ChartFactory.createBarChart(prueba,"pruebas tecnicas: libero","desempeño",datos,PlotOrientation.HORIZONTAL,true,true,false);
        
    //desempeño tecnico armador    
    }
    public void generargraficaS(){
        DefaultCategoryDataset datos= new DefaultCategoryDataset();
        datos.setValue(dato1, prueba, "armadas "+dato1+"%");
        datos.setValue(dato2,prueba,"defensas "+dato2+"%");
        datos.setValue(dato3, prueba, "bloqueos "+dato3+"%");
        datos.setValue(dato4,prueba,"saques "+dato4+"%");
        SpiderWebPlot radial= new SpiderWebPlot(datos);
        radial.setMaxValue(100);
        radial.setStartAngle(54);
        graficabarras= new JFreeChart(prueba,radial);
        
    }
    //desempeño tecnico atacante
    public void generargraficaS2(){
        DefaultCategoryDataset datos= new DefaultCategoryDataset();
        datos.setValue(dato1, prueba, "remates "+dato1+"%");
        datos.setValue(dato2,prueba,"defensas "+dato2+"%");
        datos.setValue(dato3, prueba, "bloqueos "+dato3+"%");
        datos.setValue(dato4,prueba,"saques "+dato4+"%" );
        datos.setValue(dato5,prueba,"recepciones "+dato5+"%" );
        SpiderWebPlot radial= new SpiderWebPlot(datos);
        radial.setMaxValue(100);
        radial.setStartAngle(54);
        graficabarras= new JFreeChart(prueba,radial);
        
    }
        
    public JFreeChart gettabla(){
        return graficabarras;
    }
    
}
    
   
