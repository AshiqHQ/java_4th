public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.setId(222311054);
        s.setName("S M Ashiqul Haque");
        System.out.println(s.getId());
        System.out.println(s.getName());
        System.out.println(s.toString());

        Teacher t = new Teacher();
        t.setId(3110);
        t.setName("Md Nour Noby");
        System.out.println(t.getId());
        System.out.println(t.getName());
        System.out.println(t.toString());

        Others o = new Others();
        System.out.println(o.getId());
        System.out.println(o.getName());
        System.out.println(o.toString());
    }
}
