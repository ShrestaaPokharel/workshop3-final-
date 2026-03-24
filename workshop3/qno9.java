package workshop3;
class Box {
    int length, breadth, height;

    // Cube
    Box(int l) {
        length = breadth = height = l;
    }

    // Cuboid
    Box(int l, int b, int h) {
        length = l;
        breadth = b;
        height = h;
    }

    // Default
    Box() {
        length = 10;
        breadth = 8;
        height = 12;
    }

    void getVolume() {
        int volume = length * breadth * height;
        System.out.println("Volume = " + volume);
    }
}
public class qno9 {
	public static void main(String[] args) {

        Box cube = new Box(5);
        cube.getVolume();

        Box cuboid = new Box(5, 4, 3);
        cuboid.getVolume();

        Box box = new Box();
        box.getVolume();
    }
}