class Q11 {
    public static void main(String[] args) {
        int days = 500;
        int years = days/365;
        int weeks = (days%365)/7;
        int d = (days%365)%7;
        System.out.println(years + " " + weeks + " " + d);
    }
}