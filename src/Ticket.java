/*
  *  Name :        Nilsu Yıldız
  *  Student ID :  240444020
 */

public class Ticket {
    private int ticketId;
    private String customerName;
    private String movieTitle;
    private String seatNumber;
    private String showTime;  // Format: HH:mm (e.g. , "20.30")

    public Ticket(int ticketId, String customerName, String movieTitle, String seatNumber, String showTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.movieTitle = movieTitle;
        this.seatNumber = seatNumber;
        this.showTime = showTime;
    }
    public int getTicketId() {
        return ticketId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getShowTime() {
        return showTime;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public void setShowTime(String showTime) {
        this.showTime = showTime;
    }

    // Convert HH:mm to minutes.
    public int getShowTimeInMinutes() {
        if (showTime == null || !showTime.contains(":")) {
            return Integer.MAX_VALUE;
        }
        String[] parts = showTime.split(":");
        int hours = Integer.parseInt(parts[0].trim());
        int minutes = Integer.parseInt(parts[1].trim());
        return hours * 60 + minutes;
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId
                + " | Movie: " + movieTitle
                + " | Showtime: " + showTime
                + " | Seat: " + seatNumber
                + " | Customer: " + customerName;
    }
}
