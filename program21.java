class Q21 {
    public static void main(String[] args) {
        int n = 7, flag = 0;

        if(n <= 1) flag = 1;

        for(int i = 2; i <= n/2; i++){
            if(n % i == 0){
                flag = 1;
                break;
            }
        }

        if(flag == 0)
            System.out.println("Prime");
        else
            System.out.println("Not Prime");
    }
}