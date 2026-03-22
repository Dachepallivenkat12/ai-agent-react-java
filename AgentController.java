package com.example.agent.controller;

import com.example.agent.service.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AgentController {

    @Autowired
    private AgentService service;

    @PostMapping("/ask")
    public String ask(@RequestBody String input) {
        return service.process(input);
    }
}