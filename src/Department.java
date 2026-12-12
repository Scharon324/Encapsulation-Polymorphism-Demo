public class Department
{
    public EmployeePrivate emp1;
    public ManagerPrivate man1;
    public DirectorPrivate dir1;
    
    public Department()
    {
       emp1=new EmployeePrivate();
       man1=new ManagerPrivate();
       dir1=new DirectorPrivate();
    }
}
