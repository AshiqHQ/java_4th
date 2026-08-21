public class Engineer_Main {
    public static void main(String[] args) {
        Engineer e1 = new Engineer();
        System.out.println(e1.getName());
        System.out.println(e1.getSalary());
        System.out.println(e1.toString());

        Engineer e2 = new Engineer();
        e2.setName("Yusuf");
        e2.setSalary(70000);
        System.out.println(e2.getName());
        System.out.println(e2.getSalary());
        System.out.println(e2.toString());
    }
}
