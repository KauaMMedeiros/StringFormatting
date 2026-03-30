public class Main{

    public static void main(String[] args){

        String bulletIt = "Print a Bulleted List:\n" +
                "\t\u2022 Fisrt Point\n" +
                "\t\t\u2022 Sub Point";

        System.out.print(bulletIt);

        String textBlock = """
                
                Print a Bulleted List:
                    \u2022 First Point.
                        \u2022 Sub Point.""";

        System.out.print(textBlock);

        int age = 21;
        System.out.printf("\n\nYour age is %d", age);

        int yearBirth = 2026 - age;
        System.out.printf("\nAge = %d\nBirth year = %d", age ,yearBirth);

        System.out.printf("\nYour age is %.0f", (float) age);

        for(int i=1; i <= 100000 ; i *= 10){
            System.out.printf("Printing %6d \n", i);
        }

        String formattedString = String.format("Your age is %d", age);
        System.out.println(formattedString);

        formattedString = "Your age is %d".formatted(age);
        System.out.println(formattedString);
    }

}