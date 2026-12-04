package tn.esprit.autoloc.web.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationDto;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {ClientMapper.class, VehiculeMapper.class, ContratMapper.class})
public interface ReservationMapper {

    ReservationDto toDto(Reservation reservation);

    List<ReservationDto> toDtoList(List<Reservation> reservations);

    Reservation toEntity(ReservationDto dto);

    List<Reservation> toEntityList(List<ReservationDto> dtos);
}
