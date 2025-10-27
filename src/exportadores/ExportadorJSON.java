package exportadores;

import modelo.Estudiante;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class ExportadorJSON {
    public static boolean exportar(ArrayList<Estudiante> lista, String archivo) {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(archivo));
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String fecha = sdf.format(new Date());

            double suma = 0, max = Double.MIN_VALUE, min = Double.MAX_VALUE;
            int aprobados = 0;
            for (Estudiante e : lista) {
                double nota = e.getNota();
                suma += nota;
                if (nota > max) max = nota;
                if (nota < min) min = nota;
                if (nota >= 5) aprobados++;
            }
            double media = suma / lista.size();

            writer.write("{\n");
            writer.write("  \"clase\": {\n");
            writer.write("    \"metadata\": {\n");
            writer.write("      \"fecha\": \"" + fecha + "\",\n");
            writer.write("      \"totalEstudiantes\": " + lista.size() + "\n");
            writer.write("    },\n");
            writer.write("    \"estudiantes\": [\n");

            for (int i = 0; i < lista.size(); i++) {
                Estudiante e = lista.get(i);
                writer.write("      {\n");
                writer.write("        \"id\": " + e.getId() + ",\n");
                writer.write("        \"nombre\": \"" + escaparJSON(e.getNombre()) + "\",\n");
                writer.write("        \"apellidos\": \"" + escaparJSON(e.getApellidos()) + "\",\n");
                writer.write("        \"edad\": " + e.getEdad() + ",\n");
                writer.write("        \"nota\": " + e.getNota() + "\n");
                writer.write("      }" + (i < lista.size() - 1 ? "," : "") + "\n");
            }

            writer.write("    ],\n");
            writer.write("    \"estadisticas\": {\n");
            writer.write("      \"notaMedia\": " + String.format("%.2f", media) + ",\n");
            writer.write("      \"notaMaxima\": " + max + ",\n");
            writer.write("      \"notaMinima\": " + min + ",\n");
            writer.write("      \"aprobados\": " + aprobados + ",\n");
            writer.write("      \"suspensos\": " + (lista.size() - aprobados) + "\n");
            writer.write("    }\n");
            writer.write("  }\n");
            writer.write("}\n");

            System.out.println("✅ Archivo JSON exportado correctamente: " + archivo);
            return true;

        } catch (IOException e) {
            System.err.println("❌ Error al escribir JSON: " + e.getMessage());
            return false;
        } finally {
            if (writer != null) try { writer.close(); } catch (IOException e) { }
        }
    }

    private static String escaparJSON(String texto) {
        return texto.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }
}
