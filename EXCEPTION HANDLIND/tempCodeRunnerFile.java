class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {10,20,30,40};
        System.out.println("Enetr num:");
        int nume = sc.nextInt();
        System.out.println("Enetr deno:");
        int deno = sc.nextInt();

        try {
            int result = nume/deno;
            System.out.println("Array:"+arr[4]);
            System.out.println("The result is:" + result);

        } catch (ArrayIndexOutOfBoundsException  e) {
            System.out.println("Erroe : index out of bound.");
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divide zero.");
        }
        System.out.println("program ended safely.");
    }
}