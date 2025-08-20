//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


//starting with inheritance - polymorphism and encapsulation would be implemented likewise, will make abstract classes for abstraction.

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("first ever commit to git! lets go!");
        //single level inheritence - animal -> horse
        // hirarchy inheritance animal -> bigcats -> cat
        //hybrid inheritance is both of the above
        //multiple inheritance -> interface herbivores

        Horse h1 = new Horse();
        h1.walk();
        h1.eat();

        Cat cat = new Cat();
        cat.walk();



    }
}