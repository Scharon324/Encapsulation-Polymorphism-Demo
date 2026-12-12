public class DepartmentPrivate
{
    private EmployeePrivate emp1;
    private ManagerPrivate man1;
    private DirectorPrivate dir1;
    
    public DepartmentPrivate()
    {
       emp1=new EmployeePrivate();
       man1=new ManagerPrivate();
       //dir1=new DirectorPrivate();
    }
    
    public void setEmp1(EmployeePrivate e)
    {
        emp1=e;
    }
    
    public EmployeePrivate getEmp1()
    {
        return emp1;
    } 
    
    public void setMan1(ManagerPrivate m)
    {
        man1=m;
    }
    
    public ManagerPrivate getMan1()
    {
        return man1;
    }
    
    public void setDir1(DirectorPrivate d)
    {
        dir1=d;
    }
    
    public DirectorPrivate getDir1()
    {
        return dir1;
    }            
}
