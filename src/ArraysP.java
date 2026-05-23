public class ArraysP {


    public static void main(String args[])
    {
        try {
            int arr[] = {1, 2, 3, 4, 2, 4, 2, 4, 2};

            String arr1[] = {"chauhan", "cprasad", "Shanvi"};

            for (int i = 0; i < arr.length - 1; i++) {

                System.out.println(" " + arr1[i]);
                // System.out.print (arr[i]);
            }
        }
        catch(ArrayIndexOutOfBoundsException Ae)
        {
         System.out.println(Ae);
            System.out.println(Ae.getMessage());

        }

    }

}



