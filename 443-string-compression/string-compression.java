class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        int index = 0;
        int i = 0;
        
        while(i<n){
            char curr_char = chars[i];
            int cnt = 0 ;
            
            while(i<n && chars[i]==curr_char){
                cnt++;
                i++;
            }

            chars[index] = curr_char;
            index++;

            if(cnt>1){
                String cnt_str = String.valueOf(cnt);

                for(char ch:cnt_str.toCharArray()){
                    chars[index]=ch;
                    index++;
                }
            }

        }

        return index;

    }
}