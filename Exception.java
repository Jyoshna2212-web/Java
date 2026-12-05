class Exception{
public static void main(String[] args){
int a = 20/3;
try{
System.out.println(a);
}
catch(ArithmeticException e){
System.out.println("Division by zero is not supported");
}
finally{
System.out.println("Code Executed Successfully");
}
}
}
