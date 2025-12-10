/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kim.skynet.controller;

/**
 *
 * @author Kim
 */
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String mostrarLogin() {
        return "login"; // archivo login.html
    }

    @GetMapping("/inicio")
    public String mostrarInicio() {
        return "inicio"; // archivo inicio.html
    }
}
