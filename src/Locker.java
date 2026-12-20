public class Locker {
    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Error: a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public boolean isFree() {
        return owner == null;
    }

    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public boolean put(Student student) {
        if (!isFree() || student.getBagSize() > size) {
            return false;
        }
        this.owner = student;
        return true;
    }

    public Student take() {
        Student temp = owner;
        owner = null;
        return temp;
    }
}