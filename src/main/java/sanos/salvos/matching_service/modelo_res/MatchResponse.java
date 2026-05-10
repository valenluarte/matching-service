package sanos.salvos.matching_service.modelo_res;

public class MatchResponse {

    private Double score;
    private String recommendation;

    public MatchResponse(Double score, String recommendation) {
        this.score = score;
        this.recommendation = recommendation;
    }
    

    public Double getScore() {
        return score;
    }

    public String getRecommendation() {
        return recommendation;
    }
}