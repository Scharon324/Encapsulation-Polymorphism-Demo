public class UseEmployeePrivate2
{
    public static void main(String[] args)
    {
        EmployeePrivate2.setDepartment("Marketing");
        EmployeePrivate2 emp1=new EmployeePrivate2();
        EmployeePrivate2 emp2=new EmployeePrivate2();
        EmployeePrivate2 emp3=new EmployeePrivate2("Henry Walker",25,20000f);
        
        emp1.setName("John Smith");
        emp1.setAge(24);
        emp1.setSalary(18000f);
        //emp1.setDepartment("Sales");
        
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
