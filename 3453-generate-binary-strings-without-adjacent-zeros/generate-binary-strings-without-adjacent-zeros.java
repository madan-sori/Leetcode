import java.util.*;

class Solution {

    public void printBinaryConsecutiveZero(int n, int lastnumber,
                                                                   String str, List<String> ans) {

        if (n == 0) {
            ans.add(str);
            return;
        }

        if (lastnumber == 1) {
            printBinaryConsecutiveZero(n - 1, 0, str + "0", ans);
        }

        printBinaryConsecutiveZero(n - 1, 1, str + "1", ans);
    }

    public List<String> validStrings(int n) {

        List<String> ans = new ArrayList<>();

        printBinaryConsecutiveZero(n, 1, "", ans);

        return ans;
    }
}