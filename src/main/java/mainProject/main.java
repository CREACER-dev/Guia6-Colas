package mainProject;

import javax.swing.JOptionPane;
import colas.*;

public class main {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Ingrese información");
        Cola<Integer> colaPrueba = new Cola<>();
        System.out.println(colaPrueba.isEmpty());
        colaPrueba.push(123);
        colaPrueba.push(345);
        System.out.println(colaPrueba.length());
        System.out.println(colaPrueba.peek().getDato());
        System.out.println(colaPrueba.pop().getDato());
        System.out.println(colaPrueba.length());
        System.out.println(colaPrueba.peek().getDato());
    }
}
