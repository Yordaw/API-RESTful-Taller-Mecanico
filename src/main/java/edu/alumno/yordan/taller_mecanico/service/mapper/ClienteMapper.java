package edu.alumno.yordan.taller_mecanico.service.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import edu.alumno.yordan.taller_mecanico.model.db.ClienteDb;
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteList;
import edu.alumno.yordan.taller_mecanico.model.dto.ClienteResponse;

@Mapper
public interface ClienteMapper {
    ClienteMapper INSTANCE = Mappers.getMapper(ClienteMapper.class);

    //convierte un objeto de tipo ClienteDb en un objeto de tipo ClienteResponse
    ClienteResponse clienteDbToClienteResponse(ClienteDb clienteDb);

    // convierte un objeto de ClienteEdit a un objeto de tipo ClienteDb
    ClienteDb clienteEditToClienteDb(ClienteEdit clienteEdit);

    //Actualiza un objeto de tipo ClienteDb con los datos de un objeto de tipo ClienteEdit
    void updateClienteDbFromClienteEdit(ClienteEdit clienteEdit, @MappingTarget ClienteDb clienteDb);

   
    //Convierte una lista de objetos ClienteDb en una lista de objetos ClienteList
    List<ClienteList> clientesDbToClientesList(List<ClienteDb> clientesDb);
}
