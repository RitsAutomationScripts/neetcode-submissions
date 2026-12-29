class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    

    public List<String> decode(String str) {
            List<String> list = new ArrayList<>();
            int i =0;
            while(i< str.length()){
                int delimitationIdx = str.indexOf("#",i);
                int len = Integer.parseInt(str.substring(i,delimitationIdx));

                int start = delimitationIdx + 1;
                int end = start + len;
                String result = str.substring(start,end);
                list.add(result);
                i = end;


            }
            return list;
    }
}
