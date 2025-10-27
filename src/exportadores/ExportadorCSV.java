package exportadores;

import modelo.Estudiante;
import java.io.*;
import java.util.ArrayList;

public class ExportadorCSV {
    public static boolean exportar(ArrayList<Estudiante> lista, String archivo) {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(archivo));
            writer.write("ID;Nombre;Apellidos;Edad;Nota");
            writer.newLine();

            double sumaNotas = 0;
            for (Estudiante e : lista) {
                writer.write(e.getId() + ";" + e.getNombre() + ";" + e.getApellidos() + ";" +
                        e.getEdad() + ";" + e.getNota());
                writer.newLine();
                sumaNotas += e.getNota();
            }

            double media = sumaNotas / lista.size();
            writer.write("# Nota media;" + String.format("%.2f", media));

            System.out.println("✅ Archivo CSV exportado correctamente: " + archivo);
            return true;

        } catch (IOException e) {
            System.err.println("❌ Error al escribir CSV: " + e.getMessage());
            return false;

        } finally {
            if (writer != null) {
                try { writer.close(); } catch (IOException e) { /* Ignorar */ }
            }
        }
    }
}

