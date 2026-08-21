public class Main {
    public static void main(String[] args){
        Student s1 = new Student();
        System.out.println(s1.getId());
        System.out.println(s1.getName());

        Student s2 = new Student();
        s2.setId(2130);
        s2.setName("Muhammad");
        System.out.println(s2.getId());
        System.out.println(s2.getName());
    }
}
