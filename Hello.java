class Fam
{
  int id=101;
  String name="deepak";
}
class Hello
{
 public static void main(String args[]){
    Fam f=new Fam();
    Display.dis(f);
    
    
    
 }
}
class Display
{
  static void dis(Fam f){
	System.out.println(f.id);
    System.out.println(f.name);
}
}



