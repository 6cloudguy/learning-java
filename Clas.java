class Student{
    String name;
    int age;
    int id;

    Student(){
        this.name="ammo";
        this.age=-1;
        this.id=-1;
    }
    Student(String name,int age,int id){
        this.name=name;
        this.id=id;
        this.age=age;
    }

    void w(){
        System.out.println("Student '"+name+"' is writing");
    }

    void dtls(){
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
        System.out.println("Id : "+id);
    }
}
public class Clas{
    public static void main(String as[]){
        Student s1=new Student();
        Student s2=new Student("Pranav",20,101);

        s1.w();
        s2.w();

        s1.dtls();
        s2.dtls();
    }
}