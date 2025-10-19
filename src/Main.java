public class Main {
    public static void main(String[] args) {
        Zoo myZoo = new Zoo();

        Dolphin d1 = new Dolphin("Flipper", 5, "Océan");
        Penguin p1 = new Penguin("Pingo", 3, "Arctique", 30.5);
        Penguin p2 = new Penguin("Tux", 4, "Antarctique", 45.0);
        Dolphin d2 = new Dolphin("Blue", 8, "Mer Rouge");

        myZoo.addAquaticAnimal(d1);
        myZoo.addAquaticAnimal(p1);
        myZoo.addAquaticAnimal(p2);
        myZoo.addAquaticAnimal(d2);

        myZoo.makeAllSwim();

        System.out.println("\n🐧 Profondeur maximale des pingouins : " + myZoo.getMaxPenguinDepth() + " mètres");


        myZoo.displayCountByType();


        System.out.println(d1.equals(d2));
        System.out.println(d1.equals(p1));
    }
}

