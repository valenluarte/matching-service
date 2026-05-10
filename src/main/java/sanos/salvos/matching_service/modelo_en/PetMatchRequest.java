package sanos.salvos.matching_service.modelo_en;

public class PetMatchRequest {

    private String petType;
    private String petColor;
    private String petBreed;
    private Double latitude;
    private Double longitude;
    private String reportType;

    public String getPetType() { return petType; }
    public void setPetType(String petType) { this.petType = petType; }

    public String getPetColor() { return petColor; }
    public void setPetColor(String petColor) { this.petColor = petColor; }

    public String getPetBreed() { return petBreed; }
    public void setPetBreed(String petBreed) { this.petBreed = petBreed; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }
}