package edu.alumno.yordan.taller_mecanico.service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import edu.alumno.yordan.taller_mecanico.model.db.UsuarioDb;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioInfo;
import edu.alumno.yordan.taller_mecanico.security.dto.UsuarioResponse;

@Mapper(uses = {RolMapper.class})
public interface UsuarioMapper {
    @Mapping(target = "roles", source = "roles")
    UsuarioResponse usuarioDbToUsuarioResponse(UsuarioDb usuarioDb);

    @Mapping(target = "roles", source = "roles")
    UsuarioInfo usuarioDbToUsuarioInfo(UsuarioDb usuarioDb);
}
