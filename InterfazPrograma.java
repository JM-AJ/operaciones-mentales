import javax.swing.*; 
import javax.swing.JFrame; 
import javax.swing.JFrame.*; 
import java.awt.*; 
import java.awt.event.*; 
import java.awt.Color;

public class InterfazPrograma extends JFrame implements ActionListener{
  Program program; 
  public Color azul, rojo, gris, grisOscuro; 
  public JFrame interfaz; 
  public JPanel informacion, acciones;
  public JLabel titulo, descripcionProblema, texto1, texto2, texto3, aviso; 
  public JButton resultado; 
  public JTextField entrada1; 
  public JComboBox<String> dificultad; 
  
  public InterfazPrograma(){
    crearComponentes();
  }
  
  public void crearComponentes(){
    setLayout(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    
    	setSize(800, 500);
    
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
	  add(resultado); 

	  informacion.add(titulo);
	  informacion.add(descripcionProblema);
	  informacion.add(entrada1);
	  informacion.add(resultado);
	  informacion.add(aviso);
	  informacion.add(dificultad);
	  
	  setVisible(true);
	  setResizable(false);
	  setLocationRelativeTo(null);
  }
  
  @Override 
  public void actionPerformed(ActionEvent e){
    program = new Program();
  
	  if(e.getSource() == resultado){
	    String miDificultad = String.valueOf(dificultad.getSelectedItem());	  
      String seleccionado = miDificultad;
	    program.comprobarRespuesta();
	    System.out.println("el sistema esta leyendo el evento");
    }
  }
}
