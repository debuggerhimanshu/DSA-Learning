package Day3;
class newLove{
    
}
public class passByValue {
    static void reference(int a) {
        a *= 100;
        System.out.println(a);
    }
    public static void main(String[] args) {
        newLove nl = new newLove();
        int a = 8;
        reference(a);
        System.out.println(a);

        

        
    }
}
