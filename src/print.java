public class print {
    public static void check(int val,int choice,String item){
        if(choice<=4 && choice>=1 && val>0){
            process(val,choice,item);
        }
        else{
        System.out.println("invalid input");
        }

    }
    public static void process(int val,int choice,String item){
        if(choice==1){
            medical obj1=new medical();
            obj1.cal(val, item);
        }
        if(choice==2){
            food obj2=new food();
            obj2.cal(val, item);

        }
        if(choice==3){
            service obj3=new service();
            obj3.cal(val, item);

        }
        if(choice==4){
            clothing obj4=new clothing();
            obj4.cal(val, item);

        }
    }
    
}
