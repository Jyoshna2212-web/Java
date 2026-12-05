class TestBoolean{
public static void main(String[] args){
 
System.out.println(args[5].charAt(2));
System.out.println(args[1].concat("Sugreeva"));
System.out.println("Arjuna".concat("Sugreeva"));
System.out.println(args[1].compareTo("Krishna"));
System.out.println(args[3].compareToIgnoreCase("Vibhishana"));
System.out.println(args[1].endsWith("na"));
System.out.println(args[1].startsWith("R"));
System.out.println(args[1].intern());
if(args[1].startsWith("BE")){
System.out.println("Eng");
}
else{
System.out.println("CSA");
}
String name = "Ram";
String name1 = "Seetha";

System.out.println(name == name1);

}
}