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

    public void addTicket(Ticket ticket) {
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
}