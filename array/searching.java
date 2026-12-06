package array;

class search{
    void dhund(int x){
        int arr [] = {2,4,53,2,34,35,6421};

        boolean found = false;

        for(int i = 0 ; i<arr.length; i++){
            if(arr[i] == x){
                System.out.println(i);
                found = true;
                break;
            }
        }
        if(found!=true){
            System.out.println("Not in the arraty");

        }
    }
}

public class searching {
    public static void main(String[] args) {
        search sc = new search();
        sc.dhund(53);
    }
}
