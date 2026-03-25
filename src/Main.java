import static java.lang.Math.pow;

void main() {
    Scanner sc = new Scanner(System.in);
    System.out.println("n: ");
    int n = sc.nextInt();
    System.out.println("b: ");
    int b = sc.nextInt();
    double[] arr = {1.0, 2.0, 3.0, 4.0, 5.0};
    System.out.println("Task 1: " + squareSum(n));
    System.out.println("Task 2: " + arraySum(arr, n));
    System.out.println("Task 3: " + powerSum(b, n));
    System.out.println("Sequence: ");
    System.out.println("Task 4: " + reverseSequence(n, sc));
}

static int squareSum(int n){ //O(n), this algorithm runs exactly n times, all the operations inside of  the function are O(1), so it basically acts like a loop
    if (n <= 0){
        return 0;
    }
    if (n == 1){
        return 1;
    }
    return (n * n) + squareSum(n - 1);
}
static double arraySum(double[] arr, int n){ //O(n) similar to previous, all the operations are O(1) and it runs n times
    if (n < 0){
        return 0;
    }
    if (n == 1){
        return arr[0];
    }
    return arr[n-1] + arraySum(arr, n - 1);
}
static double powerSum(double b, int n){ //O(n) again, it is similar to previous methods (Math.pow is O(1))
    if (n == 0){
        return 1;
    }
    return pow(b, n) + powerSum(b, n - 1);
}
static String reverseSequence(int n, Scanner sc){ //O(n^2) because it repeats n times, and in each iteration there is String.valueOf method, which is O(n), so if we multiply: n * n = n^2
    int a = sc.nextInt();
    if (n == 1){
        return String.valueOf(a);
    }
    return reverseSequence(n - 1, sc) + " " + String.valueOf(a);
}
