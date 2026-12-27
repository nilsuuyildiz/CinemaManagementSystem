/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

// Koltuk bekleyen kisilerin taleplerini FIFO (ilk giren ilk cıkar) mantigiyla yoneten bagli liste ozellikli kuyruk sinifi
public class SeatQueue {

    // Kuyruktaki her bir dugumu temsil eden ic sinif
    class Node {
        SeatRequest data;            // Koltuk bekleme talep nesnesi
        Node next;                  // Kuyrukta bu dugumden hemen sonra gelen dugumu gosteren referans

        // Yeni bir dugum olusturulurken calisan constructor
        Node(SeatRequest data) {
            this.data = data;   // Parametre olarak gelen talebi bu dugumun verisine atar
            next = null;       // Yeni dugum kuyrugun sonuna eklenecegi icin arkasinda dugum olmaz
        }
    }

    private Node front, rear;  // front: en onundeki (ilk cikacak) dugum; rear: en arkasindaki (son eklenen) dugum
    private int count;        // Kuyrukta o an kac tane bekleme talebi oldugunu tutan sayac

    // Bos bir SeatQueue olusturuldugunda calisan constructor
    public SeatQueue() {
        front = rear = null;
        count = 0;
    }

    public boolean isEmpty() {
        return front == null && rear == null;   // Hem front hem rear null ise kuyruk bostur (true), degilse doludur (false)
    }

    // Kuyrugun sonuna (rear) yeni bir koltuk talebi ekler
    public void enqueue(SeatRequest request) {
        if (request == null) {  // Gonderilen talep nesnesi bossa (null) hatalı veri eklememek icin metottan çık
            return;
        }

        // Gelen koltuk talebini tutacak yeni bir nesne olusturdum
        Node newNode = new Node(request);

        if (rear == null) {
            front = rear = newNode;  // Kuyruktaki ilk ve tek eleman oldugu icin hem front hem rear bu dugumu gosterir
            count++;
            return;
        }

        rear.next = newNode;  // Kuyruk bos degilse mevcut son dugumun (rear) arkasina yeni dugumu baglar
        rear = newNode;      // Artık en sondaki dugum yeni eklenen dugum oldugu için rear isaretcisini ona kaydirir
        count++;
    }

    // Kuyrugun en basindaki (ilk siradaki) talebi kuyruktan cikarir ve geri dondurur
    public SeatRequest dequeue() {
        if (isEmpty()) {           // Kuyruk bossa cikarilacak eleman olmadigi icin uyari verip null doner
            System.out.println("Queue Underflow");
            return null;
        }

        SeatRequest removed = front.data;  // Kuyruktan cikarmadan once en bastaki talebi kaybetmemek icin gecici degiskende saklar
        front = front.next;               // front isaretcisini bir sonraki dugume kaydirir (eski ilk dugum kuyruktan koparilir)

        if (front == null) {            // Eger son kalan elemani da cikardiysak front null olmustur; rear'i da null yaparak tutarliligi korur
            rear = null;
        }

        count--;
        return removed;
    }

    // Kuyrugun en basındaki talebi silmeden goruntuler
    public SeatRequest getFront() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }
        return front.data;    // En ondeki dugumun icindeki SeatRequest nesnesini dondurur
    }

    // Kuyrugun en sonundaki talebi silmeden goruntuler
    public SeatRequest getRear() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }
        return rear.data;   // En arkadaki dugumun icindeki SeatRequest nesnesini dondurur
    }

    public int size() {  // Kuyrukta su an bekleyen toplam talep sayisini O(1) surede dondurur
        return count;
    }

    // Kuyruktaki tum bekleme taleplerini onden (front) arkaya (rear) dogru konsola yazdirir
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        Node currNode = front;                     // Yazdirmaya kuyrugun en onundeki dugumden baslar
        while (currNode != null) {                // Kuyrugun sonuna (null) ulasana kadar dugumleri sirayla gezer
            System.out.println(currNode.data);   // SeatRequest icindeki toString() metodunu kullanarak ekrana basar
            currNode = currNode.next;           // Bir sonraki dugume ilerler
        }
    }
}
