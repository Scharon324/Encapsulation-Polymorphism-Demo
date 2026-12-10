public class UseDepartmentPrivateArray
{
    public static void main(String[] args)
    {
        DepartmentPrivateArray dep1=new DepartmentPrivateArray();
        
        dep1.addEmployee(new EmployeePrivate("John Smith",24,18000f));
        dep1.addManager(new ManagerPrivate("Fred Foster",35,42000f,21000f));
        dep1.addDirector(new DirectorPrivate("Edward King",55,200000f,100000f,"KING333"));
        
        dep1.showStaff();
        dep1.increaseStaffMemberSalary("Edward King",10);
        dep1.increaseStaffMemberBonus("Edward King",10);
        dep1.showStaffMember("Edward King");
    }
}
