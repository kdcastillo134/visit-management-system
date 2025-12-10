
package com.kim.skynet.model;

public class Tecnico extends Usuario {
        public Tecnico() { super(); }

    public Tecnico(Usuario u) {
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
