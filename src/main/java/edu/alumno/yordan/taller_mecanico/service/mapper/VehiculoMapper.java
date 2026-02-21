package edu.alumno.yordan.taller_mecanico.service.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import edu.alumno.yordan.taller_mecanico.model.db.VehiculoDb;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoList;
import edu.alumno.yordan.taller_mecanico.model.dto.VehiculoResponse;

@Mapper
public interface VehiculoMapper {
    VehiculoMapper INSTANCE = Mappers.getMapper(VehiculoMapper.class);

    
    // Convierte un objeto de tipo VehiculoDb en un objeto de tipo VehiculoResponse
    @Mapping(target = "clienteId", source = "cliente.id")
    @Mapping(target = "clienteNombre", expression = "java(vehiculoDb.getCliente().getNombre() + \" \" + vehiculoDb.getCliente().getApellidos())")
    VehiculoResponse vehiculoDbToVehiculoResponse(VehiculoDb vehiculoDb);

    // convierte un objeto de tipo VehiculoEdit en un objeto de tipo VehiculoDb
    //el campo "cliente" se asigna manualmente en el service
    @Mapping(target = "cliente", ignore = true)
    VehiculoDb vehiculoEditToVehiculoDb(VehiculoEdit vehiculoEdit);

    // Actualiza un objeto de tipo VehiculoDb con los datos de un objeto de tipo VehiculoEdit
    //el campo "cliente" se asigna manualmente en el service si cambia
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaAlta", ignore = true)
    void updateVehiculoDbFromVehiculoEdit(VehiculoEdit vehiculoEdit, @MappingTarget VehiculoDb vehiculoDb);

    //LIST
    // Convierte un objeto de tipo VehiculoDb en un objeto de tipo VehiculoList
    @Mapping(target = "clienteNombre", expression = "java(vehiculoDb.getCliente().getNombre() + \" \" + vehiculoDb.getCliente().getApellidos())")
    VehiculoList vehiculoDbToVehiculoList(VehiculoDb vehiculoDb);

    //convierte una lista de objetos VehiculoDb en una lista de objetos VehiculoList
    List<VehiculoList> vehiculosDbToVehiculosList(List<VehiculoDb> vehiculosDb);
}
