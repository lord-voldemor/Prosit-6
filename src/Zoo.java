
    public class Zoo {


        private Aquatic[] aquaticAnimals = new Aquatic[10];


        private int aquaticCount = 0;


        public void addAquaticAnimal(Aquatic animal) {
            if (aquaticCount < aquaticAnimals.length) {
                aquaticAnimals[aquaticCount] = animal;
                aquaticCount++;
                System.out.println(animal.getName() + " ajouté au zoo !");
            } else {
                System.out.println("❌ Le zoo est plein, impossible d’ajouter plus d’animaux aquatiques.");
            }
        }


        public void makeAllSwim() {
            System.out.println("\n🐬 Les animaux aquatiques nagent :");
            for (int i = 0; i < aquaticCount; i++) {
                aquaticAnimals[i].swim();
            }
        }


        public Aquatic[] getAquaticAnimals() {
            return aquaticAnimals;
        }


        public int getAquaticCount() {
            return aquaticCount;
        }
        public double getMaxPenguinDepth() {
            double maxDepth = 0;

            for (int i = 0; i < aquaticCount; i++) {

                if (aquaticAnimals[i] instanceof Penguin) {
                    Penguin penguin = (Penguin) aquaticAnimals[i];
                    if (penguin.getMaxDepth() > maxDepth) {
                        maxDepth = penguin.getMaxDepth();
                    }
                }
            }

            return maxDepth;
        }
        public void displayCountByType() {
            int dolphinCount = 0;
            int penguinCount = 0;

            // Parcours du tableau d’animaux aquatiques
            for (int i = 0; i < aquaticCount; i++) {
                if (aquaticAnimals[i] instanceof Dolphin) {
                    dolphinCount++;
                } else if (aquaticAnimals[i] instanceof Penguin) {
                    penguinCount++;
                }
            }

            System.out.println("\n📊 Statistiques du zoo :");
            System.out.println("Nombre de dauphins : " + dolphinCount);
            System.out.println("Nombre de pingouins : " + penguinCount);
        }


    }
