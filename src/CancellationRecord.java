/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

// Iptal kaydinin bilgilerini tutan model sinif
public class CancellationRecord {
    private int ticketId;             // Iptal edilen biletin ID numarasi
    private String customerName;     // Biletleri iptal eden kisinin adi
    private long cancellationTime;  // Iptal isleminin gerceklestigi zaman (milisaniye cinsinden)

    // Yeni bir CancellationRecord nesnesi olusturulurken calisan constructor
    public CancellationRecord(int ticketId, String customerName, long cancellationTime) {
        this.ticketId = ticketId;                    // Parametreden gelen bilet ID'sini yeni nesneye atar
        this.customerName = customerName;           // Parametreden gelen kisi adini yeni nesneye atar
        this.cancellationTime = cancellationTime;  // Parametreden gelen iptal zamanini yeni nesneye atar
    }

    // Burdaki 3 getter metodu, private olan degiskenlerin disaridan okunabilmesini saglar
    public int getTicketId() {
        return ticketId;       // Iptal edilen biletin ID sini geri dondurur
    }

    public String getCustomerName() {
        return customerName;          // Bileti iptal eden kisinin adini geri dondurur
    }

    public long getCancellationTime() {
        return cancellationTime;        // Iptal zamani geri dondurur
    }

    // Object sinifindan alinan toString() metodunu ozellestirdim
    @Override
    public String toString() {
        return "Ticket ID: " + ticketId + " | Customer Name: " + customerName + " | Cancellation Time: " + cancellationTime;
    }
}


