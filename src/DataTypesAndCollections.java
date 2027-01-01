import java.util.Arrays;
import java.util.Scanner;

public class DataTypesAndCollections {


    public static void main(String[] args){
        DataTypesAndCollections dataTypes = new DataTypesAndCollections();
        dataTypes.DataTypesPractce();
    }


    private void DataTypesPractce(){
        System.out.println("Yahallo Mann!");

        int number = 10;
        char letter = 'A';
        String word = "Tej";
        float floatinValue = 1.23f;
        double decimalValue = 125.36;

        System.out.println("types - " + number + " " + letter + " " + word + " " + floatinValue + " " + decimalValue);

        System.out.println("lets take some inputs now");

        Scanner input = new Scanner(System.in);

        System.out.println("give integer");
        int integerInput = input.nextInt();

        System.out.println("give float");
        float floatInput = input.nextFloat();

        System.out.println("give long");
        long longInput = input.nextLong();

        System.out.println("give double");
        double doubleInput = input.nextDouble();

        System.out.println("So here are the values " + integerInput + " " + floatInput + " " + longInput + " " + doubleInput);
    }
}



