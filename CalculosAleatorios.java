import java.util.Scanner; 
import java.util.Random; 

public class CalculosAleatorios{
  Random rm = new Random();
  String texto = ""; 
  int orden, nivel;
  InterfazPrograma program; 
  
  public CalculosAleatorios(InterfazPrograma program){
    this.program = program; 
  }

  //elige una operación al azar entre suma y resta
  public int operacion(){
    int a; 
    int b; 
    int resultado = 0; 
    String nivelDif = String.valueOf(program.dificultad.getSelectedItem());

    if(nivelDif.equals("Nivel 1")){
      a = rm.nextInt(9); 
      b = rm.nextInt(50); 
    }else if(nivelDif.equals("Nivel 2")){
      a = rm.nextInt(50); 
      b = rm.nextInt(50); 
    }else{
      a = rm.nextInt(100); 
      b = rm.nextInt(100); 
    }

    orden = rm.nextInt(3);
    
    if(orden == 1)
    {
      resultado = a + b; 
      texto="Cual es el resultado de la suma de " + a + " + " + b + "?";
    }else if(orden == 2)
    {
      resultado = a - b; 
      texto="Cual es el resultado de la resta de " + a + " - " + b + "?";
    }else
    {
      resultado = a * b; 
      texto="Cual es el resultado de la multiplicación de " + a + " x " + b + "?";
    }
    return resultado; 
  }
}
