public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public boolean addLocker(int size) {
        if (count >= lockers.length) {
            System.out.println("Error: locker room is full");
            return false;
        }
        if (size < 1 || size > 100) {
            System.out.println("Error: a locker size must be 1-100");
            return false;
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
        return true;
    }

    public void put(Student student) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(student.getName())) {
                System.out.println("Error: " + student.getName() + " already has a locker");
                return;
            }
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree() && l.getSize() >= student.getBagSize()) {
                if (best == null || l.getSize() < best.getSize() ||
                        (l.getSize() == best.getSize() && l.getNumber() < best.getNumber())) {
                    best = l;
                }
            }
        }

        if (best == null) {
            System.out.println("Error: no free locker for " + student.getName());
            return;
        }

        best.put(student);
        System.out.println(student.getName() + " -> locker " + best.getNumber() + " (" + best.getSize() + " l)");
    }

    public void take(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                lockers[i].take();
                System.out.println(name + " took the bag from locker " + lockers[i].getNumber());
                return;
            }
        }
        System.out.println("Error: " + name + " has no locker");
    }

    public void where(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                System.out.println(name + ": locker " + lockers[i].getNumber());
                return;
            }
        }
        System.out.println("Error: " + name + " has no locker");
    }

    public void printStatus() {
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): free");
            } else {
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): "
                        + l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + " l");
            }
        }
    }

    public void printReport() {
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree()) {
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): free");
                freeVolume += l.getSize();
            } else {
                int bag = l.getOwner().getBagSize();
                int empty = l.getEmptySpace();
                System.out.println("Locker " + l.getNumber() + " (" + l.getSize() + " l): "
                        + l.getOwner().getName() + ", bag " + bag + " l, empty " + empty + " l");
                occupiedCount++;
                occupiedVolume += l.getSize();
                bagsVolume += bag;
                emptyVolume += empty;
            }
        }

        System.out.println("Occupied lockers: " + occupiedCount + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume + " l, empty " + emptyVolume + " l)");
    }
}