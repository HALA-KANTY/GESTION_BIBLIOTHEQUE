package com.bibliotheque.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import javax.swing.JOptionPane;

public class EmailNotifier {
    private static final String FROM_EMAIL = "befenosteeven@gmail.com";
    private static final String APP_PASSWORD = "cyuvgabwtqxklvvg"; // Mot de passe d'application
    
    public static boolean envoyerNotificationMembre(String nomMembre, String emailMembre, 
            String livre, Date datePret, Date dateRetour, int joursRestants) {
        
        // Configuration des propriétés SMTP
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        
        // Création de la session
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, APP_PASSWORD);
            }
        });
        
        try {
            // Création du message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailMembre));
            
            // Sujet différent selon si le prêt est en retard ou non
            String sujet;
            String contenu;
            
            if (joursRestants < 0) {
                sujet = "URGENT: Retour de livre en retard - Bibliothèque";
                contenu = "Bonjour " + nomMembre + ",\n\n"
                        + "Nous vous rappelons que le livre '" + livre + "' que vous avez emprunté le "
                        + new SimpleDateFormat("dd/MM/yyyy").format(datePret) + " aurait dû être retourné le "
                        + new SimpleDateFormat("dd/MM/yyyy").format(dateRetour) + ".\n\n"
                        + "Vous avez actuellement " + Math.abs(joursRestants) + " jours de retard.\n\n"
                        + "Merci de le retourner dès que possible pour éviter des pénalités.\n\n"
                        + "Cordialement,\nL'équipe de la bibliothèque";
            } else {
                sujet = "Rappel: Retour de livre - Bibliothèque";
                contenu = "Bonjour " + nomMembre + ",\n\n"
                        + "Ceci est un rappel concernant le livre '" + livre + "' que vous avez emprunté le "
                        + new SimpleDateFormat("dd/MM/yyyy").format(datePret) + ".\n\n"
                        + "La date de retour prévue est le " + new SimpleDateFormat("dd/MM/yyyy").format(dateRetour) 
                        + " (dans " + joursRestants + " jours).\n\n"
                        + "Merci de penser à le retourner à temps.\n\n"
                        + "Cordialement,\nL'équipe de la bibliothèque";
            }
            
            message.setSubject(sujet);
            message.setText(contenu);
            
            // Envoi du message
            Transport.send(message);
            return true;
            
        } catch (MessagingException e) {
            JOptionPane.showMessageDialog(null, 
                "Erreur lors de l'envoi de l'email: " + e.getMessage(),
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}