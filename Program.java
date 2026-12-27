import javax.swing.*; 
import javax.swing.JFrame; 
import javax.swing.JFrame.*; 
import java.awt.*; 
import java.awt.event.*; 
import java.awt.Color;

public class Program extends JFrame{ 
  String respuesta; 
  InterfazPrograma ip = new InterfazPrograma();
  int nivel; 

//metodo constructor del programa
	public Program(){    
    ip.crearComponentes();
	  cargarPantalla();
	}
	
	public void cargarPantalla(){
	  CalculosAleatorios ca = new CalculosAleatorios(ip);
	  
    respuesta = Integer.toString(ca.operacion());
    String text = ca.texto; 
	  ip.descripcionProblema.setText(text);
	}
	
	//logica para comprobar si la respuesta es correcta
	public boolean comprobarRespuesta(){
	  CalculosAleatorios ca = new CalculosAleatorios(ip);
	  
	  String entradaTexto = ip.entrada1.getText();
	  
	  System.out.println();
	  int entrada = Integer.parseInt(entradaTexto); 
	  int respuestaCorrecta = ca.operacion();
	  
	  try{
    	  if(entrada == Integer.parseInt(respuesta)){    
    	    ip.aviso.setText("Correcto");
    	    ip.aviso.setForeground(new Color(0, 200, 0));
    	    ip.entrada1.setText("");
    	    return true;
    	  }	  
	  }catch (Exception e)
	  {
	    System.out.println(e.getMessage());
	  }
    ip.aviso.setText("Incorrecto, la respuesta es: " + respuesta);
    ip.aviso.setForeground(new Color(200, 0, 0));
    ip.entrada1.setText("");
    
  	  return false;
	}
	
	/*@Override
	public void actionPerformed(ActionEvent e){
    	ip.resultado.addActionListener(this);
      if("Nivel 1".equals(seleccionado)){
        nivel = 1; 
      }else if("Nivel 2".equals(seleccionado)){
        nivel = 2; 
      }else{
        nivel = 3; 
      }
	
	  if(e.getSource() == ip.resultado){
	    String miDificultad = String.valueOf(ip.dificultad.getSelectedItem());	  
      String seleccionado = miDificultad;
	    comprobarRespuesta();
	    System.out.println("el sistema esta leyendo el evento");
	    cargarPantalla();
	  }
	}
	*/
	public static void main(String args[]){	
	  Program a = new Program(); 	
	}
}
