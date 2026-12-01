class Main {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 10};
        boolean isDuplicate = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    isDuplicate = true;
                    System.out.println("Duplicate element: " + arr[i]);
                    break;
                }
            }
        }
    }
}