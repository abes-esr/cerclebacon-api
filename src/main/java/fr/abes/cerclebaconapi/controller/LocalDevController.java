package fr.abes.cerclebaconapi.controller;

import fr.abes.cerclebaconapi.entity.LineEntity;
import fr.abes.cerclebaconapi.service.LineService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/dev")
@RequiredArgsConstructor
@Profile({"localhost"})
public class LocalDevController {
    private final LineService lineService;

    @GetMapping(value = "/lines")
    public List<LineEntity> getAllLines() {
        return lineService.getAllLines();
    }
}
