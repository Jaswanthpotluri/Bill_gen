import java.util.Scanner;
 class Mainmenu {

     Scanner sc=new Scanner(System.in);
    public  void start(){
        System.out.println("welcom");
        System.out.println("Enter you item name");
        String item=sc.nextLine();
        System.out.println("enter the value of item");
        int val=sc.nextInt();
        System.out.println("press 1 for medical,2 for food,3 for service,4 clothing");
        int choice=sc.nextInt();
        print mm=new print();
        mm.check(val,choice,item);


    }
    
}
