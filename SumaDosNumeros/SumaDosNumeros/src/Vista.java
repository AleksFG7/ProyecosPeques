import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Vista extends JFrame{
   public Vista (){
       setTitle("Mi primera app omg");//Titulo de la app
       setSize(400,300);//Tamaño de la app en pixeles
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//Cuando se cierra se deja de ejecutar

       //Se crea un panel
       JPanel panel = new JPanel();
       add(panel);
       //Se crea un flowLayout
       FlowLayout flowLayout = new FlowLayout();
       panel.setLayout(flowLayout);

       //Se crean dos cajas de texto
       JTextField cajaTexto1 = new JTextField(5);
       panel.add(cajaTexto1);
       JTextField cajaTexto2 = new JTextField(5);
       panel.add(cajaTexto2);

       //Se crea un boton
      JButton boton = new JButton("suma");
      panel.add(boton);

      //Se crea un label
       JLabel labelResultado = new JLabel("Resultado");
       panel.add(labelResultado);

      //Escuchar al boton
       boton.addActionListener(new ActionListener() {

           @Override
           public void actionPerformed(ActionEvent e) {
               try {
                   int num1 = Integer.parseInt(cajaTexto1.getText());
                   int num2 = Integer.parseInt(cajaTexto2.getText());
                   Suma suma = new Suma(num1,num2);
                   var resultado = suma.sumar();
                   labelResultado.setText("Resultado: " + resultado);

               }catch(Exception ex) {
                   JOptionPane.showMessageDialog(panel,"Son numeros no letras mmguebo");
               }


           }
       });



   }
}
