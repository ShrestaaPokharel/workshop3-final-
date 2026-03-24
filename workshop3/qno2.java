package workshop3;

public class qno2 {
	public static void main(String[] args) {
        float[] arr = {10.5f, 20.5f, 30.0f};

        float sum = 0;

        for(int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        float avg = sum / arr.length;

        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);
    }

}
