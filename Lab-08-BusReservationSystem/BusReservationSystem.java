class BusReservation {
    boolean seatBooked = false;

    // Without synchronization
    void bookSeatWithoutSync(String name) {
        System.out.println(name + " is trying to book the seat");

        if (!seatBooked) {
            System.out.println(name + " found the seat available");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatBooked = true;
            System.out.println(name + " successfully booked the seat");
        } else {
            System.out.println(name + " failed. Seat already booked");
        }
    }

    // With synchronization
    synchronized void bookSeatWithSync(String name) {
        System.out.println(name + " is trying to book the seat");

        if (!seatBooked) {
            System.out.println(name + " found the seat available");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatBooked = true;
            System.out.println(name + " successfully booked the seat");
        } else {
            System.out.println(name + " failed. Seat already booked");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    boolean sync;

    Customer(BusReservation bus, String name, boolean sync) {
        super(name);
        this.bus = bus;
        this.sync = sync;
    }

    public void run() {
        if (sync) {
            bus.bookSeatWithSync(getName());
        } else {
            bus.bookSeatWithoutSync(getName());
        }
    }
}

public class BusReservationSystem {
    public static void main(String args[]) {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);

        c1.start();
        c2.start();

        try {
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Customer c3 = new Customer(bus2, "Customer 1", true);
        Customer c4 = new Customer(bus2, "Customer 2", true);

        c3.start();
        c4.start();
    }
}
