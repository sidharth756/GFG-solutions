class Solution {
    static ArrayList<String> result = new ArrayList<>();

    static void printarr(int index, ArrayList<Integer> alist, int n) {
        if (index == n) {
            StringBuilder sb = new StringBuilder();

            for (int a : alist) {
                sb.append(a);
            }

            result.add(sb.toString());
        }
    }

    static void genAllBin(int index, ArrayList<Integer> alist, int n) {
        if (index >= n) {
            printarr(index, alist, n);
            return;
        }

        alist.set(index, 0);
        genAllBin(index + 1, alist, n);

        alist.set(index, 1);
        genAllBin(index + 1, alist, n);
    }

    public ArrayList<String> binstr(int n) {
        result.clear();

        Integer[] arr = new Integer[n];
        ArrayList<Integer> alist = new ArrayList<>(Arrays.asList(arr));

        genAllBin(0, alist, n);

        return result;
    }
}