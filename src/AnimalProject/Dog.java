package AnimalProject;

class Dog extends Animal {
    // Dog class that extends Animal and implements the makeSound method
    @Override
    public void makeSound() {
        System.out.println("The dog says: Woof Woof!");
    }
}
