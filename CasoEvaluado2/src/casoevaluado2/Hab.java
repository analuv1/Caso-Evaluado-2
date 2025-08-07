/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casoevaluado2;

/**
 *
 * @author Dell 7490
 */
public class Hab {

    Cuartos[][] cuarto;

    public Hab() {
        cuarto = new Cuartos[3][3]; //matriz de 3 por 3
        this.Datos();
    }

    public void Datos() { //información precargada 
        cuarto[0][0] = new Cuartos(500, 50000, "simple", "limpio");
        cuarto[0][1] = new Cuartos(200, 50000, "simple", "sucio");
        cuarto[0][2] = new Cuartos(300, 50000, "simple", "ocupado");

        cuarto[1][0] = new Cuartos(100, 65000, "matrimonial", "limpio");
        cuarto[1][1] = new Cuartos(106, 65000, "matrimonial", "sucio");
        cuarto[1][2] = new Cuartos(100, 65000, "matrimonial", "ocupado");

        cuarto[2][0] = new Cuartos(100, 80000, "suite", "sucio");
        cuarto[2][1] = new Cuartos(100, 80000, "suite", "limpio");
        cuarto[2][2] = new Cuartos(100, 80000, "suite", "limpio");
    }

    public String mostrarA() { //sirve para mostrar la información
        String op = "";
        for (int i = 0; i < 3; i++) {
            op += "Piso" + (i + 1);
            for (int j = 0; j < 3; j++) {
                op += cuarto[i][j].toString();

            }
            op += "\n";

        }
        return op;
    }

    public void Hab(int p, int c, String e, String tipo, double precio) { 

        Cuartos m = cuarto[p][c];
        m.setTipo(tipo);
        m.setPrecio(precio);
        m.setEstado(tipo);

    }

    public String generarResumen() { //método para generar un resumen
        int libres = 0, ocupadas = 0, sucias = 0;
        double ganancia = 0;
        int total = 3 * cuarto.length;

        for (int i = 0; i < 3; i++) { //for para mostrar los que están libres y ocupados
            for (int j = 0; j < 3; j++) {
                String estado = cuarto[i][j].getEstado();
                if (estado.equals("Libre")) {
                    libres++;
                } else if (estado.equals("Ocupada")) {
                    ocupadas++;
                    ganancia += cuarto[i][j].getPrecio();
                } else if (estado.equals("Sucia")) {
                    sucias++;
                }
            }

        }
        int porcLibres = (int) ((libres * 100.0) / total); //calculos
        int porcOcupadas = (int) ((ocupadas * 100.0) / total);
        int porcSucias = (int) ((sucias * 100.0) / total);

        //Umostrar resultado final
        return "Resumen del Hotel:\n"
                + "Libres: " + libres + " (" + porcLibres + "%)\n"
                + "Ocupadas: " + ocupadas + " (" + porcOcupadas + "%)\n"
                + "Sucias: " + sucias + " (" + porcSucias + "%)\n"
                + "Ganancia actual: " + ganancia;

    }
}
