/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

// Sinema biletlerini, koltuk bekleme kuyrugunu ve iptal yiğinini tek catida yoneten sinif
public class CinemaSystem {

    private TicketList ticketList;                    // Aktif olan bilet rezervasyonlarini tutan bagli liste
    private SeatQueue seatQueue;                     // Koltuk bekleyen kisilerin FIFO sirasiyla tutan kuyruk
    private CancellationStack cancellationStack;    // Iptal edilen biletleri LIFO sirasiyla tutan yigin

    // 3 veri yapisini bos olusturan constructor
    public CinemaSystem() {
        this.ticketList = new TicketList();                  // Bos bilet listesi
        this.seatQueue = new SeatQueue();                   // Bos koltuk bekleme kuyrugu
        this.cancellationStack = new CancellationStack();  // Bos iptal kaydi yigini
    }

    // Sisteme yeni bilet eklerken once koltuk dolu mu diye bakar
    public void addTicket(Ticket ticket) {
        if (ticket == null) {
            return;
        }
        // Ayni film, saat ve koltuk daha once alinmissa uyari verip eklemez
        if (isSeatTaken(ticket.getMovieName(), ticket.getShowTime(), ticket.getSeatNumber())) {
            System.out.println("Error: Seat " + ticket.getSeatNumber() + " for "
                    + ticket.getMovieName() + " (" + ticket.getShowTime() + ") is already taken!");
            return;
        }
        ticketList.addTicket(ticket);
    }


    public void addSeatRequest(SeatRequest request) {
        seatQueue.enqueue(request);
    }

    public void addCancellationRecord(CancellationRecord record) {
        cancellationStack.push(record);
    }

    // Kuyrukta en onde bekleyen kisinin talebini FIFO sirasiyla isler
    public void processWaitingCustomer() {       // En ondeki kisinin talebini halleden fonksiyon
        SeatRequest processed = seatQueue.dequeue();
        if (processed != null) {
            System.out.println("Processed waiting customer -> " + processed);
        }
    }

    // Tum aktif biletleri cikti verir
    public void printActiveTickets() {
        System.out.println("Active Tickets (Total: " + ticketList.size() + "):");
        ticketList.printList();    // Bagli listedeki tum biletleri sirasiyla cikti verir
    }

    // Kuyrukta bekleyen tum koltuk taleplerini cikti verir
    public void printWaitingQueue() {
        System.out.println("Waiting Queue (Total: " + seatQueue.size() + "):");
        seatQueue.printQueue();
    }

    // Yigindaki tum iptal kayitlarini cikti verir
    public void printCancellationHistory() {
        System.out.println("Cancellation History (Total: " + cancellationStack.size() + "):");
        cancellationStack.printStack();
    }

    public void printSystemState() {
        printActiveTickets();
        System.out.println();
        printWaitingQueue();
        System.out.println();
        printCancellationHistory();
    }

    // Biletleri seans saatine göre Bubble Sort ile siralayip ciktiyi verir
    public void printSortedTicketsByShowTime() {
        Ticket[] tickets = ticketList.toArray();

        if (tickets.length == 0) {
            System.out.println("Ticket list is empty");
            return;
        }

        // Olusturdugumuz diziyi seans saatine gore artan sirada siralar
        bubbleSortByShowTime(tickets);

        System.out.println("Tickets Sorted by Showtime (Bubble Sort - Total: " + tickets.length + "):");
        for (int i = 0; i < tickets.length; i++) {    // Siralanmiş dizideki her bir elemani tek tek gezer
            System.out.println(tickets[i]);
        }
    }

    // Bilet dizisini saat bilgisine gore kucukten buyuge siralar, siralama bittiginde erken durur (Bubble Sort metodu)
    public void bubbleSortByShowTime(Ticket[] arr) {
        int n = arr.length;  // Dizideki toplam eleman sayisi alinir
        boolean swapped;    // Bir tur boyunca yer degistirme yapilmis mi kontrol eden flag

        for (int i = 0; i < n - 1; i++) {  // Her turda en gec seans sona gider
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {                                           // Yan yana duran biletleri kiyaslar
                if (arr[j].getShowTimeInMinutes() > arr[j + 1].getShowTimeInMinutes()) {   // Onceki saat sonrakinden buyukse
                    Ticket temp = arr[j];                                                 // Ilk bileti gecici (temp) tutar
                    arr[j] = arr[j + 1];                                                 // Kucuk saati one tasir
                    arr[j + 1] = temp;                                                  // Buyuk saati arkaya koyar
                    swapped = true;
                }
            }
            // Eger bu turda swapped olmadiysa dizi zaten siralidir
            if (!swapped) {
                break;
            }
        }
    }

    // 1. verilen film, seans ve koltugun dolu olup olmadigini kontrol eder
    public boolean isSeatTaken(String movieName, String showTime, String seatNumber) {
        Ticket[] tickets = ticketList.toArray();                           // Aktif biletleri rahat gezebilmek icin diziye cevirir
        for (int i = 0; i < tickets.length; i++) {
            if (tickets[i].getMovieName().equalsIgnoreCase(movieName)     // Film adi, seans saati ve koltuk no eslesiyorsa koltuk doludur (buyuk-kucuk harf bakmaz)
                    && tickets[i].getShowTime().equalsIgnoreCase(showTime)
                    && tickets[i].getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return true;
            }
        }
        return false;
    }

    // 2. Secilen film ve seans icin koltuk duzenini konsola cizer
    public void printSeatMap(String movieName, String showTime) {
        char[] rows = {'A', 'B', 'C', 'D', 'E'};     // Salonun sira harflerini ve her siradaki koltuk sayisini tanimlar
        int cols = 10;

        // Harita basligini ve perde yazisini cikti verir
        System.out.println("\n--- Seat Map: " + movieName + " (" + showTime + ") ---");
        System.out.println("              [ SCREEN ]");

        // A'dan E'ye kadar her sira icin dongu kurar
        for (int r = 0; r < rows.length; r++) {
            System.out.print("Row " + rows[r] + ": ");   // Sira adini yazdirir
            // Siradaki 1'den 10'a kadar olan koltuklari gezer
            for (int c = 1; c <= cols; c++) {
                String seat = rows[r] + String.valueOf(c);    // Harf ile sayiyi birlestirip koltuk adini olusturur (A1, A2)
                // Koltuk doluysa [X], bossa [ ] yazar
                if (isSeatTaken(movieName, showTime, seat)) {
                    System.out.print("[X] ");
                } else {
                    System.out.print("[ ] ");
                }
            }
            System.out.println();
        }
        // Isaretlerin ne anlama geldigini altina yazar
        System.out.println("([X] = Occupied, [ ] = Available)");
    }

    // 3. Bileti iptal edip yigina atar ve siradaki musteriye haber verir
    public void cancelTicketAndNotifyQueue(int ticketId) {
        Ticket target = ticketList.findTicket(ticketId);    // Iptal edilecek bileti ID'sine gore listede arar
        if (target == null) {                              // Boyle bir bilet yoksa uyari verip metoddan cikar
            System.out.println("Ticket ID " + ticketId + " not found.");
            return;
        }

        // Bileti aktif bilet listesinden siler
        ticketList.removeTicket(ticketId);

        // Iptal bilgilerini ve o anki zamani tutan yeni bir iptal kaydi olusturur
        CancellationRecord record = new CancellationRecord(
                target.getTicketId(),
                target.getCustomerName(),
                System.currentTimeMillis()
        );
        // Olusturulan iptal kaydini stack'in en ustune ekler
        cancellationStack.push(record);
        System.out.println("Cancelled Ticket ID " + ticketId + " and added to CancellationStack.");

        // Bekleme kuyrugundaki ilk kisiyi FIFO mantigiyla cikarir
        SeatRequest nextWaiting = seatQueue.dequeue();

        // Kuyrukta bekleyen biri varsa bosalan koltugu ona onerir
        if (nextWaiting != null) {
            System.out.println("Seat " + target.getSeatNumber() + " is now free! Offered to waiting Customer ID: "
                    + nextWaiting.getCustomerId() + " (" + nextWaiting.getMovieName() + ")");
        } else {
            System.out.println("Seat " + target.getSeatNumber() + " is now free. No customers in waiting queue.");
        }
    }

    // 4. Stack'teki son iptali geri alip bileti tekrar aktif listeye ekler
    public void undoLastCancellation(String movieName, String seatNumber, String showTime) {
        // En son iptal edilen kaydi stack'in en ustunden ceker (LIFO)
        CancellationRecord last = cancellationStack.pop();

        // Stack bossa geri alinacak kayit yok deyip cikar
        if (last == null) {
            System.out.println("No cancellation record to undo.");
            return;
        }

        // Iptal kaydindaki ID ve isimle bileti tekrar olusturur
        Ticket restored = new Ticket(
                last.getTicketId(),
                last.getCustomerName(),
                movieName,
                seatNumber,
                showTime
        );
        // Geri alinan bileti tekrar aktif bilet listesine ekler
        addTicket(restored);
        System.out.println("Undo successful: Ticket ID " + last.getTicketId() + " restored to active list.");
    }
}