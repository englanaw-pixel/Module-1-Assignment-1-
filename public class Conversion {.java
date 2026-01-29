public class Conversion {

    /** Convert from feet to meters */
    public static double footToMeter(double foot) {
        return foot * 0.3048;
    }

    /** Convert from meters to feet */
    public static double meterToFoot(double meter) {
        return meter / 0.3048;
    }

    public static void main(String[] args) {
        double feet = 10.0;
        double meters = 3.0;

        System.out.println(feet + " feet is " + footToMeter(feet) + " meters.");
        System.out.println(meters + " meters is " + meterToFoot(meters) + " feet.");
    }
}