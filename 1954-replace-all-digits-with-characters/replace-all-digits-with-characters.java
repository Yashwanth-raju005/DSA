class Solution {
    public String replaceDigits(String s) {
        List<Character> updated = new ArrayList<>();
        for(int i=1;i<s.length();i+=2){
            char ch = s.charAt(i-1);
            char newch = (char) (ch + (s.charAt(i) - '0'));
            updated.add(newch);
        }
        StringBuilder sb = new StringBuilder();
        int idx = 0;
        int f_idx = 0;

        while(idx < s.length() && f_idx < updated.size()){
            sb.append(s.charAt(idx));
            sb.append(updated.get(f_idx));
            idx+=2;
            f_idx+=1;
        }
        if(s.length()%2==1) sb.append(s.charAt(s.length()-1));

        return sb.toString();
    }
}