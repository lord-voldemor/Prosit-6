public class Dolphin extends Aquatic {
    public Dolphin(String name, int age, String habitat) {
        super(name, age, habitat);
    }

    @Override
    public void swim() {
        System.out.println(getName() + " le dauphin nage gracieusement dans " + habitat + ".");
    }
}
