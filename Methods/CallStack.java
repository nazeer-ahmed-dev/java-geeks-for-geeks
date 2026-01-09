

public class CallStack {


    public static void D(){
        float d = 12.5f; 
        System.out.println("Inside D");
    }
    public static void C(){
        double c = 45.5;
        System.out.println("Inside C");
        
    }
    public static void B(){
        int b = 25;
        C();
        System.out.println("Inside B");
    }

    public static void A(){
        int a = 10;
        B();
        System.out.println("Inside A");
    }
    public static void main(String[] args) {
        A();
        D();
    }
}