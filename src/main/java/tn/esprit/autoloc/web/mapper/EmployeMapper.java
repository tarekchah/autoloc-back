package tn.esprit.autoloc.web.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDto;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = VehiculeMapper.class)
public interface EmployeMapper {

    EmployeDto toDto(Employe employe);

    List<EmployeDto> toDtoList(List<Employe> employes);

    Employe toEntity(EmployeDto dto);

    List<Employe> toEntityList(List<EmployeDto> dtos);
}
