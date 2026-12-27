/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

public class Main {
    public static void main(String[] args) {
        runTask1();
        System.out.println();
        runTask2();
        System.out.println();
        runTask3();
        System.out.println();
        runTask4();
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

        // 3. Biletleri (mevcut olan ve olmayan) arama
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

        // 4. Biletleri kaldir (101: baş, 103: orta, 105: son, 999: bulunamadi)
        System.out.println("\n--- Ticket Removal ---");
        int[] idsToRemove = {101, 103, 105, 999};
        for (int id : idsToRemove) {
            ticketList.removeTicket(id);
        }

        // 5. Listenin son hali
        System.out.println("\n--- Final Ticket List (Total: " + ticketList.getCount() + ") ---");
        ticketList.printList();
    }

    public static void runTask2() {
        System.out.println("==========================================");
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

        // 3. 3 istegi isleyin (kuyruktan cikar)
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

    public static void runTask3() {
        System.out.println("==========================================");
        System.out.println("TASK 3: CANCELLED TICKET STACK TEST");
        System.out.println("==========================================");

        CancellationStack cancellationStack = new CancellationStack();

        // 1. Baslangicta bos yigin kontrolleri (printStack, peek ve underflow/pop testi)
        System.out.println("\n--- Initial Empty Stack Check ---");
        cancellationStack.printStack();
        cancellationStack.peek();
        cancellationStack.pop();

        // 2. Yigina 5 adet iptal kaydi ekleme (push)
        long baseTime = System.currentTimeMillis();  // kod milisaniyeden hizli calistigi icin her kaydin zamani farkli gorunsun diye ekledim

        System.out.println("\n--- Pushing 5 Cancellation Records ---");
        cancellationStack.push(new CancellationRecord(101, "Nilsu Yıldız", baseTime));
        cancellationStack.push(new CancellationRecord(102, "Arda Bilici", baseTime + 1000));
        cancellationStack.push(new CancellationRecord(103, "Esma Gül Doğan", baseTime + 2000));
        cancellationStack.push(new CancellationRecord(104, "Ece Öge", baseTime + 3000));
        cancellationStack.push(new CancellationRecord(105, "Gülçin Kahraman", baseTime + 4000));

        System.out.println("Current Cancellation Stack (Total: " + cancellationStack.size() + "):");
        cancellationStack.printStack();

        // 3. Yiginin en tepesindeki (en son iptal edilen) kayda cikarmadan bakma (peek)
        System.out.println("\n--- Peeking Top Cancellation Record ---");
        CancellationRecord topRecord = cancellationStack.peek();
        if (topRecord != null) {
            System.out.println("Top Record -> " + topRecord);
        }
        System.out.println("Stack size after peek: " + cancellationStack.size());

        // 4. Yigindan son eklenen 2 kaydi cikarma (pop - LIFO testi)
        System.out.println("\n--- Popping 2 Cancellation Records (LIFO) ---");
        CancellationRecord popped1 = cancellationStack.pop();  // En tepedeki dugumu yigindan alir ve top isaretcisini bir alttaki dugume kaydirir (104 olur) count sayisini 5'ten 4'e düsürür
        if (popped1 != null) {
            System.out.println("Popped -> " + popped1);
        }
        CancellationRecord popped2 = cancellationStack.pop();
        if (popped2 != null) {
            System.out.println("Popped -> " + popped2);
        }

        // 5. Yiginin son halini yazdirma
        System.out.println("\n--- Final Cancellation Stack (Total: " + cancellationStack.size() + ") ---");
        cancellationStack.printStack();
    }

    public static void runTask4() {
        System.out.println("==========================================");
        System.out.println("TASK 4: INTEGRATED CINEMA MANAGEMENT SYSTEM TEST");
        System.out.println("==========================================");

        CinemaSystem cinemaSystem = new CinemaSystem();

        // Zamanlari farkli gorunsun diye baslangic zamani
        long baseTime = System.currentTimeMillis();

        // 1. Karisik seans saatleriyle 10 bilet ekleme
        System.out.println("\n--- Adding 10 Tickets ---");
        cinemaSystem.addTicket(new Ticket(301, "Nilsu Yıldız", "Life Is Beautiful", "A5", "20:30"));
        cinemaSystem.addTicket(new Ticket(302, "Arda Bilici", "Dune", "B2", "14:15"));
        cinemaSystem.addTicket(new Ticket(303, "Esma Gül Doğan", "Inception", "C7", "18:30"));
        cinemaSystem.addTicket(new Ticket(304, "Ece Öge", "Oppenheimer", "D1", "11:00"));
        cinemaSystem.addTicket(new Ticket(305, "Gülçin Kahraman", "Interstellar", "E4", "21:15"));
        cinemaSystem.addTicket(new Ticket(306, "İlke Deniz Karakaş", "Inception", "A8", "15:00"));
        cinemaSystem.addTicket(new Ticket(307, "Sıla Seyhan", "Dune", "B6", "12:45"));
        cinemaSystem.addTicket(new Ticket(308, "Verda Göçer", "Life Is Beautiful", "A6", "20:30"));
        cinemaSystem.addTicket(new Ticket(309, "Çağla Kalay", "Oppenheimer", "C3", "16:30"));
        cinemaSystem.addTicket(new Ticket(310, "Metin Yerlikaya", "Interstellar", "D9", "10:30"));

        // 2. Bekleme kuyruguna 5 koltuk talebi ekleme
        System.out.println("\n--- Adding 5 Seat Requests ---");
        cinemaSystem.addSeatRequest(new SeatRequest(401, "Life Is Beautiful", baseTime + 1000));
        cinemaSystem.addSeatRequest(new SeatRequest(402, "Dune", baseTime + 2000));
        cinemaSystem.addSeatRequest(new SeatRequest(403, "Inception", baseTime + 3000));
        cinemaSystem.addSeatRequest(new SeatRequest(404, "Oppenheimer", baseTime + 4000));
        cinemaSystem.addSeatRequest(new SeatRequest(405, "Interstellar", baseTime + 5000));

        // 3. Iptal yiginina 2 iptal kaydi ekleme
        System.out.println("\n--- Adding 2 Cancellation Records ---");
        cinemaSystem.addCancellationRecord(new CancellationRecord(201, "Nilsu Yıldız", baseTime + 1000));
        cinemaSystem.addCancellationRecord(new CancellationRecord(202, "Arda Bilici", baseTime + 2000));

        // 4. Islem oncesi sistemin genel durumunu yazdirma
        System.out.println("\n--- System State Before Processing ---");
        cinemaSystem.printSystemState();

        // 5. Kuyrukta bekleyen 4 musterinin talebini FIFO sirasiyla isleme
        System.out.println("\n--- Processing 4 Waiting Customers ---");
        for (int i = 1; i <= 4; i++) {
            cinemaSystem.processWaitingCustomer();
        }

        // 6. Kuyruk islendikten sonra sistemin guncel durumunu yazdirma
        System.out.println("\n--- Updated System State ---");
        cinemaSystem.printSystemState();

        // 7. Tum biletleri seans saatine gore siralayip yazdirma
        System.out.println("\n--- Tickets Sorted by Showtime ---");
        cinemaSystem.printSortedTicketsByShowTime();

        System.out.println("\n=== CREATIVITY FEATURES DEMO ===");

        // 1) Ayni koltuga ikinci bilet eklemeye calis (engelleyecek)
        cinemaSystem.addTicket(new Ticket(311, "Selinay Keser", "Life Is Beautiful", "A5", "20:30"));

        // 2) Seans icin koltuk haritasini goster (A5 ve A6 [X] gorunecek)
        cinemaSystem.printSeatMap("Life Is Beautiful", "20:30");

        // 3) 301 nolu bileti iptal et (Stack'e gider, Queue'daki siradaki musteriye haber verir)
        cinemaSystem.cancelTicketAndNotifyQueue(301);

        // 4) Iptal sonrasi haritayi tekrar goster (A5 bosalmis olacak)
        cinemaSystem.printSeatMap("Life Is Beautiful", "20:30");

        // 5) Son iptali geri al (Undo)
        cinemaSystem.undoLastCancellation("Life Is Beautiful", "A5", "20:30");
    }
}
