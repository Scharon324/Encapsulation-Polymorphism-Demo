public class ManagerPrivate extends EmployeePrivate
{
    private float bonus;
    
    public ManagerPrivate(){}
    
    public ManagerPrivate(String n,int a,float s,float b)
    {
        super(n,a,s);
        bonus=b;
    }    
    
    public void init(String n,int a,float s,float b)
    {
        super.init(n,a,s);
        bonus=b;
    }

    public void setBonus(float b)
    {
        bonus=b;
    }
    
    public float getBonus()
    {
        return bonus;
    }
    
    public void show()
    {
        super.show();
        System.out.println(bonus);
    }
        
     public void increaseBonus(int p)
    {
        bonus=bonus*(100+p)/100;
    }       
    
    public static void main(String[] args)
    {
        ManagerPrivate man1=new ManagerPrivate();
        ManagerPrivate man2=new ManagerPrivate();
        ManagerPrivate man3=new ManagerPrivate("Bob Foster",45,40000f,20000f);
        
        man1.setName("Mark Dixon");
        man1.setAge(35);
        man1.setSalary(42000);
        man1.bonus=21000f;
        
        man2.init("Alice Jones",42,45000f,23000f);
        
        man1.show();
        System.out.println();
        man2.show();
        System.out.println();
        man3.show();
        System.out.println();
        man3.increaseSalary(10);
        man3.increaseBonus(10);
        man3.show();
        System.out.println();          
    }
}
