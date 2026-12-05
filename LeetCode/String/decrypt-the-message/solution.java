class Solution {
    public String decryptMessage(String s) {
        List<String> list=Arrays.asList(s.split("\\s+"));
        StringBuilder res=new StringBuilder();
        for(String st:list){
            int i=0;
            while(st.charAt(i)!='#'){
                i++;
            }
            int num=Integer.parseInt(st.substring(i+1));
            StringBuilder sb=new StringBuilder();
            for(int j=0;j<i;j++){
                int c=st.charAt(j) - 'a';
                c=((c-(num%26))+26)%26;
                sb.append((char)(c + 'a'));
            }
            res.append(sb);
            res.append(' ');
        }
        String ans=res.toString().trim();
        return ans;
    }
}