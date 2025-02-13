package ex2;

public class ChildCare {
    /*
     * Returns the total payment for a family minus discount
     * Pre: small >= 0, big >= 0
     * (small is the number of preschool children
     * and big is the number of children attending school)
     */
    public int totalPayment(int smallCount, int bigCount) {
        int childrenCount = smallCount + bigCount;

        if (childrenCount == 0) {
            return 0;
        }

        int firstThreeChildrenCount = 3;
        int smallCountFirstThree = Math.min(smallCount, firstThreeChildrenCount);
        int bigCountFirstThree = firstThreeChildrenCount - smallCountFirstThree;

        int total = calcTotalPriceLessThanFourChildren(smallCountFirstThree, bigCountFirstThree);
        total += calcTotalPriceFourOrMoreChildren(smallCount - smallCountFirstThree, bigCount - bigCountFirstThree);

        return total;
    }

    private int calcTotalPriceFourOrMoreChildren(int smallCount, int bigCount) {
        return calcPriceFourOrMoreChildren(true) * smallCount + calcPriceFourOrMoreChildren(false) * bigCount;
    }

    private int calcTotalPriceLessThanFourChildren(int smallCount, int bigCount) {
        boolean hasSmall = smallCount > 0;

        int smallCountModifier = hasSmall ? 1 : 0;
        int bigCountModifier = hasSmall ? 0 : 1;

        return calcPriceFirstChild(hasSmall)
                + calcPriceSecondAndThirdChild(true) * (smallCount - smallCountModifier)
                + calcPriceSecondAndThirdChild(false) * (bigCount - bigCountModifier);
    }

    private int calcPriceFirstChild(boolean isSmall) {
        if (isSmall) {
            return 2000;
        }
        return 1000;
    }

    private int calcPriceSecondAndThirdChild(boolean isSmall) {
        return (int) (calcPriceFirstChild(isSmall) * 0.75);
    }

    private int calcPriceFourOrMoreChildren(boolean isSmall) {
        return (int) (calcPriceFirstChild(isSmall) * 0.5);
    }
}
