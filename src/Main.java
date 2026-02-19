//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) { System.out.printf("Hello and welcome!");
        //Task 1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //Task 2
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //Task 3
        dog = dog - 3.5;
        System.out.println(dog);

        cat = cat - 1.6;
        System.out.println(cat);

        paper = paper - 7639;
        System.out.println(paper);

        //Task 4
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);

        //Task 5
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);

        //Task 6
        var boxerFirst = 78.2;
        var boxerSecond = 82.7;
        var totalWeight = boxerFirst + boxerSecond;
        System.out.println("Общая масса двух бойцов: " + totalWeight + "кг");
        var massDifference = boxerSecond - boxerFirst;
        System.out.println("Разница между массами бойцов: " + massDifference + "кг");

        //Task 7
        var remainder = boxerSecond % boxerFirst;
        System.out.println(remainder);


        //Task 8
        var workingHours = 640;
        var totalEmployees = workingHours / 8;
        System.out.println("Всего работников в компании - " + totalEmployees + " человек");

        var employees = totalEmployees + 94;
        var hours = employees * 8;
        System.out.println("Если в компании работает " + employees + " человек, то всего " + hours + " часов работы может быть поделено между сотрудниками");



    }
}