/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

import java.awt.Button;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JTextField;

/**
 *
 * @author Nacho Diaz
 */
public class Calculadora extends JFrame {
    public JTextField pantalla;
    public Button numero1;
    private Button numero2;
    private Button numero3;
    private Button numero4;
    private Button numero5;
    private Button numero6;
    private Button numero7;
    private Button numero8;
    private Button numero9;
    private Button numero0;
    private Button igual;
    private Button suma;
    private Button resta;
    private Button division;
    private Button multiplicacion;
    private Button limpiar;
    private double num1;
    private double num2;
    private double resultado;
    private String oper;
            
    public Calculadora (){
        setTitle("Calculadora");
        setSize(450,570);
        setLayout(null);
        setLocationRelativeTo(null);
        
        pantalla = new JTextField();
        pantalla.setBounds(25, 40, 380, 50);
        numero1 = new Button("1");
            numero1.setBounds(25, 125, 80, 80);
                    numero1.addActionListener(new ListenButton());

        numero2 = new Button("2");
          numero2.setBounds(125, 125, 80, 80);
                  numero2.addActionListener(new ListenButton());

        numero3 = new Button("3");
          numero3.setBounds(225, 125, 80, 80);
                  numero3.addActionListener(new ListenButton());

        numero4 = new Button("4");
          numero4.setBounds(25, 225, 80, 80);
                  numero4.addActionListener(new ListenButton());

        numero5 = new Button("5");
          numero5.setBounds(125, 225, 80, 80);
                  numero5.addActionListener(new ListenButton());

        numero6 = new Button("6");
          numero6.setBounds(225, 225, 80, 80);
                  numero6.addActionListener(new ListenButton());

        numero7 = new Button("7");
          numero7.setBounds(25, 325, 80, 80);
                  numero7.addActionListener(new ListenButton());

        numero8 = new Button("8");
          numero8.setBounds(125, 325, 80, 80);
                  numero8.addActionListener(new ListenButton());

        numero9 = new Button("9");
          numero9.setBounds(225, 325, 80, 80);
                  numero9.addActionListener(new ListenButton());

        numero0 = new Button("0");
          numero0.setBounds(125, 425, 80, 80);
                  numero0.addActionListener(new ListenButton());

        igual = new Button("=");
          igual.setBounds(225, 425, 80, 80);
                  igual.addActionListener(new ListenButton());

        suma = new Button("+");
          suma.setBounds(325, 125, 80, 80);
                  suma.addActionListener(new ListenButton());

        resta = new Button("-");
          resta.setBounds(325, 225, 80, 80);
                  resta.addActionListener(new ListenButton());

          multiplicacion = new Button("*");
          multiplicacion.setBounds(325, 325, 80, 80);
                  multiplicacion.addActionListener(new ListenButton());

        division = new Button("/");
          division.setBounds(325, 425, 80, 80);
                  division.addActionListener(new ListenButton());

        limpiar = new Button("C");
          limpiar.setBounds(25, 425, 80, 80);
                  limpiar.addActionListener(new ListenButton());

        
        getContentPane().add(pantalla);
        getContentPane().add(numero1);
        getContentPane().add(numero2);
        getContentPane().add(numero3);
        getContentPane().add(numero4);
        getContentPane().add(numero5);
        getContentPane().add(numero6);
        getContentPane().add(numero7);
        getContentPane().add(numero8);
        getContentPane().add(numero9);
        getContentPane().add(numero0);
        getContentPane().add(igual);
        getContentPane().add(suma);
        getContentPane().add(resta);
        getContentPane().add(multiplicacion);
        getContentPane().add(division);
        getContentPane().add(limpiar);
        
        
      
        
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
    public class ListenButton implements ActionListener{
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == numero1){
            pantalla.setText(pantalla.getText()+"1");           
        } if (e.getSource() == numero2){
            pantalla.setText(pantalla.getText()+"2");
        } if (e.getSource() == numero3){
            pantalla.setText(pantalla.getText()+"3");
        } if (e.getSource() == numero4){
            pantalla.setText(pantalla.getText()+"4");
        } if (e.getSource() == numero5){
            pantalla.setText(pantalla.getText()+"5");
        } if (e.getSource() == numero6){
            pantalla.setText(pantalla.getText()+"6");
        } if (e.getSource() == numero7){
            pantalla.setText(pantalla.getText()+"7"); 
        } if (e.getSource() == numero8){
            pantalla.setText(pantalla.getText()+"8"); 
        } if (e.getSource() == numero9){
            pantalla.setText(pantalla.getText()+"9");
        } if (e.getSource() == numero0){
            pantalla.setText(pantalla.getText()+"0");
        }
         if (e.getSource() == suma){   
              primerNum();
              oper="+";          
          pantalla.setText("");
        } if (e.getSource() == resta){
             primerNum();
             oper="-";
            pantalla.setText("");
        } if (e.getSource() == multiplicacion){
             primerNum();
             oper="*";
            pantalla.setText("");
        } if (e.getSource() == division){
             primerNum();
             oper="/";
            pantalla.setText("");
        } 
        if (e.getSource() == igual){
           segundoNum();
           switch (oper) {
                    case "+":
                        resultado = num1 + num2;
                        break;
                    case "-":
                        resultado = num1 - num2;
                        break;
                    case "*":
                        resultado = num1 * num2;
                        break;
                    case "/":
                        resultado = num1 / num2;
                        break;}
           
                    pantalla.setText(String.valueOf(resultado));
           
        }
        if (e.getSource() == limpiar){
            pantalla.setText("");
    }
    }   
        
        public double primerNum(){
            num1=Double.parseDouble(pantalla.getText());
            return num1;
        }
        public double segundoNum(){
            num2=Double.parseDouble(pantalla.getText());
            return num2;
        }
    }
}

    

    
