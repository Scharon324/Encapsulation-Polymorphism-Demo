public class DirectorPrivate extends ManagerPrivate
{
    private String carReg;
    
    public DirectorPrivate(){}
    
    public DirectorPrivate(String n,int a,float s,float b,String c)
    {
        super(n,a,s,b);
        carReg=c;        
    }
    
    public void init(String n,int a,float s,float b,String c)
    {
        super.init(n,a,s,b);
        carReg=c;
    }
    
    public void setCarReg(String c)
    {
        carReg=c;
    }
    
    public String getCarReg()
    {
        return carReg;
    }
    
    public void show()
    {
        super.show();
        System.out.println(carReg);
    }
    
    public static void main(String[] args)
    {
        DirectorPrivate dir1=new DirectorPrivate();
        DirectorPrivate dir2=new DirectorPrivate();
        DirectorPrivate dir3=new DirectorPrivate("Edward King",55,200000f,100000f,"KING333");
        
        dir1.setName("David Rose");
        dir1.setAge(52);
        dir1.setSalary(180000f);
        dir1.setBonus(90000f);
        dir1.carReg="ROSE111";
        
        dir2.init("Rachel Stone",51,150000f,75000f,"STONE222");
        
        dir1.show();
        System.out.println();
        dir2.show();
        System.out.println(); 
        dir3.show();
        System.out.println(); 
        dir3.increaseSalary(10);
        dir3.increaseBonus(10);
        dir3.show();
        System.out.println();          
        
    }
}
