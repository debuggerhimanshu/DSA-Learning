package array;

public class traversingMulDim {
    public static void main(String[] args) {
        
        int mulDimArr[][] = {{2,23,2},{123,4234,3},{2,3353,35,3}};

        for(int i = 0; i <mulDimArr.length; i++){
            for(int j = 0; j< mulDimArr[i].length; j++){
                System.out.print(mulDimArr[i][j]);
            }

        }
    }
}
