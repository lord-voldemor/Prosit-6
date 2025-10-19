public class Animal {
    // 🔹 Attributs communs
    protected String name;
    protected int age;

    // 🔹 Constructeur
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 🔹 Getters et setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // 🔹 (Optionnel) Méthode d’affichage
    public void display() {
        System.out.println("Nom : " + name + ", Âge : " + age);
    }
}
