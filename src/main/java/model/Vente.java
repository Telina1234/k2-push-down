package model;

public class Vente {
    private int id;
    private int idPieceAuto;
    private int quantite;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPieceAuto() {
        return idPieceAuto;
    }

    public void setIdPieceAuto(int idPieceAuto) {
        this.idPieceAuto = idPieceAuto;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}