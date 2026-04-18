package Menu;

import Conexion.Conexion;
import Login.login;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.itextpdf.text.pdf.draw.LineSeparator;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;

public class BoletaPDF {
    public static void generarBoleta(int idCliente) {
        try {
            Connection con = Conexion.conectar();
            // OBTENER DATOS DEL CLIENTE
            String sqlCliente =
                "SELECT c.nombre, c.apellido, c.dni, c.telefono, c.correo, " +
                "u.nombre AS empleado, " +
                "h.tipo, h.piso, h.numero, " +
                "r.fecha_reserva, r.fecha_ingreso, r.fecha_salida, " +
                "p.tipo AS tipo_pago, p.fecha AS fecha_pago, p.monto " +
                "FROM clientes c " +
                "JOIN usuarios u ON u.id = c.id_usuario " +
                "JOIN reservas r ON r.id_cliente = c.id " +
                "JOIN habitaciones h ON h.id = r.id_habitacion " +
                "JOIN pagos p ON p.id_reserva = r.id " +
                "WHERE c.id = ? " +
                "ORDER BY r.id DESC LIMIT 1";

            PreparedStatement ps = con.prepareStatement(sqlCliente);
            ps.setInt(1, idCliente);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(null, "No se encontraron datos del cliente");
                return;
            }

            // Calcular días y monto
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            java.util.Date ingreso = sdf.parse(rs.getString("fecha_ingreso"));
            java.util.Date salida  = sdf.parse(rs.getString("fecha_salida"));
            int dias = (int) ((salida.getTime() - ingreso.getTime()) / (1000 * 60 * 60 * 24));
            double precioPorDia = 120.00;
            double total = rs.getDouble("monto");

            SimpleDateFormat sdfMostrar = new SimpleDateFormat("dd/MM/yyyy");

            // CREAR PDF
            String ruta = "boletas/Boleta_" + rs.getString("dni") + ".pdf";
            
            Document doc = new Document(PageSize.A4, 50, 50, 50, 50);
            PdfWriter.getInstance(doc, new FileOutputStream(ruta));
            doc.open();
            // Fuentes
            Font fTitulo    = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD, BaseColor.DARK_GRAY);
            Font fSubtitulo = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD, new BaseColor(0, 102, 204));
            Font fNormal    = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.DARK_GRAY);
            Font fBold      = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.DARK_GRAY);
            Font fPeq       = new Font(Font.FontFamily.HELVETICA, 9,  Font.NORMAL, BaseColor.GRAY);
            Font fTotal     = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 102, 204));

            // ENCABEZADO
            PdfPTable header = new PdfPTable(2);
            header.setWidthPercentage(100);
            header.setWidths(new float[]{3, 2});

            // Info del hotel
            PdfPCell celdaHotel = new PdfPCell();
            celdaHotel.setBorder(Rectangle.NO_BORDER);
            celdaHotel.addElement(new Paragraph("HOTEL SISTEMA", fTitulo));
            celdaHotel.addElement(new Paragraph("RUC: 2061026687", fNormal));
            celdaHotel.addElement(new Paragraph("Teléfono: 01-234-5678", fNormal));
            celdaHotel.addElement(new Paragraph("Dirección: Av. Principal 123, Piura", fNormal));
            header.addCell(celdaHotel);

            // Número de boleta
            PdfPCell celdaBoleta = new PdfPCell();
            celdaBoleta.setBorder(Rectangle.BOX);
            celdaBoleta.setBackgroundColor(new BaseColor(240, 248, 255));
            celdaBoleta.setPadding(10);
            celdaBoleta.addElement(new Paragraph("BOLETA DE VENTA", fSubtitulo));
            celdaBoleta.addElement(new Paragraph("N°: B001-" + String.format("%04d", idCliente), fNormal));
            celdaBoleta.addElement(new Paragraph("Fecha: " + sdfMostrar.format(new java.util.Date()), fNormal));
            celdaBoleta.addElement(new Paragraph("Atendido por: " + rs.getString("empleado"), fNormal));
            header.addCell(celdaBoleta);

            doc.add(header);
            doc.add(Chunk.NEWLINE);

            // DATOS DEL CLIENTE
            Paragraph tituloCliente = new Paragraph("Datos del cliente:", fSubtitulo);
            tituloCliente.setSpacingAfter(5);
            doc.add(tituloCliente);

            PdfPTable tablaCliente = new PdfPTable(4);
            tablaCliente.setWidthPercentage(100);

            // Encabezados
            for (String col : new String[]{"DNI:", "Nombre:", "Teléfono:", "Correo:"}) {
                PdfPCell c = new PdfPCell(new Phrase(col, fSubtitulo));
                c.setBorder(Rectangle.NO_BORDER);
                tablaCliente.addCell(c);
            }
            // Valores
            for (String val : new String[]{
                rs.getString("dni"),
                rs.getString("nombre") + " " + rs.getString("apellido"),
                rs.getString("telefono"),
                rs.getString("correo")
            }) {
                PdfPCell c = new PdfPCell(new Phrase(val, fNormal));
                c.setBorder(Rectangle.NO_BORDER);
                tablaCliente.addCell(c);
            }
            doc.add(tablaCliente);
            doc.add(Chunk.NEWLINE);

            // TABLA DE RESERVA
            Paragraph tituloReserva = new Paragraph("Detalle de la reserva:", fSubtitulo);
            tituloReserva.setSpacingAfter(5);
            doc.add(tituloReserva);

            PdfPTable tablaDetalle = new PdfPTable(5);
            tablaDetalle.setWidthPercentage(100);
            tablaDetalle.setWidths(new float[]{1, 2, 2, 2, 2});

            // Encabezados tabla
            BaseColor azul = new BaseColor(0, 102, 204);
            for (String col : new String[]{"Días", "Habitación", "Tipo", "F. Ingreso", "F. Salida"}) {
                PdfPCell c = new PdfPCell(new Phrase(col, 
                    new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE)));
                c.setBackgroundColor(azul);
                c.setPadding(6);
                c.setHorizontalAlignment(Element.ALIGN_CENTER);
                tablaDetalle.addCell(c);
            }

            // Fila de datos
            BaseColor grisClaro = new BaseColor(240, 248, 255);
            for (String val : new String[]{
                String.valueOf(dias),
                "N° " + rs.getInt("numero"),
                rs.getString("tipo"),
                sdfMostrar.format(ingreso),
                sdfMostrar.format(salida)
            }) {
                PdfPCell c = new PdfPCell(new Phrase(val, fNormal));
                c.setBackgroundColor(grisClaro);
                c.setPadding(6);
                c.setHorizontalAlignment(Element.ALIGN_CENTER);
                tablaDetalle.addCell(c);
            }
            doc.add(tablaDetalle);
            doc.add(Chunk.NEWLINE);

            // TABLA DE PAGO
            Paragraph tituloPago = new Paragraph("Detalle del pago:", fSubtitulo);
            tituloPago.setSpacingAfter(5);
            doc.add(tituloPago);

            PdfPTable tablaPago = new PdfPTable(3);
            tablaPago.setWidthPercentage(100);

            for (String col : new String[]{"Tipo de pago", "Fecha de pago", "Precio por día"}) {
                PdfPCell c = new PdfPCell(new Phrase(col, 
                    new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE)));
                c.setBackgroundColor(azul);
                c.setPadding(6);
                c.setHorizontalAlignment(Element.ALIGN_CENTER);
                tablaPago.addCell(c);
            }

            for (String val : new String[]{
                rs.getString("tipo_pago").toUpperCase(),
                sdfMostrar.format(sdf.parse(rs.getString("fecha_pago"))),
                "S/. " + String.format("%.2f", precioPorDia)
            }) {
                PdfPCell c = new PdfPCell(new Phrase(val, fNormal));
                c.setBackgroundColor(grisClaro);
                c.setPadding(6);
                c.setHorizontalAlignment(Element.ALIGN_CENTER);
                tablaPago.addCell(c);
            }
            doc.add(tablaPago);
            doc.add(Chunk.NEWLINE);

            // TOTAL
            PdfPTable tablaTotal = new PdfPTable(1);
            tablaTotal.setWidthPercentage(40);
            tablaTotal.setHorizontalAlignment(Element.ALIGN_RIGHT);
            PdfPCell celdaTotal = new PdfPCell(
                new Phrase("TOTAL A PAGAR:   S/. " + String.format("%.2f", total), fTotal));
            celdaTotal.setBorder(Rectangle.BOX);
            celdaTotal.setBackgroundColor(new BaseColor(230, 243, 255));
            celdaTotal.setPadding(10);
            celdaTotal.setHorizontalAlignment(Element.ALIGN_RIGHT);
            tablaTotal.addCell(celdaTotal);
            doc.add(tablaTotal);

            doc.add(Chunk.NEWLINE);
            doc.add(Chunk.NEWLINE);

            // PIE DE PÁGINA
            LineSeparator linea = new LineSeparator();
            linea.setLineColor(BaseColor.LIGHT_GRAY);
            doc.add(new Chunk(linea));
            doc.add(Chunk.NEWLINE);

            Paragraph firma = new Paragraph("Cancelación y firma", fPeq);
            firma.setAlignment(Element.ALIGN_CENTER);
            doc.add(firma);

            doc.add(Chunk.NEWLINE);
            doc.add(Chunk.NEWLINE);

            Paragraph gracias = new Paragraph("¡Gracias por su preferencia!", 
                new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 102, 204)));
            gracias.setAlignment(Element.ALIGN_CENTER);
            doc.add(gracias);

            doc.close();
            con.close();

            // ABRIR EN NAVEGADOR
            File archivo = new File(ruta);
            Desktop.getDesktop().open(archivo);
            JOptionPane.showMessageDialog(null, "Boleta generada correctamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al generar boleta: " + e.getMessage());
        }
    }
}
