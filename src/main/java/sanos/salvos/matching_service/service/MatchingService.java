package sanos.salvos.matching_service.service;

import org.springframework.stereotype.Service;
import sanos.salvos.matching_service.modelo_en.PetMatchRequest;
import sanos.salvos.matching_service.modelo_res.MatchResponse;

@Service
public class MatchingService {

    public MatchResponse calculateMatch(PetMatchRequest req) {

        double score = 0.0;

        String type = req.getPetType() != null ? req.getPetType() : "";
        String color = req.getPetColor() != null ? req.getPetColor() : "";
        String breed = req.getPetBreed() != null ? req.getPetBreed() : "";
        

        Double lat = req.getLatitude();
        Double lon = req.getLongitude();

        // Tipo de mascota
        if ("DOG".equalsIgnoreCase(type)) {
            score += 30;
        }

        // Color
        if ("black".equalsIgnoreCase(color)) {
            score += 20;
        }

        // Raza
        if ("labrador".equalsIgnoreCase(breed)) {
            score += 25;
        }

        // Ubicación
        if (lat != null && lon != null) {
            if (lat < -33 && lon < -70.5) {
                score += 25;
            }
        }

        String recommendation;

        if (score >= 70) {
            recommendation = "HIGH MATCH - POSSIBLE SAME PET";
        } else if (score >= 40) {
            recommendation = "MEDIUM MATCH";
        } else {
            recommendation = "LOW MATCH";
        }

        return new MatchResponse(score, recommendation);
    }
}