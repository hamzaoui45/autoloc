package com.example.autoloc.mappers;

import com.example.autoloc.dto.ClientRequestDto;
import com.example.autoloc.dto.ClientResponseDto;
import com.example.autoloc.entities.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;


@Mapper(componentModel = "spring")
public interface ClientMapper {
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDto clientRequestDto);
    ClientResponseDto toResponseDto(Client client);
    List<ClientResponseDto> toResponseDtoList(List<Client> clients);
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "numPermis", ignore = true)
    @Mapping(target = "dateInscription", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    void updateEntity(ClientRequestDto clientRequestDto, @MappingTarget Client client);
}
