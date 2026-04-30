package genericsIntro;
import java.util.ArrayList;


//6. Create a generic Stack implementation
//  methods: push(T item), pop(), peek(), isEmpty()

//Stack=structura de tip: LIFO=Last In First Out(ultima pusa->prima scoasa)
//ex: push(1); push(2); push(3) =>Stack:[1,2,3], top=3
//pop(): scoate 3=>[1,2]

//folosim ArrayList<T> ca suport intern

public class MyStack<T>
{
    //lista in care tinem elementele
    private ArrayList<T> list=new ArrayList<>();

    //push=adauga element
    public void push(T item)
    {
        list.add(item); //adauga la final; finalul=top-ul stack-ului
    }

    //pop=scoate ultimul element
    public T pop()
    {
        if(list.isEmpty())
        {
            System.out.println("Stack is empty");
            return null;
        }
        return list.remove(list.size()-1);  //pt ca indexul incepe de la 0
    }

    //peek=vezi ultimul elemnt fara sa il scoti
    public T peek()
    {
        if(list.isEmpty()) {
            return null;
        }
        return list.get(list.size()-1);
    }

    //isEmpty=verifica daca e gol   true->e gol
    public boolean isEmpty()
    {
        return list.isEmpty();
    }


}


  /*  CE TREBUIE SĂ REȚII

👉 Stack = LIFO
        👉 push → adaugă
        👉 pop → scoate
        👉 peek → vezi
        👉 isEmpty → verifică*/