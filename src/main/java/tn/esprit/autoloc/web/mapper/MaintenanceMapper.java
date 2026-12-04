package tn.esprit.autoloc.web.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.web.dto.MaintenanceDto;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = VehiculeMapper.class)
public interface MaintenanceMapper {

    MaintenanceDto toDto(Maintenance maintenance);

    List<MaintenanceDto> toDtoList(List<Maintenance> maintenances);

    Maintenance toEntity(MaintenanceDto dto);

    List<Maintenance> toEntityList(List<MaintenanceDto> dtos);
}
