
package com.kim.skynet.model;

public class Supervisor extends Usuario  {
        public Supervisor() { super(); }

    public Supervisor(Usuario u) {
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
