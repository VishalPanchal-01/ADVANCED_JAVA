
class Car{
    private String brand;
    private int speed;

    public void setBrand(String b){
        this.brand = b;
    }
    public String getBrand(){
        return brand;
    }
    public void setSpeed(int s){
        this.speed = s;
    }
    public int getSpeed(){
        return speed;
    }

    void printDetails(){
        System.out.println("Brand :" + brand);
        System.out.println("Speed :" + speed);
    }

}
class Main{
    public static void main(String[] args) {
        Car c = new Car();
        c.setBrand("Toyota");
        c.setSpeed(100);
        c.printDetails();
    }
}