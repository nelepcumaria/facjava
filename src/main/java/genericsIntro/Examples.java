package genericsIntro;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



public class Examples {

    public static void main(String[] args) {

        System.out.println("=== 1. Generic class ===");
        Box<String> stringBox = new Box<>("Hello");  //aici T devine String,deci clasa se comporta ca si cum as avea: private String value;
        Box<Integer> intBox = new Box<>(123);       //aici T devine integer,deci se comporta ca si cum as avea: private Integer value;
        //e util ca in loc sa faci clase separate: StringBox,IntegerBox,DoubleBox fac una singura: Box<T>
        //si o refolosesc cu ce tip vreau

        System.out.println("String box: " + stringBox.getValue());
        System.out.println("Integer box: " + intBox.getValue());


        System.out.println("\n=== 2. Generic method ===");
        Integer[] numbers = {1, 2, 3, 4}; // prima data T devine Integer
        String[] words = {"Java", "Generics", "Demo"};  //a doua oara devine String
        //deci aceeasi metoda merge pt mai multe tipuri
        printArray(numbers);
        printArray(words);

        System.out.println("\n=== 3. Bounded type parameter ===");
        System.out.println("Sum of numbers: " + addNumbers(10, 20));  //merge cu Integer
        System.out.println("Sum of decimals: " + addNumbers(5.5, 4.5)); //merge cu Double
        //dar nu ar merge cu addNumbers("Ana","Maria")

        System.out.println("\n=== 4. Wildcards ===");   //aceeasi met poate calcula suma pt lista de Integer si lista de Double
        List<Integer> intList = Arrays.asList(1, 2, 3);
        List<Double> doubleList = Arrays.asList(1.5, 2.5, 3.5);

        System.out.println("Total of intList: " + sumList(intList));
        System.out.println("Total of doubleList: " + sumList(doubleList));

        System.out.println("\n=== 5. ? extends example ===");
        List<Integer> sourceNumbers = Arrays.asList(10, 20, 30);
        printNumbers(sourceNumbers);


        System.out.println("\n=== 6. ? super example ===");
        List<Number> destination = new ArrayList<>();
        addIntegers(destination);
        System.out.println("Destination after addIntegers: " + destination);






        System.out.println("\nex tema:\n");

        System.out.println("\nex1:\n");

        //Box de String
        MyBox<String> box1=new MyBox<>("Hello");
        System.out.println(box1.getValue());

        box1.setValue("World");
        System.out.println(box1.getValue());

        //Box de Integer
        MyBox<Integer>box2=new MyBox<>(100);
        System.out.println(box2.getValue());

        box2.setValue(200);
        System.out.println(box2.getValue());


        System.out.println("\nex2:\n");
        MyBox.printTwice("Ana");
        MyBox.printTwice(10);

        System.out.println("\nex3:\n");
        System.out.println(MyBox.max(10,20));
        System.out.println(MyBox.max("Ana","Ion"));

        System.out.println("\nex4:\n");
        List<String>names=new ArrayList<>();
        names.add("Ana");
        names.add("Ion");
        names.add("Maria");
        System.out.println(MyBox.countElements(names));

        System.out.println("\nex5:\n");

        List<Integer> list1=new ArrayList<>();
        list1.add(1);
        list1.add(2);

        List<Integer>list2=new ArrayList<>();
        MyBox.copy(list1,list2);

        System.out.println(list2);


        System.out.println("\nex6:\n");

        MyStack<Integer> stack=new MyStack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println(stack.peek());//3
        System.out.println(stack.pop());//3
        System.out.println(stack.pop()); //2

        System.out.println(stack.peek());//1

        System.out.println(stack.isEmpty()); // false



    }

    // 1. Generic class
    static class Box<T>   //T este un nume generic, nu este un tip real precum String sau Integer
    {                   //T inseamna tipul va fi ales cand creez obiectul
        private T value;

        public Box(T value) {
            this.value = value;
        }

        public T getValue() {
            return value;
        }

        public void setValue(T value) {
            this.value = value;
        }
    }

    // 2. Generic method
    public static <T> void printArray(T[] array)    //<T> inainte de void: metoda foloseste un tip generic T
    {                                              //T[] array : array de orice tip
        for (T item : array) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    // 3. Bounded type parameter

    //<T extends Number> inseamna ca T poate fi doar Number sau o clasa copil din Number
    //ex acceptate: Integer,Double,Float,Long  si neacceptate: Sring,Dog,Student
    //am nevoie de extends Number pt ca metoda face: a.doubleValue()
    //met doubleValue() exista la clase numerice,nu la orice obiect
    //deci Java trb sa fie sigur ca T e un tip numeric
    public static <T extends Number> double addNumbers(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }

    // 4. Wildcard: accepts a list of any subclass of Number

    // '?' inseamna orice tip , iar '? extends Number' inseamna orice tip care e Number sau copil din Number
    //deci met accepta: List<Integer>  List<Double>   List<Float>
    public static double sumList(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    //-ex 4 si 5 au aceeasi idee(? extends Number) dar fac lucruri diferite: 4-calculeaza si 5-afiseaza

    // 5. ? extends = good for reading pt ca poti lua elem din lista Number n=list.get(0);
    //dar in general nu poti adauga sigur elemente in ea(ex:list.add(10)) pt ca met nu stie daca lista reala este List,Integer> sau List<Double>

    //primesc o lista de numere,dar nu stiu exact daca e List<Integer> sau List<Double>
    //pot sa citesc elemenetele ca Number, de aceea e ok for..
    public static void printNumbers(List<? extends Number> list) {
        //Number n = list.get(0);   // ✔ poți lua element
        //System.out.println("Primul element: " + n);   daca o las pun jos x,in loc de n

        for (Number n : list) {
            System.out.println(n);

        }
    }

    // 6. ? super = good for writing

    //'? super Integer' inseamna o lista care poate primi Integer sau parintele lui Integer
    //nu e permis List<double> pt ca Double NU e parinte pt Integer,ci sunt "frati", nu parinte-copil
    //poate fi: List<Integer>  List<Number>   List<Object>
    //ierarhia:  Object
    //             ↑
    //           Number
    //             ↑
    //           Integer
    //dar nu poti citi sigur,daca faci: Object x = list.get(0); doar Object e sigur
    public static void addIntegers(List<? super Integer> list) {
        list.add(100);
        list.add(200);
        list.add(300);
    }
}

//!!diferenta intre extends si super
//? extends Number  -> bun când citești,nu poti adauga
//? super Integer   -> bun când adaugi/scrii Integer,cand citesc->doar Object sigur

//ex:
//extends:
//List<? extends Number> list = Arrays.asList(1, 2, 3);
//
//Number n = list.get(0);  // ✔ merge
//// list.add(10); ❌ NU merge

//super:
//List<? super Integer> list = new ArrayList<Number>();
//
//list.add(10);  // ✔ merge
//
//Object x = list.get(0);  // doar Object ✔


//// exercitii:
//1. Create a generic class that contains:
//     - private field of type T
//     - constructor
//     - getValue() and setValue()
//and test it at the end
//
//2. Create generic method printTwice(T value) and test it
//
//3. Create a method that introduces bounded types: public static <T extends Comparable<T>> T max(T a, T b)
//Test with Integer and String
//
//4. Create a method countElements that takes in as a parameter a list of generic elements
// and returns the total nr of elements inside that array
//
//5. Copy lists: fix this method:
//public static void copy(List<?> src, List<?> dest) {
//    for (Object o : src) {
//        dest.add(o);   // ❌ error
//    }
//}
//
//6. Create a generic Stack implementation
//  methods: push(T item), pop(), peek(), isEmpty()
//
//
//
//

