package edu.alumno.yordan.taller_mecanico.service;

import java.util.List;

import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoList;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoResponse;

public interface VehiculoService {
    //Crear un vehiculo nuevo
    public VehiculoResponse create(VehiculoEdit vehiculoEdit);
    
    //Leer un vehiculo por id
    public VehiculoResponse read(Long id);

    //leer un vehiculo si pertenece al cliente
    public VehiculoResponse readForCliente(Long id, String email);
    
    // Actualizar un vehiculo que ya existe
    public VehiculoResponse update(Long id, VehiculoEdit vehiculoEdit);
    
    // Borrar un vehiculo
    public void delete(Long id);
    
    // Obtener todos los vehiculos
    public List<VehiculoList> findAll();

    //Obtener todos los vehiculos de un cliente por email
    public List<VehiculoList> findAllByClienteEmail(String email);
}
