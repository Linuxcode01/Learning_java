public class Person {
    private String name;
    private int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void print(){
        System.out.println("Name " + name + "\t Age " + age);
    }

    public String toString(){
        return "Name " + name + "\t Age" + age;
    }
    
    public boolean equals(Object obj){

        if(obj instanceof Person){
            Person p = (Person) obj;
            if(this.age == p.age && name.equals(p.name)) return true;

        }
        return false;
    }

    public static void main(String[] args) {
        Person p1 = new Person("pole", 21);
        p1.print();
        System.out.println(p1.hashCode());
        System.out.println(p1.toString());

        Person p2 = new Person("pole", 21);
        System.out.println(p2);

        System.out.println(p1.equals(p2));


        String cell = "98346375365";
        String cellRegex = "[6-9](1)[0-9](9)";
        System.out.println(cell.matches(cellRegex));
    }
    
}
