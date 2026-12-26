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

        Node(Ticket data) {  //Constructor
            this.data = data;
            this.next = null;
        }
    }

    private Node head;  // Bagli listenin basindaki dugumu gosteren isaretci

    public TicketList() {  // Bos bir TicketList olusturuldugunda calisan constructor
        this.head = null;
    }

    public boolean isEmpty() {  // Listenin tamamen bos olup olmadigina bakar - O(1)
        return head == null;
    }

    public void addTicket(Ticket ticket) {  // Listeye bilet eklemesi yapar
        if (ticket == null) {
            return;
        }

        Node newNode = new Node(ticket);  // Gelen bileti icine alarak yeni bir dugum olusturur

        if (head == null) {  // Eger liste bossa, yeni dugum dogrudan listede head olur
            head = newNode;
            return;
        }

        Node currNode = head;  // Liste bos degilse son dugume kadar ilerlenir
        while (currNode.next != null) {
            currNode = currNode.next;
        }

        currNode.next = newNode;  // Son dugumun next baglantisina yeni dugumu eklenir
    }

    public boolean removeTicket(int id) {  // Verilen ticketId degerine sahip bileti listeden siler - O(n)
        Node currNode = head;
        Node prev = null;

        if (currNode != null && currNode.data.getTicketId() == id) {  // Silinecek bilet listenin head kısmındaysa
            head = currNode.next;
            System.out.println("Ticket ID " + id + " found and deleted.");
            return true;
        }

        while (currNode != null && currNode.data.getTicketId() != id) {  // Silinecek bilet ortada veya sondaysa, ID eslesene kadar listede ilerlenir
            prev = currNode;  // Bir sonraki adima gecmeden once mevcut dugumu prev olarak sakla
            currNode = currNode.next;
        }

        if (currNode != null) {  // Eger bilet bulunduysa currNode null degildir ve aradaki dugumu listeden koparır
            prev.next = currNode.next;  // Onceki dugumu silinen dugumun sonrasina bagladım
            System.out.println("Ticket ID " + id + " found and deleted.");
            return true;
        }

        System.out.println("Ticket ID " + id + " not found.");
        return false;
    }

    public Ticket findTicket(int id) {  // Verilen ticketId degerine sahip bileti arar ve bulursa bileti dondurur - O(n)
        Node currNode = head;

        while (currNode != null) {  // Listede null kismina ulasana kadar dugumleri sirayla gezer
            if (currNode.data.getTicketId() == id) {
                return currNode.data;
            }
            currNode = currNode.next;  // Eslesmediyse bir sonraki dugume gecer
        }
        return null;
    }

    public int getCount() {  // Listede bulunan aktif bilet sayisini hesaplar ve dondurur - O(n)
        Node currNode = head;
        int count = 0;

        while (currNode != null) {  // Listenin sonuna kadar her dugumde sayaci 1 artirir
            count++;
            currNode = currNode.next;
        }

        return count;
    }

    public int size() {  // Diger siniflarla uyumlu olmasi icin toplam bilet sayisini dondurur
        return getCount();
    }

    // Bagli listedeki tum biletleri siralamak icin standart diziye aktarir - O(n)
    public Ticket[] toArray() {  // Linked listte dogrudan indeks olmadigi icin indeksle siralama yapabilmek, orijinal listenin sirasini bozmamak ve encapsulation'i korumak icin ekledim
        Ticket[] ticketArray = new Ticket[getCount()];  //Listedeki bilet sayisi kadar boyutta dizi olusturur
        Node currNode = head;
        int index = 0;

        while (currNode != null) {  // Listedeki null'a ulaşana kadar biletleri diziye kopyalar
            ticketArray[index] = currNode.data;
            currNode = currNode.next;
            index++;
        }

        return ticketArray;
    }

    public void printList() {  // Listedeki tum aktif biletleri bastan sona yazdirir - O(n)
        if (isEmpty()) {
            System.out.println("Ticket list is empty");
            return;
        }

        Node currNode = head;  // Yazdirmaya listenin head inden baslatir

        while (currNode != null) {  // Listede null kismina ulasana kadar tum biletleri alt alta yazdirir
            System.out.println(currNode.data);  // Ticket icindeki toString() metodunu kullanarak yazdirir
            currNode = currNode.next;
        }
    }
}
