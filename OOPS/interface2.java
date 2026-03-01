interface ATM 
{
    void deposit();
    void withdraw();
    void Welcome();
}
interface Cname 
{
    void Customername();
}
interface Loc 
{
    void Adderess();
}
class SBI implements ATM,Cname,Loc 
{
    public void Customername() 
    {
        System.out.println("Customer NAme is Hira: ");
    }
    public void Adderess()
    {
        System.out.println("Add:- Sonamnitol,Bajpatti,Stamarhi,Bihar");
    }
    public void Welcome() {
        System.out.println("Welcome to SBI ATM!");
    }
    public void deposit() {
        System.out.println("Depositing money in SBI account.");
    }
    
    public void withdraw() {
        System.out.println("Withdrawing money from SBI account.");
    }

}
class HDFC implements ATM,Cname,Loc 
{
    public void Customername() 
    {
        System.out.println("cUSTOMER NAME IS Aryan: ");
    }
     public void Adderess()
    {
        System.out.println("Add:- Bachopatti Narha,Bajpatti,Stamarhi,Bihar");
    }
    public void Welcome()
    {
        System.out.println("Welcome to HDFC ATM!");
    }
    public void deposit() {
        System.out.println("Depositing money in HDFC account.");
    }
    
    public void withdraw() {
        System.out.println("Withdrawing money from HDFC account.");
    }
}
class IPPS implements ATM,Loc 
{
    public  void Welcome() {
        System.out.println("Welcome to IPPS ATM!");
    }
    public void deposit() {
        System.out.println("Depositing money in IPPS account.");
    }
    
    public void withdraw() {
        System.out.println("Withdrawing money from IPPS account.");
    }
     public void Adderess()
    {
        System.out.println("Add:-Stamarhi,Bihar");
    }

}




public class interface2 {
    public static void main(String[] args) {
        SBI sbi = new SBI();
        System.out.println("----------------------");
        sbi.Welcome();
        sbi.Customername();
        sbi.deposit();
        sbi.withdraw();
        sbi.Adderess();
        System.out.println("----------------------\n");

        
        HDFC hdfc = new HDFC();
        
        hdfc.Welcome();
        hdfc.Customername();
        hdfc.deposit();
        hdfc.withdraw();
        hdfc.Adderess();
        System.out.println("----------------------\n");

        
        IPPS ipps = new IPPS();
        ipps.Welcome();
        ipps.deposit();
        ipps.withdraw();
        ipps.Adderess();
    }
}
