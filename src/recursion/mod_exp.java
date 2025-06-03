package recursion;

public class mod_exp {

    public static void main(String[] args) {
        int a = 2, b = 3, c = 10;
        int res = mod(a, b, c);
        System.out.println(res);
    }

    static int mod(int a, int b, int c){
        if(b == 0) return 1;
        if(b%2 == 0){
            int res = mod(a, b/2, c);
            return (res*res)%c;
        }else {
            int res = a*mod(a, b-1, c);
            return res;
        }
    }
}
