import javax.swing.*; 
import javax.swing.JFrame; 
import javax.swing.JFrame.*; 
import java.awt.*; 
import java.awt.event.*; 
import java.awt.Color;

public class Program extends JFrame implements ActionListener{ 
  String respuesta; 
  int nivel; 
  
  public Color azul, rojo, gris, grisOscuro; 
  public JFrame interfaz; 
  public JPanel informacion, acciones;
  public JLabel titulo, descripcionProblema, texto1, texto2, texto3, aviso; 
  public JButton resultado; 
  public JTextField entrada1; 
  public JComboBox<String> dificultad; 

//metodo constructor del programa
	public Program(){
	  nivel = 1; 
    setLayout(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    	setSize(600, 400);
    
    int ancho = getWidth(); 
	  int alto = getHeight(); 

//fuentes  
    Font fuenteTitulos= new Font("comic sans ms", Font.BOLD, 16);
    Font fuenteTextos= new Font("Comic Sans MS", Font.BOLD, 12);
    
//definiendo los colores
    rojo = new Color(200, 20, 20); 
    azul = new Color(20,20,200); 
    gris = new Color(190, 190, 190);
    grisOscuro = new Color(30,30,30); 
	  
//panel principal, contiene todos los elementos del programa
	  informacion = new JPanel();
	  informacion.setSize(ancho,alto);
	  informacion.setLayout(null);
	  informacion.setVisible(true);
	  informacion.setBackground(gris);
	  add(informacion);
	  
	  dificultad = new JComboBox<>();
	  dificultad.setBounds(450, 10, 100, 20);
	  dificultad.addItem("Nivel 1");
	  dificultad.addItem("Nivel 2");
	  dificultad.addItem("Nivel 3");
	  dificultad.setBackground(gris);
	  add(dificultad);
	  
	  titulo = new JLabel("Operaciones Aleatorias", SwingConstants.CENTER);
	  titulo.setBounds(0, 20, ancho, 40);
	  titulo.setForeground(rojo);
	  titulo.setFont(fuenteTitulos);
	  add(titulo);
	  
	  descripcionProblema = new JLabel("Sin texto aun", SwingConstants.CENTER);
	  descripcionProblema.setBounds(0, 80, ancho, 30);
	  descripcionProblema.setForeground(azul);
	  descripcionProblema.setFont(fuenteTitulos);
	  add(descripcionProblema);
	  
	  aviso = new JLabel("Seleccione una respuesta");
	  aviso.setBounds((ancho/2-200), 120, 400, 30);
	  aviso.setFont(new Font("times new roman", Font.BOLD,14));
	  aviso.setForeground(new Color(10, 10, 10));
	  aviso.setHorizontalAlignment(SwingConstants.CENTER);
	  add(aviso);
	  
	  entrada1 = new JTextField();
	  entrada1.setBounds((ancho/2-50), 200, 100, 40);
	  entrada1.setFont(fuenteTextos);
	  entrada1.setHorizontalAlignment(SwingConstants.CENTER);
	  entrada1.setForeground(rojo);
	  add(entrada1);
	  
	  resultado = new JButton("Resultado");
	  resultado.setBackground(azul);
	  resultado.setBounds((ancho/2-75),300, 150, 45);
	  resultado.setForeground(new Color(200, 200, 200));
	  resultado.setFont(fuenteTextos);
	  resultado.addActionListener(this);
	  add(resultado); 

	  informacion.add(titulo);
	  informacion.add(descripcionProblema);
	  informacion.add(entrada1);
	  informacion.add(resultado);
	  informacion.add(aviso);
	  informacion.add(dificultad);
	  
	  cargarPantalla();

    String seleccionado = String.valueOf(dificultad.getSelectedItem());
    if("Nivel 1".equals(seleccionado)){
      nivel = 1; 
    }else if("Nivel 2".equals(seleccionado)){
      nivel = 2; 
    }else{
      nivel = 3; 
    }

    setVisible(true);
    setResizable(false);
    setLocationRelativeTo(null);
	}
	
	public void cargarPantalla(){
	  CalculosAleatorios ca = new CalculosAleatorios(this);
	  
    respuesta = Integer.toString(ca.operacion());
    String text = ca.texto; 
	  descripcionProblema.setText(text);
	}
	
	public boolean comprobarRespuesta(){
	  CalculosAleatorios ca = new CalculosAleatorios(this);
	  
	  String entradaTexto = entrada1.getText();
	  int entrada = Integer.parseInt(entradaTexto); 
	  int respuestaCorrecta = ca.operacion();
	  
	  try{
    	  if(entrada == Integer.parseInt(respuesta)){    
    	    cargarPantalla();
    	    aviso.setText("Correcto");
    	    aviso.setForeground(new Color(0, 200, 0));
    	    entrada1.setText("");
    	    return true;
    	  }	  
	  }catch (Exception e)
	  {
	    System.out.println(e.getMessage());
	  }
    aviso.setText("Incorrecto, la respuesta es: " + respuesta);
    aviso.setForeground(new Color(200, 0, 0));
    entrada1.setText("");
    cargarPantalla();
    
  	  return false;
	}
	
	@Override
	public void actionPerformed(ActionEvent e){
	  if(e.getSource() == resultado){
	    comprobarRespuesta();
	  }
	}
	
	public static void main(String args[]){	
	  Program a = new Program(); 	
	}
}
