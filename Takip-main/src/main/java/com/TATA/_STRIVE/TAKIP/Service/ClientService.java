package com.TATA._STRIVE.TAKIP.Service;

import com.TATA._STRIVE.TAKIP.Entity.Client;
import com.TATA._STRIVE.TAKIP.Repository.ClientRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service

public class ClientService {
    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public List<Client> getAll() {
        return repo.findAll();
    }

    public Client getById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Client save(Client c) {
        return repo.save(c);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}

