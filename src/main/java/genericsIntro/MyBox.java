package genericsIntro;
import java.util.List;

//1. Create a generic class that contains:
//     - private field of type T
//     - constructor
//     - getValue() and setValue()
//and test it at the end


public class MyBox<T> //T=tip generic; nu stim daca va fi String,Integer,se decide la creare
{
    private T value;

    public MyBox(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }


//2. Create generic method printTwice(T value) and test it

    public static <T> void printTwice(T value)   //aici T value e un sg elem nu mai e un array(T[])=mai multe elem sau List<T>(colectie) ca sa mearga cu for
    {                                           //sau puteam si: for(int i=0;i<2;i++) System.out.println(value);
        System.out.println(value);
        System.out.println(value);

    }

//3. Create a method that introduces bounded types: public static <T extends Comparable<T>> T max(T a, T b)
//Test with Integer and String

    //neaparat Comparable<T> ca trb sa specific cu ce tip compari
    //<T extends Comparable<T>> inseamna ca T trb sa stie sa se compare cu alt T
    //met merge pe Integer,Double,String
    public static<T extends Comparable<T>> T max(T a,T b)
      {
         if(a.compareTo(b)>0)
             return a;
         else
             return b;
      }


    //4. Create a method countElements that takes in as a parameter a list of generic elements
// and returns the total nr of elements inside that array

    public static<T> int  countElements(List<T> list)
    {
       return list.size();  //returneaza cate elem sunt in lista
    }


    /*public static <T> int countElements(List<T> list) {
        int count = 0;

        for(T item : list) {
            count++;
        }

        return count;
    }*/   //face acelasi lucru manual


    //5. Copy lists: fix this method:
    //public static void copy(List<?> src, List<?> dest) {
//    for (Object o : src) {
//        dest.add(o);   // ❌ error
//    }
//}

public static<T> void copy(List<T> src, List<T> dest)
{
    //List<?> dest: lista de tip necunoscut si problema e : java spune 'nu stiu ce tip este in lista->nu pot permite add()'
    //poate fi List<String>, <Integer>, <Double> daca fac list.add("Ana") si lista reala era List<Integer> va da err
    for (T item : src) {
        dest.add(item);      //<T> de tip generic; ambele liste sunt de acelasi tip, acum java stie sigur daca src are Integer->si dest are Integer
    }
}


}


