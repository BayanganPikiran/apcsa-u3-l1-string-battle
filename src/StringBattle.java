public class StringBattle {
    public static void main(String[] args) {
        String str1 = "Algorithm";
        String str2 = "DataScience";
        String str3 = "MachineLearning";
        int score = 0;

        // If str1 is shorter than str2, add 1
        if (str1.length() < str2.length()) {
            score += 1;
        }

        // If the index of 'a' in str1 is greater than index of 'e' in str2, multiply score by 2
        if (str1.indexOf('a') > str2.indexOf('e')) {
            score *= 2;
        }

        // If str2.compareTo("Code") < 0, subtract 1
        if (str2.compareTo("Code") < 0) {
            score -= 1;
        }

        // If both str1 and str2 contain the letter 'i', add 3
        if (str1.indexOf('i') != -1 && str2.indexOf('i') != -1) {
            score += 3;
        }

        // If str3.length() == str1.length() + str2.length(), add 10
        if (str3.length() == str1.length() + str2.length()) {
            score += 10;
        }

        System.out.println("Final Score: " + score);
    }
}
