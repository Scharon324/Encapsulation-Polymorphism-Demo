public class UseDepartmentPrivatePolymorphism
{
    public static void main(String[] args)
    {
        DepartmentPrivatePolymorphism dep1=new DepartmentPrivatePolymorphism();
        
        dep1.addStaffMember(new EmployeePrivate("John Smith",24,18000f));
        dep1.addStaffMember(new ManagerPrivate("Mark Dixon",35,42000f,21000f));
        dep1.addStaffMember(new DirectorPrivate("Edward King",55,200000f,100000f,"KING333"));
        
        dep1.showStaff();
        dep1.increaseStaffMemberSalary("Edward King",10);
        dep1.increaseStaffMemberBonus("Edward King",10);
        DirectorPrivate d=(DirectorPrivate)dep1.findStaffMember("Edward King");
        d.setCarReg("KING33333");
        dep1.showStaffMember("Edward King");
    }
}
