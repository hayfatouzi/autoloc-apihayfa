
package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientDTO;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface ClientMapper {

    ClientDTO toDto(Client client);

    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientDTO dto);
}
