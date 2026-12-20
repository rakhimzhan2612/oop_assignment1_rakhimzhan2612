public class Student {
    private String name;
    private int bagSize;

    public Student(String name, int bagSize) {
        this.name = name;
        setBagSize(bagSize);
    }

    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }

    public void setBagSize(int bagSize) {
        if (bagSize < 1 || bagSize > 100) {
            throw new IllegalArgumentException("Error: a bag must have 1-100 l");
        }
        this.bagSize = bagSize;
    }
}