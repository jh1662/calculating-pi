public class CalculatingPi {
    public static void main(String[] args) {
        testingFractions();
    }
    public static void testingFractions() {
        Fraction fraction1 = new Fraction(1,8,true);
        //^ 1/8.
        Fraction fraction2 = new Fraction(24,7,false);
        //^ -24/7

        System.out.println(fraction1.toString(10));
        System.out.println(fraction2.toString(10));

        fraction1.add(fraction2);
        System.out.println(fraction1.toString(10));
    }
    public static void piTo100DecPlaces() {

    }
}
