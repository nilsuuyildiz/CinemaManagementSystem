/*
 *  Name:        Nilsu Yıldız
 *  Student ID:  240444020
 */

// Iptal edilen biletlerin LIFO ile yoneten Stack sinifi
public class CancellationStack {

    // Yigindaki her bir dugumu temsil eden ic sinif
    class Node {
        CancellationRecord data;  // Bu dugumun icindeki iptal kaydi nesnesi
        Node next;               // Yiginda bu dugumun hemen altindaki dugumu gosteren referans

        // Yeni bir dugum olusturulurken calisan constructor
        Node (CancellationRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;    // Yiginin en tepesindeki (LIFO olan) dugum
    private int count;  // Yiginda o an kaç tane iptalin oldugunu tutan sayac

    // Bos bir CancellationStack olusturuldugunda calisan constructor
    public CancellationStack() {
        this.top = null;
        this.count = 0;
    }

    public boolean isEmpty() {
        return top == null;
    }

    // Yiginin en tepesine (top) yeni bir iptal kaydi ekler - O(1)
    public void push(CancellationRecord record) {
        if(record == null) {
            return;
        }

        Node newNode = new Node(record);  // Node sinifindan yeni bir nesne olusturup icine disaridan gonderdigim nesneyi koyar  (instance olusturdum)
        newNode.next = top;              // Yeni dugumun altina (next), su anki tepe dugumunu (top) baglar
        top = newNode;                  // Artık en tepeye yeni eklenen dugum olduğu icin top isaretcisini ona kaydirir ve bu satirin ustteki satirdan sonra olmasi lazim yoksa eski top kaybolur
        count++;
    }

    // Yiginin en tepesindeki kaydi cikarir ve geri dondurur - O(1)
    public CancellationRecord pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow");
            return null;
        }

        CancellationRecord removed = top.data;  // Yigindan cikarmadan once en tepedeki kaydi kaybetmemek icin gecici degiskende saklariz
        top = top.next;                        // top isaretcisini bir alttaki dugume kaydir, eski tepe dugumu yigindan cıkarilir
        count--;
        return removed;
    }

    // Yiginin en tepesindeki kaydi silmeden goruntuler - O(1)
    public CancellationRecord peek() {
        if(isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }
        return top.data;
    }

    // Yiginda su an bulunan toplam iptal kaydi sayisini O(1) surede dondurur
    public int size() {
        return count;
    }

    // Yigindaki tum iptal kayitlarini en yeni iptalden yani en tepeden en alta dogru konsola yazdirir
    public void printStack() {
        if(isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        Node currNode = top;                       // Yazdirmaya yiginin en tepesindeki dugumden baslar
        while(currNode != null) {                 // Yiginin en altina (null) ulasana kadar dugumleri sirayla gezer
            System.out.println(currNode.data);   // CancellationRecord icindeki toString() metodunu kullanarak alt alta yazdirir
            currNode = currNode.next;
        }
    }
}
