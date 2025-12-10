/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.kim.skynet.model;

/**
 *
 * @author Kim
 */
public class Administrador extends Usuario {
   public Administrador() { super(); }

    public Administrador(Usuario u) {
        if (u == null) return;
        this.setId(u.getId());
        this.setNombre(u.getNombre());
        this.setCorreo(u.getCorreo());
        this.setPassword(u.getPassword());
        this.setTelefono(u.getTelefono());
        this.setRol(u.getRol());
        this.setActivo(u.getActivo());
    }
}
