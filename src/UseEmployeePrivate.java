public class UseEmployeePrivate
{
    public static void main(String[] args)
    {
        EmployeePrivate emp1=new EmployeePrivate();
        EmployeePrivate emp2=new EmployeePrivate();
        EmployeePrivate emp3=new EmployeePrivate("Henry Walker",25,20000f);
        
        emp1.setName("John Smith");
        emp1.setAge(15);
        emp1.setSalary(18000f);
        
        emp2.init("Mary Evans",20,24000f);
        
        //System.out.println(emp1.name+"\n"+emp1.age+"\n"+emp1.salary);
        emp1.show();
        System.out.println();
        emp2.show();
        System.out.println();
        emp3.show();
        System.out.println(); 
        emp3.increaseSalary(10);
        emp3.show();
        System.out.println();         
    }
}
