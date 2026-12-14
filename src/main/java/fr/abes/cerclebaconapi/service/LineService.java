package fr.abes.cerclebaconapi.service;

import fr.abes.cerclebaconapi.repository.LineRepository;
import fr.abes.cerclebaconapi.entity.LineEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LineService {
    private final LineRepository lineRepository;

    public List<LineEntity> getAllLines() {
        return lineRepository.findAll();
    }
}
