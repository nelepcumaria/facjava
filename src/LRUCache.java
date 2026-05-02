import java.util.LinkedHashMap;
import java.util.Map;

//asta inseamna ca LRUCache este un LinkedHashMap cu logica speciala
//LinkedHashMap pt ca pastreaza ordinea elementelor fata de HashMap care nu o face
public class LRUCache<K,V> extends LinkedHashMap<K,V>
{
        int capacity;
        public LRUCache(int capacity)
        {
            super(capacity,0.75f,true);    //0.75 factor de incarcare: mereu e atat si f: float; java are nev de f ca sa stie ca e nr de tip float

            //true=ordonare dupa acces,nu dupa inserare
            //false(normal): [A,B,C] nu se schimba cand accesezi
            //true(la mine): catch.get("A) devine [B,C,A]

            //capacity: cate elem max am voie(dimens initiala)


            this.capacity=capacity;
        }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size()>capacity;
    }

    //de fiecare data cand adaug un elem: put(...), Java intreaba: "trb sa adaug ceva"
    //daca: size()>capacity returneaza true->sterge cel mai vechi
}


//rezumat: LinkedHashMap + accessOrder=true
//            +
//         removeEldestEntry
//            =
//         LRU Cache


//LRU Cache: păstrează ultimele elemente folosite si șterge automat pe cele vechi
//👉 se face cu:LinkedHashMap
//👉 cheia: accessOrder = true
//👉 și metoda: removeEldestEntry

