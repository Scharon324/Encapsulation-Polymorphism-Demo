public class DepartmentPrivateArray
{
    private EmployeePrivate[] employees;
    private ManagerPrivate[] managers;
    private DirectorPrivate[] directors;
    
    private int empCount;
    private int manCount;
    private int dirCount;
    
    public DepartmentPrivateArray()
    {
        employees=new EmployeePrivate[100];
        managers=new ManagerPrivate[20];
        directors=new DirectorPrivate[5];
        
        empCount=0;
        manCount=0;
        dirCount=0;
    }
    
    public void addEmployee(EmployeePrivate e)
    {
        employees[empCount]=e;
        empCount++;
    }
        
    public void addManager(ManagerPrivate m)
    {
        managers[manCount]=m;
        manCount++;
    }        
     
    public void addDirector(DirectorPrivate d)
    {
        directors[dirCount]=d;
        dirCount++;
    }
    
    public void showStaff()
    {
        for(int i=0;i<empCount;i++)
        {
            employees[i].show();
            System.out.println();
        }
        
        for(int i=0;i<manCount;i++)
        {
            managers[i].show();
            System.out.println();
        }
        
        for(int i=0;i<dirCount;i++)
        {
            directors[i].show();
            System.out.println();
        }        
    }
    
    public EmployeePrivate findEmployee(String n)
    {
        for(int i=0;i<empCount;i++)
        {
            if(employees[i].getName().equalsIgnoreCase(n))
                return employees[i];
        }
        return null;
    }
        
    public ManagerPrivate findManager(String n)
    {
        for(int i=0;i<manCount;i++)
        {
            if(managers[i].getName().equalsIgnoreCase(n))
                return managers[i];
        }
        return null;
    } 
    
    public DirectorPrivate findDirector(String n)
    {
        for(int i=0;i<dirCount;i++)
        {
            if(directors[i].getName().equalsIgnoreCase(n))
                return directors[i];
        }
        return null;
    } 
    
    public void increaseStaffMemberSalary(String n,int p)
    {
        EmployeePrivate e;
        ManagerPrivate m;
        DirectorPrivate d;
        
        if((e=findEmployee(n))!=null)
            e.increaseSalary(p);
        else if((m=findManager(n))!=null)
            m.increaseSalary(p);
        else if((d=findDirector(n))!=null)
            d.increaseSalary(p);            
    }
    
    public void increaseStaffMemberBonus(String n,int p)
    {
        ManagerPrivate m;
        DirectorPrivate d;
        
        if((m=findManager(n))!=null)
            m.increaseBonus(p);
        else if((d=findDirector(n))!=null)
            d.increaseBonus(p);            
    }    
    
    public void showStaffMember(String n)
    {
        EmployeePrivate e;
        ManagerPrivate m;
        DirectorPrivate d;
        
        if((e=findEmployee(n))!=null)
            e.show();
        else if((m=findManager(n))!=null)
            m.show();
        else if((d=findDirector(n))!=null)
            d.show();          
    }
}
