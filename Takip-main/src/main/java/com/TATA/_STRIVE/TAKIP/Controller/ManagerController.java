package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.Manager;
import com.TATA._STRIVE.TAKIP.Service.ManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/manager")
public class ManagerController {
    @Autowired
    private ManagerService managerService;

    @GetMapping("/Mfetch")
    public ResponseEntity<List<Manager>> getalldetails(){

        return ResponseEntity.ok(managerService.getalldetails());
    }
    @PostMapping
    public ResponseEntity<Manager> insert(@RequestBody Manager manager){
        return ResponseEntity.ok(managerService.insert(manager));
    }
    @PutMapping("{id}")
    public ResponseEntity<Manager> update(@PathVariable Integer id ,@RequestBody Manager manager1){
        return ResponseEntity.ok(managerService.update(id,manager1));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Manager> delete(@PathVariable Integer id){
        return ResponseEntity.ok(managerService.delete(id));
    }


}
