package edu.alumno.yordan.taller_mecanico.service.mapper;

import java.util.Set;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import edu.alumno.yordan.taller_mecanico.model.db.RolDb;
import edu.alumno.yordan.taller_mecanico.model.enums.RolNombre;
import edu.alumno.yordan.taller_mecanico.security.dto.RolInfo;

@Mapper
public interface RolMapper {
    RolMapper INSTANCE = Mappers.getMapper(RolMapper.class);

    default RolNombre rolDbToRolNombre(RolDb rolDb) {
        return rolDb.getNombre();
    }

    default Set<RolNombre> rolesDbToRolesNombre(Set<RolDb> rolesDb) {
        return rolesDb.stream().map(RolDb::getNombre).collect(Collectors.toSet());
    }

    default RolInfo rolDbToRolInfo(RolDb rolDb) {
        return new RolInfo(rolDb.getNombre().name());
    }

    default Set<RolInfo> rolesDbToRolesInfo(Set<RolDb> rolesDb) {
        return rolesDb.stream().map(this::rolDbToRolInfo).collect(Collectors.toSet());
    }
}
