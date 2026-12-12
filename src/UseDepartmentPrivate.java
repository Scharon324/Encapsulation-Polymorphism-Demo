public class UseDepartmentPrivate
{
    public static void main(String[] args)
    {
        DepartmentPrivate dep1=new DepartmentPrivate();
        
        dep1.getEmp1().setName("John Smith");
        dep1.getEmp1().setAge(24);
        dep1.getEmp1().setSalary(18000f);
        
        dep1.getMan1().init("Mark Dixon",35,42000f,21000f);
        
        dep1.setDir1(new DirectorPrivate("Edward King",55,200000f,100000f,"KING333"));
        
        dep1.getEmp1().show();
        System.out.println();
        dep1.getMan1().show();
        System.out.println();
        dep1.getDir1().show();
        System.out.println();
        dep1.getDir1().increaseSalary(10);
        dep1.getDir1().increaseBonus(10);
        dep1.getDir1().show();
        System.out.println();        
    }
}
