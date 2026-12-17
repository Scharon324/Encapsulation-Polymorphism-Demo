public class Employee
{
    public String name;
    public int age;
    public float salary;
    
    public Employee()
    {
        
    }
    
    public Employee(String n,int a,float s)
    {
        //name=n;
        //age=a;
        //salary=s; 
        init(n,a,s);
    }
    
    public void init(String n,int a,float s)
    {
        name=n;
        age=a;
        salary=s;
    }
    
    public void show()
    {
        System.out.println(name+"\n"+age+"\n"+salary);
    }
    
    public void increaseSalary(int p)
    {
        salary=salary*(100+p)/100;
    } 
    
    public static void main(String[] args)
    {
        Employee emp1=new Employee();
        Employee emp2=new Employee();
        Employee emp3=new Employee("Henry Walker",25,20000f);
        
        emp1.name="John Smith";
        emp1.age=24;
        emp1.salary=18000f;
        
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
