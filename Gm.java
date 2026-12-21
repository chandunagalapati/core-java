package Genc;

class Gm {

    public static <T> void printArr(T[] arr) {

        for (T val : arr) {
            System.out.println(val);
        }
    }

    public static void main(String[] args) {

        Integer[] number = {10, 100, 200};
        printArr(number);

        String[] name = {"c", "b"};
        printArr(name);
    }
}
