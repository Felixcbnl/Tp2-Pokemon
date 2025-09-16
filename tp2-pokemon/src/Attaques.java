public class Attaques {
    String nom;
    int puissance;
    PokemonType type;
    
    public Attaques(String nom, int puissance, PokemonType type) {
        this.nom = nom;
        this.puissance = puissance;
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public int getPuissance() {
        return puissance;
    }

    public PokemonType getType() {
        return type;
    }

    
}
