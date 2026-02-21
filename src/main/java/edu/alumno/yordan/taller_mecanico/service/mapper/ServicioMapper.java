package edu.alumno.yordan.taller_mecanico.service.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import edu.alumno.yordan.taller_mecanico.model.db.ServicioDb;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioCountByEstadoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioCountByMecanicoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioEdit;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioHorasByMecanicoResponse;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioList;
import edu.alumno.yordan.taller_mecanico.model.dto.ServicioResponse;
import edu.alumno.yordan.taller_mecanico.model.enums.EstadoServicio;

@Mapper
public interface ServicioMapper {
    ServicioMapper INSTANCE = Mappers.getMapper(ServicioMapper.class);

    // CRUD
    @Mapping(target = "vehiculoId", source = "vehiculo.id")
    @Mapping(target = "vehiculoMatricula", source = "vehiculo.matricula")
    @Mapping(target = "mecanicoId", source = "mecanico.id")
    @Mapping(target = "mecanicoNickname", source = "mecanico.nickname")
    ServicioResponse servicioDbToServicioResponse(ServicioDb servicioDb);

    @Mapping(target = "vehiculo", ignore = true)
    @Mapping(target = "mecanico", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "totalManoObra", ignore = true)
    ServicioDb servicioEditToServicioDb(ServicioEdit servicioEdit);

    @Mapping(target = "vehiculo", ignore = true)
    @Mapping(target = "mecanico", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fecha", ignore = true)
    @Mapping(target = "totalManoObra", ignore = true)
    void updateServicioDbFromServicioEdit(ServicioEdit servicioEdit, @MappingTarget ServicioDb servicioDb);

    //LIST
    @Mapping(target = "vehiculoMatricula", source = "vehiculo.matricula")
    @Mapping(target = "mecanicoNickname", source = "mecanico.nickname")
    ServicioList servicioDbToServicioList(ServicioDb servicioDb);

    List<ServicioList> serviciosDbToServiciosList(List<ServicioDb> serviciosDb);




    //Agrupadas
    static List<ServicioCountByMecanicoResponse> toServicioCountByMecanico(List<Object[]> results) {
        return results.stream()
                .map(result -> new ServicioCountByMecanicoResponse((Long) result[0], (String) result[1], (Long) result[2]))
                .collect(Collectors.toList());
    }

    static List<ServicioCountByEstadoResponse> toServicioCountByEstado(List<Object[]> results) {
        return results.stream()
                .map(result -> new ServicioCountByEstadoResponse((EstadoServicio) result[0], (Long) result[1]))
                .collect(Collectors.toList());
    }

    static List<ServicioHorasByMecanicoResponse> toServicioHorasByMecanico(List<Object[]> results) {
        return results.stream()
                .map(result -> new ServicioHorasByMecanicoResponse((Long) result[0], (String) result[1], (BigDecimal) result[2]))
                .collect(Collectors.toList());
    }
}
