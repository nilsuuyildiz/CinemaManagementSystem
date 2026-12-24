/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

//Singly link list
public class TicketList {

    // Bagli listedeki her bir dugumu temsil eden ic sinif
    class Node {
        Ticket data; // Dugumun icinde saklanan bilet nesnesi
        Node next;  // Referans yani kendinden sonraki gelen dugumu gosteren baglanti

        Node(Ticket d) {  //Constructor
            data = d;
            next = null;
        }
    }

    Node head;  // Listenin ilk dugumu tutan referans

    public TicketList() {  // Bos bir TicketList olusturuldugunda calisan constructor
        head = null;
    }

    public boolean isEmpty() {  // Liste bos mu degil mi ona bakar
        return head == null;
    }

    public boolean addTicket(Ticket data) {  // Listeye yeni bilet ekler
        if (data == null) {
            return false;
        }
        if (findTicket(data.getTicketId()) != null) {  // Ayni ticketId ile listede zaten kayitli bir bilet varsa ekleme yapmaz
            return false;
        }
        if (isSeatTaken(data.getMovieTitle(), data.getShowTime(), data.getSeatNumber())) { // Ayni film, ayni seans ve ayni koltuk zaten alınmıssa ikinci defa satmaz
            return false;
        }

        Node newNode = new Node(data);  // Yeni bir instance olusturur

        if (head == null) { // Eger liste tamamen bossa
            head = newNode; // Yeni dugumu dogrudan listenin ilk elemani yap
        }else {
            // Eger liste bos degilse son dugumu bulmak icin bastan baslayacak gecici isaretci olustur
            Node last = head;
            while (last.next != null) { // Bir sonraki dugumu null olmadıgı surece ilerle
                last = last.next;
            }
            last.next = newNode;  // Dongu bittiginde last en sondaki dugumdur; arkasina yeni dugumu bagla
        }
        return true;
    }

    // Verilen ID'ye sahip bileti listeden siler ve silinen Ticket nesnesini geri dondurur
    public Ticket removeTicket(int key) {
        // currNode su an baktigimiz dugumu, prev ise bir onceki dugumu tutar
        Node currNode = head, prev = null;

        if (currNode != null && currNode.data.getTicketId() == key) {  // Eger silinecek ID ilk dugumdeyse
            Ticket removed = currNode.data;   // Silmeden önce bileti kaybetmemek için degiskende sakla
            head = currNode.next;            // head i ikinci dugume kaydır
            return removed;                 // Silinen bileti geri dondur
        }

        while (currNode != null && currNode.data.getTicketId() != key) {  // Silinecek ID basta degilse aranan ID yi bulana kadar ilerle
            prev = currNode;  // İlerlemeden once su anki dugumu "onceki" olarak kaydet
            currNode = currNode.next;  // Su anki dugumu bir adım ileri tası
        }

        if (currNode != null) {  // Dongu bittiginde currNode null degilse aranan ID dugumu bulundu demektir
            Ticket removed = currNode.data;  // Silinecek bileti degiskende sakla
            prev.next = currNode.next;      // Onceki dugumu, silineni atlayip bir sonrakine bagla
            return removed;                // Silinen bileti geri dondur
        }
        return null;  // Eger null olduysa aranan ID listede hic bulunmamistir
    }

    public Ticket findTicket(int key) {  // Verilen ID ye sahip bileti arar
        Node current = head;
        while (current != null) {
            if (current.data.getTicketId() == key) {  // Bu dugumdeki biletin ID si aranan key ile eslesiyor mu kontrol eder
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public boolean isSeatTaken(String movieTitle, String showTime, String seatNumber) {  // Belirli bir film, seans saati ve koltugun daha once alinip alinmadigini kontrol eder
        Node current = head;
        while (current != null) {
            if (current.data.getMovieTitle().equalsIgnoreCase(movieTitle)
                    && current.data.getMovieTitle().equalsIgnoreCase(movieTitle)
                    && current.data.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void printList() {
        if (isEmpty()) {
            System.out.println("No active reservations.");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.println(currNode.data);  // Ticket sinifindaki toString() metodunu ekrana basar
            currNode = currNode.next;
        }
    }

    // Listede toplam kac tane bilet oldugunu sayıp dondurur
    public int getCount() {
        Node temp = head;
        int count = 0;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }
}
