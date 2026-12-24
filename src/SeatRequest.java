/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

// Koltugu belli olmayan birinin bekleme talebinin bilgileri
public class SeatRequest {
    private int customerId;  // Koltuk talep eden birinin ID numarası
    private String movieName; // Koltuk beklenilen filmin adi
    private long requestTime;  // Talebin olusturuldugu zaman (milisaniye cinsinden çok buyuk sayi tutabildigi için long kullandim)

    // Yeni bir SeatRequest nesensi olusturulurken calisan constructor
    public SeatRequest(int customerId, String movieName, long requestTime) {
        this.customerId = customerId; // Parametreden gelen customerId degerini bu nesnenin kendi alanina atar
        this.movieName = movieName;  // Parametreden gelen film adini bu nesnenin kendi alanina atar
        this.requestTime = requestTime;  // Parametreden gelen zamani bu nesnenin kendi alanina atar
    }

    // Burdaki 3 getter metodunun amaci: Yazilan degiskeni diger siniflardan okuyabilmek
    public int getCustomerId() {
        return customerId;
    }

    public String getMovieName() {
        return movieName;
    }

    public long getRequestTime() {
        return requestTime;
    }

    // toString() metodunu kendi formatimizla ozellestiririz
    @Override
    public String toString() {
        return "Customer ID: " + customerId + " | Movie Name: " + movieName + " | Request Time: " + requestTime;
    }
}
