import javax.swing.*;
import java.awt.*;

public class Ordenacion {
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Resultados de Ordenación");
        ventana.setSize(400, 200);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(new GridLayout(3, 1, 10, 10));
        ventana.getContentPane().setBackground(Color.BLACK);

        JLabel labelSel = new JLabel("Selección: Calculando...", JLabel.CENTER);
        labelSel.setForeground(Color.WHITE);
        JLabel labelBur = new JLabel("Burbuja: Calculando...", JLabel.CENTER);
        labelBur.setForeground(Color.WHITE);

        ventana.add(new JLabel("Comparación de Métodos (50,000 elementos)", JLabel.CENTER) {{
            setForeground(Color.WHITE);
            setFont(new Font("Arial", Font.BOLD, 16));
        }});
        ventana.add(labelSel);
        ventana.add(labelBur);
        ventana.setVisible(true);

        int[] datos = new int[50000];
        for (int i = 0; i < 50000; i++) {
            datos[i] = (int) (Math.random() * 100000);
        }

        long inicioSel = System.currentTimeMillis();
        ordSeleccion(datos.clone(), 50000);
        long finSel = System.currentTimeMillis();
        labelSel.setText("Selección: " + (finSel - inicioSel) + " ms");

        long inicioBur = System.currentTimeMillis();
        ordBurbuja(datos.clone(), 50000);
        long finBur = System.currentTimeMillis();
        labelBur.setText("Burbuja: " + (finBur - inicioBur) + " ms");
    }

    public static void ordSeleccion(int[] a, int n) {
        for (int i = 0; i < n - 1; i++) {
            int indiceMenor = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[indiceMenor]) indiceMenor = j;
            }
            if (i != indiceMenor) {
                int aux = a[i];
                a[i] = a[indiceMenor];
                a[indiceMenor] = aux;
            }
        }
    }

    public static void ordBurbuja(int[] a, int n) {
        for (int pasada = 0; pasada < n - 1; pasada++) {
            for (int j = 0; j < n - pasada - 1; j++) {
                if (a[j] > a[j + 1]) {
                    int aux = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = aux;
                }
            }
        }
    }
}
