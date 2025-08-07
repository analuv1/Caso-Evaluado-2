/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casoevaluado2;

import javax.swing.JOptionPane;

/**
 *
 * @author Dell 7490
 */
public class CasoEvaluado2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        

        Hab h = new Hab();
        int elegir;

        do { // para repetir hatsa que el usuario desee salir
            elegir = Integer.parseInt(JOptionPane.showInputDialog("Menu de las habitaciones:" + "\n"
                    + "Opcion 1: Ver las habitaciones" + "\n"
                    + "Opcion 2: Ver todo" + "\n"
                    + "Opcion 3: modificar la habitacion " + "\n"
                    + "Opción 4: salir"));

            switch (elegir) { //switch para elegir que hacer en el menu
                case 1:
                    JOptionPane.showMessageDialog(null, h.mostrarA());
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, h.generarResumen());
                    break;
                case 3: //ingresar la columna a modificar
                    int p = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el piso del 1 al 5")) - 1;
                    int c = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el piso del 1 al 5")) - 1;

                    String est = JOptionPane.showInputDialog("Nuevo estado (Libre/Ocupada/Sucia):");
                    String tip = JOptionPane.showInputDialog("Nuevo tipo (Simple/Doble):");
                    double pre = Double.parseDouble(JOptionPane.showInputDialog("Nuevo precio:"));

                    h.Hab(p, c, est, tip, pre);
                    JOptionPane.showMessageDialog(null, "Habitación actualizada");
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Gracias por usar el sistema");
                default:
                    throw new AssertionError();
            }
        } while (elegir != 4);

    }

}
