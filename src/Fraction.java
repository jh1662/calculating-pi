public class Fraction {
    public int numerator;
    public int denominator;
    public boolean isPositive;

    public Fraction(int numerator, int denominator, boolean isPositive) {
        this.numerator = numerator;
        this.denominator = denominator;
        this.isPositive = isPositive;

        this.simplify();
        //^ Reduces processing time when 'toString(int digitLimit)' is called.
    }

    /**
     public String toString() {
     String fraction = this.numerator + "/" + this.denominator;
     if (!this.isPositive) { fraction = "-" + fraction; }

     return fraction;
     }
     */

    public String toString(int digitLimit) {
        //^ "digitLimit" instead of "decPlaces" because fraction may be above 1 and be a big number.
        this.simplify();
        //* Return value not rounded.
        int currentResultDigit = numerator / denominator;
        //^ Integer division.
        String dec = Integer.toString(currentResultDigit);
        //^ Return value.
        int remainder = numerator % denominator;
        //^ If zero, then is not an indefinite decimal.
        int dividend = remainder*10;
        //^ Needed to do long division.
        //^ The denominator is the divisor.

        if (!this.isPositive){ dec = "-" + dec; }
        //: Result is integer or decimal?
        if (remainder == 0){ return dec; }
        else{ dec += "."; }

        for (int digit = dec.length()-1; digit < digitLimit; digit++) {
            remainder = dividend % denominator;
            currentResultDigit = dividend / denominator;
            dec += Integer.toString(currentResultDigit);
            if (remainder == 0){ return dec; }
            dividend = remainder*10 - currentResultDigit*denominator;
        }

        return dec;
    }
    public void simplify() {
        //* May simplify or may not, depends if the fraction is reducible or not.
        int smaller;
        //^ Either the numerator or denominator.

        //: Saves processing time.
        if (numerator <= denominator) { smaller = numerator; }
        else { smaller = denominator; }

        for (int i = smaller; i > 0; i--) {
            //^ Big O notation of O(numerator) if numerator smaller or O(denominator) if denominator is smaller.
            if ((this.numerator%i == 0) && (this.denominator%i == 0)) {
                //* only satisfied when fraction is reducible.
                this.numerator /= i;
                this.denominator /= i;
                break;
            }
        }
    }
    public void add(Fraction fraction){
        int commonDenominator = this.denominator * fraction.denominator;
        int localNumerator = this.numerator * fraction.denominator;
        //^ Also serves as the resulting numerator
        int argNumerator = fraction.numerator * this.denominator;

        if (!fraction.isPositive) { localNumerator -= argNumerator; }
        else { localNumerator += argNumerator; }

        this.numerator = localNumerator;
        this.denominator = commonDenominator;
        this.simplify();
    }
}