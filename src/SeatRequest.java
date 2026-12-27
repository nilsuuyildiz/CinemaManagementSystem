/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

// Koltugu belli olmayan birinin bekleme talebinin bilgileri icin olusturulmus sinif
public class SeatRequest {
    private int customerId;      // Koltuk talep eden birinin ID numarası
    private String movieName;   // Koltuk beklenilen filmin adi
    private long requestTime;  // Talep olusturulma zamani (degerler milisaniye cinsinden oldugu icin long kullandim)

    // Gelen parametreleri sinifa set etmek icin yaptim
    public SeatRequest(int customerId, String movieName, long requestTime) {
        this.customerId = customerId;
        this.movieName = movieName;
        this.requestTime = requestTime;
    }

    // Burdaki 3 getter metodunun amaci yazilan degiskeni diger siniflardan okuyabilmek
    public int getCustomerId() {
        return customerId;
    }

    public String getMovieName() {
        return movieName;
    }

    public long getRequestTime() {
        return requestTime;
    }

    // Object sinifindan alinan toString() metodunu ozellestirdim
    @Override
    public String toString() {
        return "Customer ID: " + customerId + " | Movie Name: " + movieName + " | Request Time: " + requestTime;
    }
}
