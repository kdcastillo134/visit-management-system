
package com.kim.skynet.service;

import jakarta.mail.internet.MimeMessage;
import java.io.File;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    private JavaMailSender mailSender;

    public void enviarCorreo(String destinatario, String asunto, String cuerpo) {
        try {
            SimpleMailMessage mensaje = new SimpleMailMessage();

            mensaje.setFrom("notificaciones@skynet.com");
            mensaje.setTo(destinatario);
            mensaje.setSubject(asunto);
            mensaje.setText(cuerpo);

            mailSender.send(mensaje);
            System.out.println("Correo enviado correctamente!");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al enviar correo: " + e.getMessage());
        }
    }
    
        public void enviarCorreoConAdjunto(String destinatario, String asunto, String cuerpo, File archivoAdjunto) {
        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true);

            helper.setFrom("notificaciones@skynet.com");
            helper.setTo(destinatario);
            helper.setSubject(asunto);
            helper.setText(cuerpo, true);
            
            if (archivoAdjunto != null) {
            helper.addAttachment(archivoAdjunto.getName(), archivoAdjunto);
        }

            mailSender.send(mensaje);
            System.out.println("Correo enviado correctamente!");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al enviar correo: " + e.getMessage());
        }
    }
}
