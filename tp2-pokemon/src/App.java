public class App {
    public static void main(String[] args) {
        
        Attaques waterGun = new Attaques("Water Gun", 50, PokemonType.Water);
        Attaques flamethrower = new Attaques("Flamethrower", 50, PokemonType.Fire);
        Attaques branchPoke = new Attaques("Branch Poke", 50, PokemonType.Plant);
        
        EauPokemon pokemon1 = new EauPokemon(7, "Squirtle", waterGun, 5, 44, 48, 65, 50, 64, 43);
        FeuPokemon pokemon2 = new FeuPokemon(4, "Charmander", flamethrower, 5, 39, 52, 43, 60, 50, 65);
        
        Combat combat = new Combat(pokemon1, pokemon2);
        combat.startCombat();
    }
}
