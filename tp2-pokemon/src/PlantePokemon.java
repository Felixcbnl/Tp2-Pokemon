public class PlantePokemon extends Pokemon {

    public PlantePokemon(int nationalNumber, String name, Attaques atk1, int level, int hp, int attack,
            int defense, int attackSpe, int defenseSpe, int speed) {
        super(nationalNumber, name, PokemonType.Plant, atk1, level, hp, attack, defense, attackSpe, defenseSpe, speed);
    }

    @Override
    public void attaquer(Pokemon adverse) {
        System.out.println(this.getName()+" utilise "+this.getAtk1().nom+" !");
        double damages = this.calculerDommage(adverse, 50, false);
        adverse.setHp(adverse.getHp() - (int)damages);
        System.out.println(adverse.getName() + " perd " + (int)damages + " HP");
        System.out.println(adverse.getName() + " (HP:" + adverse.getHp() + ")");
    }

}
