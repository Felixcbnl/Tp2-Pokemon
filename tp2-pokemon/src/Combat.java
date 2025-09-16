public class Combat {
    Pokemon pokemon1;
    Pokemon pokemon2;

    public Combat(Pokemon pokemon1, Pokemon pokemon2) {
        this.pokemon1 = pokemon1;
        this.pokemon2 = pokemon2;
    }

    public void startCombat() {
        String datasPokemon1 = this.pokemon1.toString();
        String datasPokemon2 = this.pokemon2.toString();

        String pokemon1Name = this.pokemon1.getName();
        String pokemon2Name = this.pokemon2.getName();

        boolean isPokemon1Start = true;
        if (this.pokemon2.getSpeed() > this.pokemon1.getSpeed()) {
            isPokemon1Start = false;
        }

        System.out.println("Pokemon 1 : "+datasPokemon1+"\nPokemon 2 : "+datasPokemon2);

        System.out.println("--- Début du combat ---");
        System.out.println(pokemon1Name + " (HP: "+this.pokemon1.getHp()+")");
        System.out.println(pokemon2Name + " (HP: "+this.pokemon2.getHp()+")");

        while (this.pokemon1.getHp() > 0 && this.pokemon2.getHp() > 0) {
            if (isPokemon1Start) {
                this.pokemon1.attaquer(this.pokemon2);
                isPokemon1Start = false;
                System.out.println("\n");
            } else {
                this.pokemon2.attaquer(this.pokemon1);
                isPokemon1Start = true;
                System.out.println("\n");
            }
        }
        System.out.println("Fin du combat");
    }
}
