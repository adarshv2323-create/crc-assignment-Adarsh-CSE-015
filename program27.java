class Q27 {
    public static void main(String[] args) {
        int n = 1234, sum = 0;

        while(n > 0){
            int d = n % 10;
            sum = sum + d;
            n = n / 10;
        }

        System.out.println(sum);
    }
}