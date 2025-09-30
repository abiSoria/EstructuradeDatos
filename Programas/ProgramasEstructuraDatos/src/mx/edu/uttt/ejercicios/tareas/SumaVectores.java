package mx.edu.uttt.ejercicios.tareas;

import javax.swing.*;

public class SumaVectores {
    private double[] vectorA;
    private double[] vectorB;
    private double[] suma;

    public SumaVectores(int n) {
        vectorA = new double[n];
        vectorB = new double[n];
        suma = new double[n];
    }

    public void llenarVectores() {
        for (int i = 0; i < vectorA.length; i++) {
            vectorA[i] = Double.parseDouble(JOptionPane.showInputDialog("Introduce el valor " + (i + 1) + " del vector A:"));
            vectorB[i] = Double.parseDouble(JOptionPane.showInputDialog("Introduce el valor " + (i + 1) + " del vector B:"));
        }
    }

    public void sumarVectores() {
        for (int i = 0; i < suma.length; i++) {
            suma[i] = vectorA[i] + vectorB[i];
        }
    }

    public String mostrarResultado() {
        StringBuilder sb = new StringBuilder("Resultado de la suma de los vectores:\n");
        for (int i = 0; i < suma.length; i++) {
            sb.append("Posición ").append(i + 1).append(": ").append(suma[i]).append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos elementos tendrán los vectores?"));
        SumaVectores sv = new SumaVectores(n);

        sv.llenarVectores();
        sv.sumarVectores();
        JOptionPane.showMessageDialog(null, sv.mostrarResultado());
    }
}
