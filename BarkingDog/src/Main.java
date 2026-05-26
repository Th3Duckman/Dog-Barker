public  class Main {
    public static void main(String[] args) {
        int hourOfDay = 23;
        boolean isBarking = false;
        if (hourOfDay < 0 || hourOfDay > 23 ) {
            isBarking = false;
        }
        else if (hourOfDay < 8 || hourOfDay >22) {
            isBarking = true;
        }
        boolean shouldWakeUp = isBarking;
        if (shouldWakeUp) {
            System.out.println("You Should Wake Up");
        }
        else  {
            System.out.println("You Should Not Wake Up");
        }
    }
}