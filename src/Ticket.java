/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

// Sinema biletinin bilgilerini tutan sinif
public class Ticket {
    private int ticketId;          // ID numarasi
    private String customerName;  // Alan kisinin adi
    private String movieName;    // Filmin adi
    private String seatNumber;  // Koltuk numarasi
    private String showTime;   // Filmin seans saati

    // Yeni bir Ticket nesnesi olusturulurken calisan constructor
    public Ticket(int ticketId, String customerName, String movieName, String seatNumber, String showTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.showTime = showTime;
    }

    public int getTicketId() {  // private olan degiskeni okumaya yarayan getter metodu
        return ticketId;
    }

    public String getCustomerName() {  // private olan degiskeni okumaya yarayan getter metodu
        return customerName;
    }

    public String getMovieName() {  // private olan degiskeni okumaya yarayan getter metodu
        return movieName;
    }

    public String getSeatNumber() {  // private olan degiskeni okumaya yarayan getter metodu
        return seatNumber;
    }

    public String getShowTime() {  // private olan degiskeni okumaya yarayan getter metodu
        return showTime;
    }

    public void setSeatNumber(String seatNumber) {  // Sonradan guncelleme yapabilmek icin setter metodu yazmamiz lazim
        this.seatNumber = seatNumber;
    }

    public void setShowTime(String showTime) {  // Sonradan guncelleme yapabilmek icin setter metodu yazmamiz lazim
        this.showTime = showTime;
    }

    // Siralama yaparken saatler karismasin diye hepsini toplam dakikaya ceviririz
    public int getShowTimeInMinutes() {
        if (showTime == null || !showTime.contains(":")) {
            return Integer.MAX_VALUE;   // Saat bos veya hatali girilirse siralamada en sona atar
        }
        String[] parts = showTime.split(":");                  // Saati ikiye boler
        // String deger aldigim icin bunlari en alt satırdaki islemi yapabilmek icin integer'a cevirmem lazim
        int hours = Integer.parseInt(parts[0].trim());              // Ilk parcayi integer'a cevirir
        int minutes = Integer.parseInt(parts[1].trim());           // Ikinci parcayı integer'a cevirir
        return hours * 60 + minutes;
    }

    // Object sinifindan alinan toString() metodunu ozellestirdim
    @Override
    public String toString() {
        return "Ticket ID: " + ticketId
                + " | Movie: " + movieName
                + " | Showtime: " + showTime
                + " | Seat: " + seatNumber
                + " | Customer: " + customerName;
    }
}
