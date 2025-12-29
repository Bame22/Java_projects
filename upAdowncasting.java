//this is basically type casting
class a
{
    void show1()
    {
        System.out.println("show1");
    }
}
class b extends a {
    void show2()
    {
        System.out.println("show2");
    }
}

public class upAdowncasting {
    public static void main(String[] args) {
        a x =(a) new b();       //object a is referenced to b this is upcasting bcoz b to A
        x.show1();
        b z = (b)x;
        z.show2();



    }
    
}
