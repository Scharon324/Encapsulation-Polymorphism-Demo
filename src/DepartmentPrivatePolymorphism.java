public class DepartmentPrivatePolymorphism
{
    private EmployeePrivate[] staff;
    private int staffCount;
    
    public DepartmentPrivatePolymorphism()
    {
        staff=new EmployeePrivate[125];
        staffCount=0;
    }
    
    public void addStaffMember(EmployeePrivate e)
    {
        staff[staffCount]=e;
        staffCount++;
    }
    
    public void showStaff()
    {
        for(int i=0;i<staffCount;i++)
        {
            staff[i].show();
            System.out.println();
        }
    }
    
    public EmployeePrivate findStaffMember(String n)
    {
        for(int i=0;i<staffCount;i++)
        {
            if(staff[i].getName().equalsIgnoreCase(n))
                return staff[i];
        }
        return null;
    }
    
    public void increaseStaffMemberSalary(String n,int p)
    {
        EmployeePrivate e;
        
        if((e=findStaffMember(n))!=null)
            e.increaseSalary(p);
    }
    
    public void increaseStaffMemberBonus(String n,int p)
    {
        EmployeePrivate e;
        
        if((e=findStaffMember(n))!=null)
            e.increaseBonus(p);
    }
    
    public void showStaffMember(String n)
    {
        EmployeePrivate e;
        
        if((e=findStaffMember(n))!=null)
        {
            e.show();
            System.out.println();
        }
    }    
    
}
