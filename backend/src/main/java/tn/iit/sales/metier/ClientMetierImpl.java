package tn.iit.sales.metier;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.iit.sales.dto.ClientDto;
import tn.iit.sales.entities.Client;
import tn.iit.sales.exception.ConflictException;
import tn.iit.sales.exception.ResourceNotFoundException;
import tn.iit.sales.repository.ClientRepository;
import tn.iit.sales.repository.InvoiceRepository;

import java.util.List;

@Service
@Transactional
public class ClientMetierImpl implements ClientMetier {
    private final ClientRepository clients;
    private final InvoiceRepository invoices;

    public ClientMetierImpl(ClientRepository clients, InvoiceRepository invoices) {
        this.clients = clients; this.invoices = invoices;
    }

    public List<ClientDto> findAll() {
        return clients.findAll().stream().map(this::toDto).toList();
    }
    public ClientDto findById(Long id) { return toDto(get(id)); }

    public ClientDto create(ClientDto d) {
        if (clients.existsByEmail(d.email())) throw new ConflictException("Email already used");
        return toDto(clients.save(new Client(d.name(), d.email(), d.phone(), d.address())));
    }
    public ClientDto update(Long id, ClientDto d) {
        Client c = get(id);
        if (clients.existsByEmailAndIdNot(d.email(), id))
            throw new ConflictException("Email already used");
        c.setName(d.name()); c.setEmail(d.email());
        c.setPhone(d.phone()); c.setAddress(d.address());
        return toDto(c);
    }
    public void delete(Long id) {
        Client c = get(id);
        if (invoices.existsByClientId(id)) throw new ConflictException("Client has invoices");
        clients.delete(c);
    }
    private Client get(Long id) {
        return clients.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Client " + id + " not found"));
    }
    private ClientDto toDto(Client c) {
        return new ClientDto(c.getId(), c.getName(), c.getEmail(), c.getPhone(), c.getAddress());
    }
}