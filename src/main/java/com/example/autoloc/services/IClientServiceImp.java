package com.example.autoloc.services;

import com.example.autoloc.dto.ClientRequestDto;
import com.example.autoloc.dto.ClientResponseDto;
import com.example.autoloc.entities.Client;
import com.example.autoloc.mappers.ClientMapper;
import com.example.autoloc.repositories.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@Service
@AllArgsConstructor
public class IClientServiceImp implements IClientService {

    private static final ZoneId ZONE_TUNIS = ZoneId.of("Africa/Tunis");

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto clientRequestDto) {
        // 1) DTO -> entite
        Client client = clientMapper.toEntity(clientRequestDto);
        // 2) La date d'inscription est la date du jour
        client.setDateInscription(LocalDate.now(ZONE_TUNIS));
        // 3) Enregistrement puis entite -> DTO de reponse
        Client clientEnregistre = clientRepository.save(client);
        return clientMapper.toResponseDto(clientEnregistre);
    }

    @Override
    public ClientResponseDto modifierClient(Long idClient, ClientRequestDto clientRequestDto) {
        Client client = trouverClient(idClient);
        clientMapper.updateEntity(clientRequestDto, client);
        return clientMapper.toResponseDto(clientRepository.save(client));
    }

    @Override
    public List<ClientResponseDto> consulterClients() {
        return clientMapper.toResponseDtoList(clientRepository.findAll());
    }

    @Override
    public ClientResponseDto consulterClientById(Long idClient) {
        return clientMapper.toResponseDto(trouverClient(idClient));
    }

    @Override
    public void supprimerClient(Long idClient) {
        clientRepository.deleteById(idClient);
    }

    // ===== Atelier JPQL =====
    @Override
    public List<Object[]> countReservationsByClient() {
        return clientRepository.countReservationsByClient();
    }

    // Cherche le client ou renvoie une erreur 404 s'il n'existe pas
    private Client trouverClient(Long idClient) {
        return clientRepository.findById(idClient)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Client introuvable : " + idClient));
    }
}
