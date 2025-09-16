public abstract class Pokemon {
    private int nationalNumber;
    private String name;
    private PokemonType type;
    private Attaques atk1;
    private int level; 
    private int hp;
    private int attack;    
    private int defense;
    private int attackSpe;
    private int defenseSpe;
    private int speed;

    public Pokemon(int nationalNumber, String name, PokemonType type, Attaques atk1, int level, int hp, int attack, int defense,
            int attackSpe, int defenseSpe, int speed) {
        this.nationalNumber = nationalNumber;
        this.name = name;
        this.type = type;
        this.atk1 = atk1;
        this.level = level;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.attackSpe = attackSpe;
        this.defenseSpe = defenseSpe;
        this.speed = speed;
    }

    public int getNationalNumber() {
        return nationalNumber;
    }

    public void setNationalNumber(int nationalNumber) {
        this.nationalNumber = nationalNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PokemonType getType() {
        return type;
    }

    public void setType(PokemonType type) {
        this.type = type;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getAttackSpe() {
        return attackSpe;
    }

    public void setAttackSpe(int attackSpe) {
        this.attackSpe = attackSpe;
    }

    public int getDefenseSpe() {
        return defenseSpe;
    }

    public void setDefenseSpe(int defenseSpe) {
        this.defenseSpe = defenseSpe;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public String toString() {
        String datas = ("N°"+this.nationalNumber+
                        ", Name: "+this.name+
                        ", Type: "+this.type+
                        ", Level: "+this.level+
                        ", HP: "+this.hp+
                        ", Atk: "+this.attack+
                        ", Def: "+this.defense+
                        ", AtkSpe: "+this.attackSpe+
                        ", DefSPe: "+this.defenseSpe+
                        ", Speed: "+this.speed
        );
        return datas;
    }

    public abstract void attaquer(Pokemon adverse);

    public double calculerDommage(Pokemon adverse, int puissance, boolean special) {
        double attackType;
        if (special) {
            attackType = adverse.getAttackSpe();
        } else {
            attackType = adverse.getAttack();
        }
        double defenseType;
        if (special) {
            defenseType = adverse.getDefenseSpe();
        } else {
            defenseType = adverse.getDefense();
        }

        double multiplicator = 1;
        switch (adverse.getType()) {
            case Fire:
                switch (this.atk1.type) {
                    case Water:
                        System.out.println("C'est super efficace !");
                        multiplicator = 2;
                        break;
                    case Plant:
                        System.out.println("Ce n'est pas très efficace...");
                        multiplicator = 0.5;
                        break;
                    default:
                        break;
                }
                break;
            case Water:
                switch (this.atk1.type) {
                    case Plant:
                        System.out.println("C'est super efficace !");
                        multiplicator = 2;
                        break;
                    case Fire:
                        System.out.println("Ce n'est pas très efficace...");
                        multiplicator = 0.5;
                        break;
                    default:
                        break;
                }
                break;
            case Plant:
                switch (this.atk1.type) {
                    case Fire:
                        System.out.println("C'est super efficace !");
                        multiplicator = 2;
                        break;
                    case Water:
                        System.out.println("Ce n'est pas très efficace...");
                        multiplicator = 0.5;
                        break;
                    default:
                        break;
                }
                break;
        }

        double damage = (((((2 * this.level)/5 + 2) * puissance * attackType) / (defenseType * 50)) + 2) * multiplicator;
        return damage;
    }

    public Attaques getAtk1() {
        return atk1;
    }

    public void setAtk1(Attaques atk1) {
        this.atk1 = atk1;
    }

}
