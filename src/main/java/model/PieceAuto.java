package model;

public class PieceAuto {
    private int id;
    private int idModeleVoiture;
    private String numeroSerie;
    private double prix;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdModeleVoiture() {
        return idModeleVoiture;
    }

    public void setIdModeleVoiture(int idModeleVoiture) {
        this.idModeleVoiture = idModeleVoiture;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }
}