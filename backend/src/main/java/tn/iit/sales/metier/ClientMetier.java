package tn.iit.sales.metier;

import tn.iit.sales.dto.ClientDto;

import java.util.List;

public interface ClientMetier {
    List<ClientDto> findAll();
    ClientDto findById(Long id);
    ClientDto create(ClientDto dto);
    ClientDto update(Long id, ClientDto dto);
    void delete(Long id);
}