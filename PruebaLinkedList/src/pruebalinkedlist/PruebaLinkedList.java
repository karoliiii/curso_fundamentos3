package pruebalinkedlist;
class Student {
    String name;
    int score;
    Student next;
    public Student (String name, int score){
        this.name = name;
        this.score = score;
        this.next = null;
    }
}//Close Student

class LnkdLst{
    Student head;
    public LnkdLst() //Constructor
    {
        this.head = null;
    }
    //Agrega un nuevo estudiante al final de la lista
    public void add(String name, int score) {
        Student newStudent = new Student (name, score);
        if (head == null) {
            head = newStudent;
            return;            
        }
       Student current = head;
       while (current.next !=null){
           current = current.next;
       }
       current.next = newStudent;
    }
}//Close LnkdLst

public class PruebaLinkedList {
    public static void main(String[] args) {
        LnkdLst lista = new LnkdLst ();
        lista.add("Linus", 70);
        lista.add("Ada", 95);
        lista.add("Paul", 68);
       
    }//Close main
}//Close PruebaLinkedList
