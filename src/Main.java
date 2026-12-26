/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

public class Main{
    public static void main (String[] args){
        runTask1();
        System.out.println();
        runTask2();
    }

    public static void runTask1() {
        System.out.println("==========================================");
        System.out.println("TASK 1: TICKET RESERVATION LIST TEST");
        System.out.println("==========================================");

        TicketList ticketList = new TicketList();

        // 1. Liste bos mu kontrol eder
        System.out.println("\n--- Initial Empty List Check ---");
        ticketList.printList();

        // 2. 5 tane bilet ekler
        System.out.println("\n--- Adding 5 Tickets ---");
        ticketList.addTicket(new Ticket(101, "Nilsu Yıldız", "Life Is Beautiful", "A5", "20:30"));
        ticketList.addTicket(new Ticket(102, "Arda Bilici", "Life Is Beautiful", "A6", "20:30"));
        ticketList.addTicket(new Ticket(103, "Esma Gül Doğan", "Dune", "B9", "18:30"));
        ticketList.addTicket(new Ticket(104, "Ece Öge", "Inception", "C4", "15:00"));
        ticketList.addTicket(new Ticket(105, "Gülçin Kahraman", "Oppenheimer", "D8", "21:15"));

        System.out.println("Active Tickets (Total: " + ticketList.getCount() + "):");
        ticketList.printList();

        // 3. İkinci kez ayni biletten alinmaya calişilmis mi kontrole der
        System.out.println("\n--- Conflict Checks ---");
        boolean duplicateIdAdded = ticketList.addTicket(new Ticket(101, "İlke Deniz Karakaş", "Dune", "B10", "18:30"));
        if (!duplicateIdAdded) {
            System.out.println("Blocked: Ticket ID 101 already exists.");
        }

        boolean takenSeatAdded = ticketList.addTicket(new Ticket(106, "Çağla Kalay", "Life Is Beautiful", "a5", "20:30"));
        if (!takenSeatAdded) {
            System.out.println("Blocked: Seat A5 for Life Is Beautiful (20:30) is already taken.");
        }

        // 4. Biletleri (mevcut olan ve olmayan) arama
        System.out.println("\n--- Ticket Search ---");
        int searchId = 102;
        Ticket found = ticketList.findTicket(searchId);
        if (found != null) {
            System.out.println("Ticket found -> " + found);
        } else {
            System.out.println("Ticket ID " + searchId + " not found.");
        }

        Ticket missing = ticketList.findTicket(999);
        if (missing != null) {
            System.out.println("Ticket found -> " + missing);
        } else {
            System.out.println("Ticket ID 999 not found.");
        }

        // 5. Biletleri kaldir (101: baş, 103: orta, 105: son, 999: bulunamadi)
        System.out.println("\n--- Ticket Removal ---");
        int[] idsToRemove = {101, 103, 105, 999};
        for (int id : idsToRemove) {
            Ticket removed = ticketList.removeTicket(id);
            if (removed != null) {
                System.out.println("Ticket removed -> " + removed);
            } else {
                System.out.println("Ticket ID " + id + " could not be removed (not found).");
            }
        }

        // 6. Listenin son hali
        System.out.println("\n--- Updated Ticket List (Total: " + ticketList.getCount() + ") ---");
        ticketList.printList();
    }

    public static void runTask2(){
        System.out.println("\n==========================================");
        System.out.println("TASK 2: SEAT WAITING QUEUE TEST");
        System.out.println("==========================================");

        SeatQueue seatQueue = new SeatQueue();
        long baseTime = System.currentTimeMillis();   // Taleplere sirali ve farkli zaman damgalari (timestamp) verebilmek icin anlik zamani milisaniye cinsinden baslangic referansi olarak alir

        // 1. Boş kuyruk kontrolu
        System.out.println("\n--- Initial Empty Queue Check ---");
        seatQueue.printQueue();

        // 2. 8 koltuk talebi ekle
        System.out.println("\n--- Adding 8 Seat Requests ---");
        seatQueue.enqueue(new SeatRequest(201, "Life Is Beautiful", baseTime + 1000));
        seatQueue.enqueue(new SeatRequest(202, "Dune", baseTime + 2000));
        seatQueue.enqueue(new SeatRequest(203, "Inception", baseTime + 3000));
        seatQueue.enqueue(new SeatRequest(204, "Oppenheimer", baseTime + 4000));
        seatQueue.enqueue(new SeatRequest(205, "Interstellar", baseTime + 5000));
        seatQueue.enqueue(new SeatRequest(206, "Life Is Beautiful", baseTime + 6000));
        seatQueue.enqueue(new SeatRequest(207, "Dune", baseTime + 7000));
        seatQueue.enqueue(new SeatRequest(208, "Inception", baseTime + 8000));

        System.out.println("Waiting Queue (Total: " + seatQueue.size() + "):");
        seatQueue.printQueue();

        // 3. 3 istegi isleyin (kuyruktan cikarin)
        System.out.println("\n--- Processing (Dequeue) 3 Requests ---");
        for (int i = 1; i <= 3; i++) {
            SeatRequest processed = seatQueue.dequeue();
            if (processed != null) {
                System.out.println("Processed #" + i + " -> " + processed);
            }
        }

        // 4. Kuyrugun son durumu
        System.out.println("\n--- Remaining Waiting Queue (Total: " + seatQueue.size() + ") ---");
        seatQueue.printQueue();
    }
}
