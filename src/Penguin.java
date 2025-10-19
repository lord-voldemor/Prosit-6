public class Penguin extends Aquatic {
    private double maxDepth; // profondeur maximale en mètres

    public Penguin(String name, int age, String habitat, double maxDepth) {
        super(name, age, habitat);
        this.maxDepth = maxDepth;
    }

    public double getMaxDepth() {
        return maxDepth;
    }

    public void setMaxDepth(double maxDepth) {
        this.maxDepth = maxDepth;
    }

    @Override
    public void swim() {
        System.out.println(getName() + " le pingouin nage jusqu’à " + maxDepth + " mètres de profondeur dans " + habitat + ".");
    }
}
