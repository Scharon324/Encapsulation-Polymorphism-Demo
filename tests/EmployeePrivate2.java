public class EmployeePrivate2
{
    private static String department;
    private String name;
    private int age;
    private float salary;
    
    public EmployeePrivate2()
    {
        
    }
    
    public EmployeePrivate2(String n,int a,float s)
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
    
    public static void setDepartment(String d)
    {
        department=d;
    }
    
    public static String getDepartment()
    {
        return department;
    }    
    
    public void setName(String n)
    {
        name=n;
    }
    
    public String getName()
    {
        return name;
    }    
    
    public void setAge(int a)
    {
        if(a<18||a>65)
        {
            System.out.println("Illegal age");
            return;
        }
        age=a;
    }
    
    public int getAge()
    {
        return age;
    }        
    
    public void setSalary(float s)
    {
        salary=s;
    }
    
    public float getSalary()
    {
        return salary;
    }        
    
    public void show()
    {
        System.out.println(department+"\n"+name+"\n"+age+"\n"+salary);
    }
    
    public void increaseSalary(int p)
    {
        salary=salary*(100+p)/100;
    }
    
    public void increaseBonus(int p)
    {
        
    }    
    
    public static void main(String[] args)
    {
        department="Marketing";
        EmployeePrivate2 emp1=new EmployeePrivate2();
        EmployeePrivate2 emp2=new EmployeePrivate2();
        EmployeePrivate2 emp3=new EmployeePrivate2("Henry Walker",25,20000f);
        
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
