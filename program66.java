class Q66 {
    void change(int x){
        x=50;
    }

    public static void main(String[] args) {
        int a=10;
        Q66 obj=new Q66();
        obj.change(a);
        System.out.println(a);
    }
}