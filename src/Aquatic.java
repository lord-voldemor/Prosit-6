public abstract class Aquatic extends Animal {
    protected String habitat;

    public Aquatic(String name, int age, String habitat) {
        super(name, age);
        this.habitat = habitat;
    }


    public abstract void swim();
    @Override
    public boolean equals(Object obj) {
        // Vérifie si on compare le même objet
        if (this == obj)
            return true;

        // Vérifie si l'objet comparé n'est pas nul ou d'une autre classe
        if (obj == null || getClass() != obj.getClass())
            return false;

        // Conversion en type Aquatic
        Aquatic other = (Aquatic) obj;

        // Vérifie si name, age et habitat sont identiques
        return this.name.equals(other.name)
                && this.age == other.age
                && this.habitat.equals(other.habitat);
    }
    @Override
    public String toString() {
        return getClass().getSimpleName() + " {name='" + name + "', age=" + age + ", habitat='" + habitat + "'}";
    }




}

