/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

public class TicketList {

    private static class Node {
        Ticket data;
        Node next;

        Node(Ticket data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public TicketList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public boolean addTicket(Ticket ticket) {
        if (ticket == null) {
            return false;
        }
        if (findTicket(ticket.getTicketId()) != null) {
            return false;
        }
        if (isSeatTaken(ticket.getMovieTitle(), ticket.getShowTime(), ticket.getSeatNumber())) {
            return false;
        }

        Node newNode = new Node(ticket);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
        return true;
    }

    public Ticket removeTicket(int ticketId) {
        if (head == null) {
            return null;
        }

        if (head.data.getTicketId() == ticketId) {
            Ticket removed = head.data;
            head = head.next;
            if (head == null) {
                tail = null;
            }
            size--;
            return removed;
        }

        Node prev = head;
        Node current = head.next;

        while (current != null) {
            if (current.data.getTicketId() == ticketId) {
                Ticket removed = current.data;
                prev.next = current.next;
                if (current == tail) {
                    tail = prev;
                }
                size--;
                return removed;
            }
            prev = current;
            current = current.next;
        }

        return null;
    }

    public Ticket findTicket(int ticketId) {
        Node current = head;
        while (current != null) {
            if (current.data.getTicketId() == ticketId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean isSeatTaken(String movieTitle, String showTime, String seatNumber) {
        Node current = head;
        while (current != null) {
            Ticket t = current.data;
            if (t.getMovieTitle().equalsIgnoreCase(movieTitle)
                    && t.getShowTime().equalsIgnoreCase(showTime)
                    && t.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void listTickets() {
        if (head == null) {
            System.out.println("No active tickets.");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int getSize() {
        return size;
    }
}
