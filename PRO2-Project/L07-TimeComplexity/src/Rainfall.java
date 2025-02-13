public class Rainfall {
    private final int[] weeklyRainfall = {
            20, 10, 12, 12, 13, 14, 15, 10, 8, 7, 13, 15, 10,
            9, 6, 8, 12, 22, 14, 16, 16, 18, 23, 12, 0, 2,
            0, 0, 18, 0, 0, 0, 34, 12, 34, 23, 23, 12, 44,
            23, 12, 34, 22, 22, 22, 22, 18, 19, 21, 32, 24, 13};

    /**
     * Return the week number of the first week
     * in the period of 3 weeks with the least rainfall.
     */
    public int minRainfall3() {
        int minIndex = 0;
        int minSum3 = weeklyRainfall[0] + weeklyRainfall[1] + weeklyRainfall[2];
        for (int i = 1; i <= weeklyRainfall.length - 3; i++) {
            int sum3 = weeklyRainfall[i] + weeklyRainfall[i + 1] + weeklyRainfall[i + 2];
            if (sum3 < minSum3) {
                minIndex = i;
                minSum3 = sum3;
            }
        }
        return minIndex + 1;
    }

    /**
     * Return the week number of the first week
     * in the period of n weeks with the least rainfall.
     */
    public int minRainfallN(int n) {
        int minIndex = 0;
        int minSumN = 0;
        for (int i = 0; i < n; i++) {
            minSumN += weeklyRainfall[i];
        }
        int sumN = minSumN;
        for (int i = 1; i <= weeklyRainfall.length - n; i++) {
            sumN = sumN - weeklyRainfall[i - 1] + weeklyRainfall[i + n - 1];
            if (sumN < minSumN) {
                minIndex = i;
                minSumN = sumN;
            }
        }
        return minIndex + 1;
    }

    /**
     *  Returns the week number of the first week in the longest period,
     *  where the rainfall has been exactly the same each week.
     */
    public int sameRainfall() {
        int maxIndex = 0; // start week no. of the longest period with same rainfall
        int maxCountSame = 1; // longest period with same rainfall

        int value = weeklyRainfall[0];
        int weekNo = 0;
        int countSame = 1;

        for (int i = 1; i < weeklyRainfall.length; i++) {
            if (weeklyRainfall[i] == value) {
                countSame++;
                if (countSame > maxCountSame) {
                    maxIndex = weekNo;
                    maxCountSame = countSame;
//                    System.out.println(maxIndex+1);
//                    System.out.println("maxCountSame: " + maxCountSame);
                }
            } else {
                value = weeklyRainfall[i];
                weekNo = i;
                countSame = 1;
            }
        }
        return maxIndex + 1;
    }

    // 0 <= q <= 3
    public void printSeasonRainfall(int q) {
        for (int i = 0; i < 13; i++) {
            System.out.printf("%4d", weeklyRainfall[q * 13 + i]);
        }
    }

    public void printRainfall() {
        for (int q = 0; q < 4; q++) {
            this.printSeasonRainfall(q);
            System.out.println();
        }
    }
}
