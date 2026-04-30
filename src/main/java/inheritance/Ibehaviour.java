package inheritance;

public interface Ibehaviour {
    // definim o INTERFATA numită Ibehaviour
    //cand implementezi interfata, metoda trebuie sa fie public in clasa concreta

// o interfata este un "contract"
// ea spune ce metode trebuie sa existe
// dar NU spune cum sunt implementate
// clasele care folosesc aceasta interfata trebuie sa implementeze metodele ei
    public void breath();

// metoda declarata in interfata
// NU are implementare
// doar semnatura metodei
// orice clasa care implementeaza interfata Ibehaviour
// trebuie sa defineasca metoda breath()
}
