public class Ex4 {

    public static void main(String[] args) {
        Rainfall rainfall = new Rainfall();
        rainfall.printRainfall();
        System.out.println();

        int weekNo3 = rainfall.minRainfall3();
        System.out.println("Start week no. of 3-week-period with least rainfall: " + weekNo3);
        System.out.println();

        for (int n = 2; n <= 7; n++) {
            int weekNoN = rainfall.minRainfallN(n);
            System.out.printf(
                    "Start week no. of %d-week-period with least rainfall: %d\n", n, weekNoN);
        }
        System.out.println();

        int weekNo = rainfall.sameRainfall();
        System.out.printf("Start week no. of longest period with same rainfall: %d\n", weekNo);
    }
}
