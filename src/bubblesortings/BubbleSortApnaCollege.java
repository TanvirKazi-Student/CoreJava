package bubblesortings;

public class BubbleSortApnaCollege {

    public static void main(String[] args) {

        int[] a = {2, 4, 3, 5, 6};

        int pass = bubbleSortModification(a);

        System.out.println(pass);
    }

    public static int bubbleSortModification(int[] a) {

        int passCount = 0;

        for (int i = 0; i < a.length - 1; i++) {

            boolean check = false;   // reset every pass

            for (int j = 0; j < a.length - 1 - i; j++) {

                passCount++;

                if (a[j] > a[j + 1]) {

                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;

                    check = true;
                }
            }

            if (!check) {   // stop if already sorted
                break;
            }
        }

        return passCount;
    }
}