package com.mediflow.lab.controller;

import com.mediflow.lab.model.LabOrder;
import com.mediflow.lab.service.LabOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/lab")
@CrossOrigin(origins = "*")
public class LabOrderController {

    private final LabOrderService service;

    public LabOrderController(LabOrderService service) {
        this.service = service;
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("MS-Laboratorio funcionando");
    }
}
