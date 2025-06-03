package sorting;

public class BubbleSort {

    public static void main(String[] args) {
        int[] a = {4,3,2,1,7};
        int n = a.length;
        for(int i = 0;i<n;i++){
            for(int j=0;j<n-1-i;j++){ // i = 0 , j = 4 // 4,3 => 3,4 => i=1, j=3 => i=2, j=2 => i=3, j=1 => i= 4 , j=0
                if(a[j] > a[j+1]){
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }

        for(int i = 0;i<n;i++){
            System.out.println(a[i]);
        }
     }
}
