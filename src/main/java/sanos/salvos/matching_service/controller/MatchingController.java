package sanos.salvos.matching_service.controller;

import org.springframework.web.bind.annotation.*;
import sanos.salvos.matching_service.modelo_en.PetMatchRequest;
import sanos.salvos.matching_service.modelo_res.MatchResponse;
import sanos.salvos.matching_service.service.MatchingService;

@RestController
@RequestMapping("/matching")
public class MatchingController {

    private final MatchingService service;

    public MatchingController(MatchingService service) {
        this.service = service;
    }

    @PostMapping
    public MatchResponse match(@RequestBody PetMatchRequest request) {
        return service.calculateMatch(request);
    }
}