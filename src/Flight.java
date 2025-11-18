public class Flight {

    private Passenger head;

    public void addPassenger(String name) {
        name = formatName(name);

        Passenger newP = new Passenger(name);

        if (head == null) {
            head = newP;
            return;
        }

        Passenger temp = head;
        while (temp.next != null) {            temp = temp.next;
        }
        temp.next = newP;
    }

    public boolean removePassenger(String name) {
        if (head == null) {
            System.out.println("Penumpang " + name + " tidak ada di pesawat.");
            return false;
        }

        name = name.trim();

        if (head.name.equalsIgnoreCase(name)) {
            head = head.next;
            return true;
        }

        Passenger prev = head;
        Passenger curr = head.next;

        while (curr != null) {
            if (curr.name.equalsIgnoreCase(name)) {
                prev.next = curr.next;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }

        System.out.println("Penumpang " + name + " tidak ada di pesawat.");
        return false;
    }

    public void displayPassengers() {
        Passenger temp = head;
        if (temp == null) {
            System.out.println("Tidak ada penumpang.");
            return;
        }

        System.out.println("Daftar Penumpang:");
        while (temp != null) {
            System.out.println("- " + temp.name);
            temp = temp.next;
        }
    }

    private String formatName(String name) {
        name = name.trim().toLowerCase();
        return Character.toUpperCase(name.charAt(0)) + name.substring(1);
    }
}
