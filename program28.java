class Q28 {
    public static void main(String[] args) {
        int a = 12, b = 18;
        int x = a, y = b;

        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }

        int gcd = a;
        int lcm = (x * y) / gcd;

        System.out.println(gcd);
        System.out.println(lcm);
    }
}