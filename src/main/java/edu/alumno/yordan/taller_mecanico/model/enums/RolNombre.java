package edu.alumno.yordan.taller_mecanico.model.enums;

public enum RolNombre {
    ROLE_ADMIN("Administrador"),
    ROLE_MECANICO("Mecanico"),
    ROLE_CLIENTE("Cliente");

    private final String descripcion;

    RolNombre(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
