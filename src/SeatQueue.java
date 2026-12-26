/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

// Koltuk bekleyen kisilerin taleplerini FIFO (ilk giren ilk cıkar) mantigiyla yoneten bagli liste tabanli kuyruk sinifi
public class SeatQueue {

    class  Node {           // Kuyruktaki her bir dugumu temsil eden ic sinif
        SeatRequest data;  // Bu dugumun icinde saklanan koltuk bekleme talebinin nesnesi
        Node next;        // Kuyrukta bu dugumden hemen sonra gelen dugumu gosteren baglantı (referans)

        Node(SeatRequest data) {  // Yeni bir dugum olusturulurken calisan constructor
            this.data  = data;   // Parametre olarak gelen talebi bu dugumun verisine atar
            next  = null;       // Yeni dugum kuyrugun sonuna eklenecegi icin arkasinda dugum olmaz
        }
    }

    private Node front, rear;  // front: kuyrugun en onundeki (ilk cikacak) dugum; rear: en arkasindaki (son eklenen) dugum
    private int count;  // Kuyrukta o an kac tane bekleme talebi oldugunu tutan sayac

    public SeatQueue() {  // Bos bir SeatQueue olusturuldugunda calisan constructor
        front = rear = null;
        count = 0;
    }

    public boolean isEmpty() {
        return front == null && rear == null; // Hem front hem rear null ise kuyruk bostur (true), degilse doludur (false)
    }

    public void enqueue(SeatRequest request) {  // Kuyrugun sonuna (rear) yeni bir koltuk talebi ekler
        if (request == null) {  // Gonderilen talep nesnesi bossa (null) hatalı veri eklememek icin metottan çık
            return;
        }

        Node newNode = new Node(request);

        if (rear == null) {
            front = rear = newNode;  // Kuyruktaki ilk ve tek eleman oldugu icin hem front hem rear bu dugumu gosterir
            count++;
            return;
        }

        rear.next = newNode;  // Kuyruk bos degilse mevcut son dugumun (rear) arkasina yeni dugumu bagla
        rear = newNode;      // Artık en sondaki dugum yeni eklenen dugum oldugu için rear isaretcisini ona kaydır
        count++;
    }

    public SeatRequest dequeue() {  // Kuyrugun en basindaki (ilk siradaki) talebi kuyruktan cikarir ve geri dondurur
        if (isEmpty()) {           // Kuyruk bossa cikarilacak eleman olmadigi icin uyari verip null don
            System.out.println("Queue Underflow");
            return null;
        }

        SeatRequest removed = front.data;  // Kuyruktan cikarmadan once en bastaki talebi kaybetmemek icin gecici degiskende sakla
        front = front.next;               // front isaretcisini bir sonraki dugume kaydır (eski ilk dugum kuyruktan koparilir)

        if  (front == null) {            // Eger son kalan elemani da cıkardıysak front null olmustur; rear i da null yaparak tutarliligi koru
            rear = null;
        }

        count--;
        return removed;
    }

    public SeatRequest getFront() {   // Kuyrugun en basındaki talebi silmeden (cikarmadan) goruntuler
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }
        return front.data;    // En ondeki dugumun icindeki SeatRequest nesnesini dondur
    }

    public SeatRequest getRear() {      // Kuyrugun en sonundaki talebi silmeden goruntuler
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }
        return rear.data; // En arkadaki dugumun icindeki SeatRequest nesnesini dondur
    }

    public int size() {  // Kuyrukta su an bekleyen toplam talep sayisini O(1) surede dondurur
        return count;
    }

    public void printQueue() {  // Kuyruktaki tum bekleme taleplerini onden (front) arkaya (rear) dogru konsola yazdirir
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        Node currNode = front;                  // Yazdirmaya kuyrugun en onundeki dugumden basla
        while (currNode != null) {             // Kuyrugun sonuna (null) ulasana kadar dugumleri sirayla gez
            System.out.println(currNode.data);  // SeatRequest icindeki toString() metodunu kullanarak ekrana bas
            currNode = currNode.next;        // Bir sonraki dugume ilerle
        }
    }
}
