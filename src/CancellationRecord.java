/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

//Iptal kaydinin bilgilerini tutan model sinif
public class CancellationRecord {
    private int ticketId;             // Iptal edilen biletin benzersiz ID numarasi
    private String customerName;     // Biletleri iptal eden kisinin adi
    private long cancellationTime;  // Iptal isleminin gerceklestigi zaman damgasi (milisaniye cinsinden timestamp)

    // Yeni bir CancellationRecord nesnesi olusturulurken calisan constructor
    public CancellationRecord(int ticketId, String customerName, long cancellationTime) {
        this.ticketId = ticketId;                    // Parametreden gelen bilet ID'sini bu nesnenin kendi alanina atar
        this.customerName = customerName;           // Parametreden gelen kisi adini bu nesnenin kendi alanina atar
        this.cancellationTime = cancellationTime;  // Parametreden gelen iptal zamanini bu nesnenin kendi alanina atar
    }

    public int getTicketId() {  // private olan ticketId bilgisini disaridan okumak icin getter metodu
        return ticketId;       // Iptal edilen biletin ID'sini geri dondurur
    }

    public String getCustomerName() {  // private olan customerName bilgisini disaridan okumak icin getter metodu
        return customerName;          // Bileti iptal eden kisinin adini geri dondurur
    }

    public long getCancellationTime() {  // private olan cancellationTime bilgisini disaridan okumak icin getter metodu
        return cancellationTime;        // Iptal zaman damgasını geri dondurur
    }

    // Object sinifindan miras alinan toString() metodunu ozellestirildigini bildirir
    @Override
    public String toString() {
        return "Ticket ID: " + ticketId + " | Customer Name: " + customerName + " | Cancellation Time: " + cancellationTime;
    }
}


