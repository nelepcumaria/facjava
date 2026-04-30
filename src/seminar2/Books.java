package seminar2;

public class Books {
//1)atributele(deocamdata public,dupa le facem private pt incapsulare)
//4) cand ajung la cerinta cu principiul incapsularii: pun private la atribute si creez getter si setter
    private String titlu;
     private String autor;

    private int nrPagini;

//2)constructor gol
    public Books(){}

//3)constructor cu parametrii
    public Books(String titlu,String autor, int nrPagini)

    {
        this.titlu = titlu;
        this.autor = autor;
        this.nrPagini = nrPagini;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getNrPagini() {
        return nrPagini;
    }

    public void setNrPagini(int nrPagini) {
        this.nrPagini = nrPagini;
    }

    @Override
    public String toString()  //aceasta metoda vine din clasa Object,o generezi automat
    {                         //o folosesc ca sa vad continutul unui obiect,altfel as vedea doar adresa obiectului
        return "Books{" +
                "titlu='" + titlu + '\'' +
                ", autor='" + autor + '\'' +
                ", nrPagini=" + nrPagini +
                '}';
    }
}






