package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Ceo;
import com.TATA._STRIVE.TAKIP.Service.CeoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ceos")
public class CeoController {
    private final CeoService service;

    public CeoController(CeoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ceo> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Ceo getById(@PathVariable Integer id) {
        return service.getById(id);
    }

    @PostMapping
    public Ceo create(@RequestBody Ceo c) {
        return service.save(c);
    }

    @PutMapping("/{id}")
    public Ceo update(@PathVariable Integer id, @RequestBody Ceo c) {
        c.setCeoId(id);
        return service.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
