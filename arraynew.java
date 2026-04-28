import java.util.Scanner;

public class arraynew {
    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    String jawab = "";
    String[] kategori= new String[0];
    int [] harga = new int[0], subtotal= new int[0];
    int total =0, jmlTiket =0, menu=0, jumlahData =0;
    do {
       System.out.println("\nPemesanan Tiket Surabaya Zoo");
       System.out.println("1. Input kategori dan harga");
       System.out.println("2. Input jumlah beli");
       System.out.println("3. Hitung total");
       System.out.println("4. Keluar program"); 
       System.out.print("Pilih menu : ");
       menu = sc.nextInt();

       // percabangan menu
       switch (menu) {
        case 1:
            System.out.print("Berapa jumlah data : ");
            jumlahData = sc.nextInt();

            sc.nextLine();

            kategori = new String[jumlahData];
            harga = new int[jumlahData];

            // input output array menggunakan loop (for)
            // indeks array harus dimulai dari 0
            for (int i = 0; i <kategori.length ; i++) {
            System.out.print("Input kategori : "); 
            kategori[i] = sc.nextLine();
            System.out.print("Input harga : ");
            harga[i] = sc.nextInt();
            sc.nextLine();
            System.out.println();
            
            }

            //output
            for (int i = 0; i < harga.length; i++) {
                System.out.println("Kategori ke-"+(i+1)+" : "+ kategori[i]);
                System.out.println("Harga ke-"+(i+1)+" : "+harga[i]);
                
            }
            break;
        case 2:

                for (int i = 0; i < kategori.length; i++) {
                    System.out.print("\nMasukkan jumlah tiket ke- "+kategori[i]+" : ");
                    jmlTiket = sc.nextInt();
                    sc.nextLine();
                    System.out.println();
                    total = total + harga[i]*jmlTiket;
                    System.out.print("Tambah kategori (Y/N)");
                    jawab = sc.next();
 
                    if (jawab.equalsIgnoreCase("y")) {
                         menu =1;   
                    } else {
                        break;
                     }
                }
                
            break;
        case 3:
            System.out.print("\nTotal bayar = "+ total);
            System.out.println();
            break;
        case 4:
            System.exit(0);
            break;
       }
    } while (true);
   } 

   
    }

