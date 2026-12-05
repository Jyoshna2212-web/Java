public class Reverse {
    public static void main(String[] args){
        int a = Integer.parseInt(System.console().readLine());
        int b;
        int c;
        c = a%10;
        a = a/10;
        b = a%10;
        a = a/10;
        
    
        
        System.out.println(c+""+b+""+a);
    }
}
