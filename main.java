class Main {
    public static void main(String[] args) {
        
        int x = 10;
        int y = 5;
        System.out.println("================GUESS THE ANSWERS===============");
        
        System.out.println("Uninary Operator" + (x++));
        System.out.println("Uninary Operator" + (++y));
        System.out.println("Binary Operator");
        System.out.println("1 + 2 " + 1 + 2);
        System.out.println("1 + 2 " + (1 + 2));
        System.out.println(1 + 2 + "= 3");
        int increment = ++x * y++;
        System.out.println(increment);
        System.out.println("Current value of x :" + x);
        System.out.println("Current value of y :" + y);
        System.out.println("Ternary Operator");
        int largestNumber=(x > y)? x:y;
        System.out.println("Largest of 2 numbers:" + largestNumber);
    }
}
