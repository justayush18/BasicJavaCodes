public class MethodProblem9 {

    // fahrenheit = (celsius * 9/5) + 32

    static int celsiusToFahrenheit (int c){
        return (c * 9/5) + 32;
    }

    public static void main(String[] args) {
        System.out.println("the 45 celsius which convert into fahrenheit and become ->" + celsiusToFahrenheit(45));
    }
}
