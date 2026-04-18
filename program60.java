class Q60 {
    public static void main(String[] args) {
        String s = "Hello 123";
        int v=0,c=0,d=0,sp=0;

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);

            if("aeiouAEIOU".indexOf(ch)!=-1) v++;
            else if((ch>='a'&&ch<='z')||(ch>='A'&&ch<='Z')) c++;
            else if(ch>='0'&&ch<='9') d++;
            else if(ch==' ') sp++;
        }

        System.out.println(v+" "+c+" "+d+" "+sp);
    }
}