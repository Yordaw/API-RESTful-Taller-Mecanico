package edu.alumno.yordan.taller_mecanico.service;

import java.util.List;

import edu.alumno.yordan.taller_mecanico.model.dto.ClienteEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteList;
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteResponse;

public interface ClienteService {
    //crear un nuevo cliente
    public ClienteResponse create(ClienteEdit clienteEdit);
    
    //leer un cliente por su id
    public ClienteResponse read(Long id);

    
    //leer un cliente por su email
    public ClienteResponse readByEmail(String email);
    
    //actualizar un cliente existente
    public ClienteResponse update(Long id, ClienteEdit clienteEdit);
    
    //Borrar un cliente
    public void delete(Long id);
    

    //Obtener todos los clientes
    public List<ClienteList> findAll();
}
