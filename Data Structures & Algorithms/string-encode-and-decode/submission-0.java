class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for (String str : strs) {
            sb.append(str.length()).append(",");
        }

        sb.append("#");

        for (String str : strs) {
            sb.append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        int i = 0;
        int j = 0;

        List<String> strList = new ArrayList<>();
        List<Integer> sizes = new ArrayList<>();

        // Collect all string lengths
        while (str.charAt(i) != '#') {

            if (str.charAt(i) == ',') {
                sizes.add(
                    Integer.parseInt(str.substring(j, i))
                );

                j = i + 1;
            }

            i++;
        }

        // Skip '#'
        i++;

        // Extract strings using their lengths
        for (Integer size : sizes) {
            String newVal = str.substring(i, i + size);

            strList.add(newVal);

            i += size;
        }

        return strList;
    }
}