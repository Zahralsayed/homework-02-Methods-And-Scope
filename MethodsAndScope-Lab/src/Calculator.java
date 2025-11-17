//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Calculator {

    private static Integer totalCalc = 0;
    protected int lastResult = 0;
    public String calcName = "MyCalculator";

    public static void main(String[] args) {

        Calculator calc = new Calculator();

        System.out.println("Calculator Name: " + calc.calcName);

        System.out.println("Add Result: " +calc.add(1,5));
        System.out.println("Subtract Result: " +calc.subtract(7,18));

        calc.monthlyReset();
        System.out.println("Instance lastResult after reset = " + calc.lastResult);

        Calculator.showtotalCalcculations();

        calc.showlastResult();




    }

        public int add(int a, int b) {
            int sum = a + b;
            lastResult = sum;
            totalCalc++;
            return sum;
        }

        protected int subtract(int a, int b) {
            int sub =  b - a ;
            lastResult = sub;
            totalCalc++;
            return sub;
        }

        private void resetCalculator(){
            lastResult = 0;
        }

        public void monthlyReset(){
            resetCalculator();
        }

        public static void showtotalCalcculations(){
            System.out.println("Total Calculations: " + totalCalc);
        }

        public void showlastResult(){
            int lastResult = -99;
            System.out.println("Local lastResult (shadowed): " + lastResult);
            System.out.println("Actual Last Result: " + this.lastResult);
        }
    }

