package com.bibliotheque.utils;

import com.bibliotheque.ItemPret;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;
import java.io.FileOutputStream;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class PdfGenerator {
    
    // Couleurs personnalisées
    private static final BaseColor PRIMARY_COLOR = new BaseColor(0, 51, 102); // Bleu foncé
    private static final BaseColor SECONDARY_COLOR = new BaseColor(102, 102, 102); // Gris
    private static final BaseColor ACCENT_COLOR = new BaseColor(0, 102, 153); // Bleu moyen
    
    public static void generatePretReceipt(String idMembre, List<ItemPret> items,
                                        Date datePret, String outputPath) throws Exception {
        
        // 1. Récupérer les infos du membre
        String[] infosMembre = getInfosMembre(idMembre);
        
        // 2. Calculer la date de retour (14 jours après)
        Date dateRetour = new Date(datePret.getTime() + (14 * 24 * 60 * 60 * 1000));
        
        // 3. Créer le document PDF
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(outputPath));
        document.open();

        // Police personnalisée pour le titre
        Font titleFont = new Font(Font.FontFamily.HELVETICA, 24, Font.BOLD, PRIMARY_COLOR);
        Font subtitleFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD, SECONDARY_COLOR);
        Font sectionFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, PRIMARY_COLOR);
        Font normalFont = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.BLACK);
        Font highlightFont = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, ACCENT_COLOR);

        // En-tête avec le nom de la bibliothèque
        Paragraph title = new Paragraph("BIBLIOTHÈQUE UNIVERSITAIRE", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(20f);
        document.add(title);

        // Sous-titre
        Paragraph subtitle = new Paragraph("Reçu de prêt", subtitleFont);
        subtitle.setAlignment(Element.ALIGN_CENTER);
        subtitle.setSpacingAfter(30f);
        document.add(subtitle);

        // Section Info Membre
        Paragraph memberSection = new Paragraph("Informations du membre", sectionFont);
        memberSection.setSpacingBefore(10f);
        memberSection.setSpacingAfter(10f);
        document.add(memberSection);

        // Ajout d'une ligne de séparation
        document.add(new Chunk(new LineSeparator(1f, 100f, PRIMARY_COLOR, Element.ALIGN_CENTER, -1)));
        document.add(Chunk.NEWLINE);

        // Tableau pour les infos du membre
        PdfPTable memberTable = new PdfPTable(2);
        memberTable.setWidthPercentage(60);
        memberTable.setHorizontalAlignment(Element.ALIGN_LEFT);
        memberTable.getDefaultCell().setBorder(Rectangle.NO_BORDER);

        memberTable.addCell(createCell("Nom :", highlightFont));
        memberTable.addCell(createCell(infosMembre[0], normalFont));
        memberTable.addCell(createCell("Âge :", highlightFont));
        memberTable.addCell(createCell(infosMembre[1] + " ans", normalFont));
        memberTable.addCell(createCell("Sexe :", highlightFont));
        memberTable.addCell(createCell(infosMembre[2], normalFont));
        memberTable.addCell(createCell("Contact :", highlightFont));
        memberTable.addCell(createCell(infosMembre[3], normalFont));

        document.add(memberTable);
        document.add(Chunk.NEWLINE);

        // Section Livres empruntés
        Paragraph booksSection = new Paragraph("Détail des livres empruntés", sectionFont);
        booksSection.setSpacingBefore(15f);
        booksSection.setSpacingAfter(10f);
        document.add(booksSection);

        document.add(new Chunk(new LineSeparator(1f, 100f, PRIMARY_COLOR, Element.ALIGN_CENTER, -1)));
        document.add(Chunk.NEWLINE);

        // Tableau des livres
        PdfPTable table = new PdfPTable(3);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{2, 5, 2});
        
        // En-têtes du tableau
        table.addCell(createHeaderCell("Code livre"));
        table.addCell(createHeaderCell("Intitulé"));
        table.addCell(createHeaderCell("Quantité"));
        
        // Remplissage du tableau
        for (ItemPret item : items) {
            String[] infosLivre = getInfosLivre(item.getIdLivre());
            table.addCell(createCell(item.getIdLivre(), normalFont));
            table.addCell(createCell(infosLivre[0], normalFont));
            table.addCell(createCell(String.valueOf(item.getQuantite()), normalFont));
        }
        
        document.add(table);

        // Section Dates
        Paragraph datesSection = new Paragraph("Dates importantes", sectionFont);
        datesSection.setSpacingBefore(20f);
        datesSection.setSpacingAfter(10f);
        document.add(datesSection);

        document.add(new Chunk(new LineSeparator(1f, 100f, PRIMARY_COLOR, Element.ALIGN_CENTER, -1)));
        document.add(Chunk.NEWLINE);

        SimpleDateFormat sdf = new SimpleDateFormat("EEEE dd MMMM yyyy", java.util.Locale.FRENCH);
        
        PdfPTable datesTable = new PdfPTable(2);
        datesTable.setWidthPercentage(60);
        datesTable.setHorizontalAlignment(Element.ALIGN_LEFT);
        datesTable.getDefaultCell().setBorder(Rectangle.NO_BORDER);

        datesTable.addCell(createCell("Date de prêt :", highlightFont));
        datesTable.addCell(createCell(sdf.format(datePret), normalFont));
        datesTable.addCell(createCell("Date de retour :", highlightFont));
        datesTable.addCell(createCell(sdf.format(dateRetour), normalFont));

        document.add(datesTable);
        document.add(Chunk.NEWLINE);

        // Message de rappel
        Paragraph reminder = new Paragraph("Remarque : Veuillez retourner les livres à temps pour éviter les pénalités.", 
                                         new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC, SECONDARY_COLOR));
        reminder.setAlignment(Element.ALIGN_CENTER);
        reminder.setSpacingBefore(20f);
        document.add(reminder);

        document.close();
    }

    private static PdfPCell createCell(String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(5f);
        return cell;
    }

    private static PdfPCell createHeaderCell(String text) {
        Font font = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE);
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(PRIMARY_COLOR);
        cell.setPadding(5f);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        return cell;
    }

    private static String[] getInfosMembre(String idMembre) throws SQLException {
        String[] infos = new String[4]; // nom, age, sexe, contact
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "SELECT nom, age, sexe, contact FROM MEMBRE WHERE idpers = ?")) {
            
            stmt.setString(1, idMembre);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) throw new SQLException("Membre non trouvé");
                infos[0] = rs.getString("nom");
                infos[1] = rs.getString("age");
                infos[2] = rs.getString("sexe");
                infos[3] = rs.getString("contact");
            }
        }
        return infos;
    }

    private static String[] getInfosLivre(String idLivre) throws SQLException {
        String[] infos = new String[1]; // designation seulement
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "SELECT designation FROM LIVRE WHERE idlivre = ?")) {
            
            stmt.setString(1, idLivre);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) throw new SQLException("Livre non trouvé");
                infos[0] = rs.getString("designation");
            }
        }
        return infos;
    }
}