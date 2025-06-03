package sorting;

public class SelectionSort {

    public static void main(String[] args) {
        int[] a = {4,3,2,1,7};
        int n = a.length;
        for(int i = 0;i<n-1;i++){
            int min = i;
            for(int j=i+1;j<n;j++){ // i = 0 , j = 4 // 4,3 => 3,4 => i=1, j=3 => i=2, j=2 => i=3, j=1 => i= 4 , j=0
                if(a[j] < a[min]){
                    min = j;
                }
            }
            int temp = a[i];
            a[i] = a[min];
            a[min] = temp;
        }



//        for(int i = 0;i<n;i++){
//            System.out.println(a[i]);
//        }
    }
}
