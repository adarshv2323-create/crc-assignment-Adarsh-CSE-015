class Q79 {
    public static void main(String[] args) {
        String s="(){}";
        int count=0;

        for(char c:s.toCharArray()){
            if(c=='('||c=='{'||c=='[') count++;
            else count--;
        }

        if(count==0) System.out.println("Balanced");
        else System.out.println("Not Balanced");
    }
}