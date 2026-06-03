abstract class gst{
    public abstract void cal(int val,String item);
}

class medical extends gst{

    public  void cal(int val,String item){
        int total=0;
        total+=val+val*0.08;
        System.out.println("items"+" "+"price");
        System.out.println("------------------");
        System.out.println(item+" "+total);
        
        
    }

}

class food extends gst{

    public  void cal(int val,String item){
        int total=0;
        total+=val+val*0.18;
        System.out.println("items"+" "+"price");
        System.out.println("------------------");
        System.out.println(item+" "+total);
        
        
    }

}

class service extends gst{

    public  void cal(int val,String item){
        int total=0;
        total+=val+val*0.18;
        System.out.println("items"+" "+"price");
        System.out.println("------------------");
        System.out.println(item+" "+total);
        
        
    }

}

class clothing extends gst{

    public  void cal(int val,String item){
        int total=0;
        total+=val+val*0.18;
        System.out.println("items"+" "+"price");
        System.out.println("------------------");
        System.out.println(item+" "+total);
        
        
    }

}



