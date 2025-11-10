
class Box {
    float l;
    float b;
    float h;

    Box() {
       System.out.println("This is No argument constructor");
    }

    Box(int side) {
        l = side;
        System.out.println("The value of side is" +side);
    }

    Box(float length, float breadth, float height) {
        l = length;
        b = breadth;
        h = height;
        
        float volume=length*breadth*height;
        System.out.println("The volume of box is:" +volume);
    }

    public static void main(String[] args) {
         Box box1 = new Box();              
         Box box2 = new Box(10);            
         Box box3 = new Box(10, 12, 15);       

    }
}
