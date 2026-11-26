
class Solution {
    public void f(char[] arr, StringBuilder sb, int i, HashSet<String> set){
        if (i>=arr.length){
            return;
        }
        for (int j = 0; j < arr.length; j++) {
            if (arr[j]=='#') continue;
            sb.append(arr[j]);
            set.add(sb.toString());
            char c = arr[j];
            arr[j] = '#';
            f(arr, sb, i+1, set);
            sb.deleteCharAt(sb.length()-1);
            arr[j] = c;
        }
    }
    public int numTilePossibilities(String tiles) {
        HashSet<String> strings = new HashSet<>();
        f(tiles.toCharArray(), new StringBuilder(), 0, strings);
        return strings.size();
    }
}