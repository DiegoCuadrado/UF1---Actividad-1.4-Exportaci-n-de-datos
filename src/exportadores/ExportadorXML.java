package exportadores;

import modelo.Estudiante;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class ExportadorXML {
    public static boolean exportar(ArrayList<Estudiante> lista, String archivo) {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(archivo));
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String fecha = sdf.format(new Date());

            double suma = 0, max = Double.MIN_VALUE, min = Double.MAX_VALUE;
            for (Estudiante e : lista) {
                double n = e.getNota();
                suma += n;
                if (n > max) max = n;
                if (n < min) min = n;
            }
            double media = suma / lista.size();

            writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            writer.write("<clase>\n");
            writer.write("  <metadata>\n");
            writer.write("    <fecha>" + fecha + "</fecha>\n");
            writer.write("    <totalEstudiantes>" + lista.size() + "</totalEstudiantes>\n");
            writer.write("  </metadata>\n");
            writer.write("  <estudiantes>\n");

            for (Estudiante e : lista) {
                writer.write("    <estudiante id=\"" + e.getId() + "\">\n");
                writer.write("      <nombre>" + escaparXML(e.getNombre()) + "</nombre>\n");
                writer.write("      <apellidos>" + escaparXML(e.getApellidos()) + "</apellidos>\n");
                writer.write("      <edad>" + e.getEdad() + "</edad>\n");
                writer.write("      <nota>" + e.getNota() + "</nota>\n");
                writer.write("    </estudiante>\n");
            }

            writer.write("  </estudiantes>\n");
            writer.write("  <resumen>\n");
            writer.write("    <notaMedia>" + String.format("%.2f", media) + "</notaMedia>\n");
            writer.write("    <notaMaxima>" + max + "</notaMaxima>\n");
            writer.write("    <notaMinima>" + min + "</notaMinima>\n");
            writer.write("  </resumen>\n");
            writer.write("</clase>\n");

            System.out.println("✅ Archivo XML exportado correctamente: " + archivo);
            return true;

        } catch (IOException e) {
            System.err.println("❌ Error al escribir XML: " + e.getMessage());
            return false;
        } finally {
            if (writer != null) try { writer.close(); } catch (IOException e) { }
        }
    }

    private static String escaparXML(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}

