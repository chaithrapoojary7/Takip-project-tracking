package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Client;
import com.TATA._STRIVE.TAKIP.Service.ClientService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @GetMapping
    public List<Client> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Client getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public Client create(@RequestBody Client c) {
        return service.save(c);
    }

    @PutMapping("/{id}")
    public Client update(@PathVariable Integer id, @RequestBody Client c) {
        c.setClientId(id);
        return service.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
