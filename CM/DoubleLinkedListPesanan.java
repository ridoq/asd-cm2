package CM;

public class DoubleLinkedListPesanan {
    NodePesanan head, tail;

    public boolean isEmpty() {
        return head == null;
    }

    public void tambahPesanan(Pesanan p) {
        if (isEmpty()) {
            head = tail = new NodePesanan(null, p, null);
        } else {
            NodePesanan newNode = new NodePesanan(tail, p, null);
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void sortPesanan() {
        if (isEmpty() || head.next == null) {
            return; 
        }
        boolean swapped;
        do {
            swapped = false;
            NodePesanan current = head;
            while (current.next != null) {
                if (current.pesanan.namaPesanan.compareToIgnoreCase(current.next.pesanan.namaPesanan) > 0) {
                    
                    Pesanan temp = current.pesanan;
                    current.pesanan = current.next.pesanan;
                    current.next.pesanan = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    
    public void laporanPesanan() {
        System.out.println("=============================================");
        System.out.println("LAPORAN PESANAN (URUT NAMA PESANAN)");
        System.out.println("=============================================");
        if (isEmpty()) {
            System.out.println("Belum ada pesanan masuk.");
            return;
        }

        sortPesanan(); 

        System.out.printf("%-15s %-20s %-15s\n", "Kode Pesanan", "Nama Pesanan", "Harga");
        NodePesanan current = head;
        int totalPendapatan = 0;
        
        while (current != null) {
            System.out.printf("%-15d %-20s %-15d\n", current.pesanan.kodePesanan, current.pesanan.namaPesanan, current.pesanan.harga);
            totalPendapatan += current.pesanan.harga; 
            current = current.next;
        }
        System.out.println("=============================================");
        System.out.println("TOTAL PENDAPATAN: Rp " + totalPendapatan);
    }
}
