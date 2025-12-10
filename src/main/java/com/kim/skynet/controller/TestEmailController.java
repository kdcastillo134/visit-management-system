
package com.kim.skynet.controller;

import com.kim.skynet.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class TestEmailController {
     @Autowired
    private EmailService emailService;

    @GetMapping("/test-email")
    public String testEmail() {
        emailService.enviarCorreo(
                "tu_correo_real@gmail.com", 
                "Prueba desde Skynet",
                "El correo funciona correctamente."
        );
        return "Email enviado!";
    }
}
