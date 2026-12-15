public class UseManager
{
    public static void main(String[] args)
    {
        Manager man1=new Manager();
        Manager man2=new Manager();
        Manager man3=new Manager("Bob Foster",44,40000f,20000f);
        
        man1.name="Mark Dixon";
        man1.age=35;
        man1.salary=42000;
        man1.bonus=21000f;
        
        man2.init("Alice Jones",42,45000f,23000f);
        
        man1.show();
        System.out.println();
        man2.show();
        System.out.println();
        man3.show();
        System.out.println();
        man3.increaseSalary(10);
        man3.increaseBonus(10);
        man3.show();
        System.out.println();           
    }
}
