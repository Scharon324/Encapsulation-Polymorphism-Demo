public class Employee2
{
    public static String department;
    public String name;
    public int age;
    public float salary;
    
    public Employee2()
    {
        
    }
    
    public Employee2(String n,int a,float s)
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
        System.out.println(department+"\n"+name+"\n"+age+"\n"+salary);
    }
    
    public void increaseSalary(int p)
    {
        salary=salary*(100+p)/100;
    } 
    
    public static void main(String[] args)
    {        
        department="Marketing";
        Employee2 emp1=new Employee2();
        Employee2 emp2=new Employee2();
        Employee2 emp3=new Employee2("Henry Walker",25,20000f);
        
        emp1.name="John Smith";
        emp1.age=24;
        emp1.salary=18000f;
        emp1.department="Sales";
        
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
