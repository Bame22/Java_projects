interface Water
{
 void swim();   
}
interface Land
{
    void walk();

}
class Amphibian implements Water,Land
{
   @Override //annotation
   public void swim()
    {
        System.out.println("It can swim");
    }
    @Override
    public void walk()
    {
        System.out.println("It can walk");
    }
}
public class interfaceAimplement {
    public static void main(String[] args) {
        Amphibian frog = new Amphibian();
        frog.walk();
        frog.swim();
    }
}
//it is used to solve diamond problem and for multiple inheritance(2parents)
//https://www.youtube.com/watch?v=AG_7wWFBquQ