package GFG.OOPS;

public class pokemonConstructor {
    private static class Pokemon{
        int power;
        String type;
        int ab=1;
        Pokemon(String t, int p){
            this.type=t;
            this.power=p;
        }
    }
    public static void main(String[ ]args){
        Pokemon pikachu = new Pokemon("Electric",70);
        Pokemon jigglypuff = new Pokemon("Fairy",45);
        pikachu.ab=10;
        System.out.println(pikachu.type);
        System.out.println(pikachu.power);
        System.out.println(jigglypuff.ab);
    }

}
