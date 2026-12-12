public class UseDepartment
{
    public static void main(String[] args)
    {
        Department dep1=new Department(); 
        
        dep1.emp1.setName("John Smith");
        dep1.emp1.setAge(24);
        dep1.emp1.setSalary(18000f);
        
        dep1.man1.init("Mark Dixon",35,42000f,21000f);
        
        dep1.dir1=new DirectorPrivate("Edward King",55,200000f,100000f,"KING333");
        
        dep1.emp1.show();
        System.out.println();
        dep1.man1.show();
        System.out.println();
        dep1.dir1.show();
        System.out.println();
        dep1.dir1.increaseSalary(10);
        dep1.dir1.increaseBonus(10);
        dep1.dir1.show();
        System.out.println();
    }
}
