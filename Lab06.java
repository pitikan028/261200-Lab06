public class Lab06 {
    public static void main(String[] args) {
        Shark shark = new Shark();
        SurgeonFish surgeonFish = new SurgeonFish();
        FlyingShark flyingShark = new FlyingShark();
        Insect insect = new Insect();

        // Dynamic polymorphism
        shark.eat(surgeonFish);         // eat(Fish)
        shark.eat(new Shark());         // eat(Fish)

        // Static polymorphism (method overloading)
        flyingShark.eat(new Shark());   // eat(Fish)
        flyingShark.eat(insect);        // eat(Flyable)

        // Polymorphic assignments
        Fish fish = new Shark();        // Shark is-a Fish
        Flyable flyer = new FlyingShark(); // FlyingShark is-a Flyable

        fish.swim();                    // Shark's swim()
        flyer.fly();                    // FlyingShark's fly()
    }
}