import java.util.Objects;

public class Student implements Comparable<Student>  //Student stie sa se compare cu alt Student
{
    public String name;

    public int grade;

    public Student(){};

    public Student(String name,int grade)
    {
        this.name=name;
        this.grade=grade;
    }

    //verifica daca 2 obiecte sunt egale
    @Override
    public boolean equals(Object o)
    {
        if(this==o) return true;   //daca e acelasi obiect in memorie
        if (!(o instanceof Student)) return false; //daca nu e Student->false
        Student s=(Student)o; //conversie
        return grade == s.grade && Objects.equals(name, s.name);  //2 studenti sunt egali daca au acelasi nume si au aceeasi nota
    }

    //creeaza "cod unic" pt obiect; e necesar pt colectii  ca HashSet si HashMap
    @Override
    public int hashCode() {
        return Objects.hash(name, grade);
    }
//am nevoie de ele in set: ca sa nu imi apara duplicate si map : cheia trb sa stie cand e egale cu alta; ce hash are
//si cand compar obiecte: s1.equals(s2)

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grade=" + grade +
                '}';
    }

    //compara dupa nume:  ex: this.name = "Ana" si other.name = "Ion"
    // rezultat negativ->Ana vine inainte    pozitiv->vine dupa     0->sunt egale
    @Override
    public int compareTo(Student other) {
        return this.name.compareTo(other.name);
    }
}
