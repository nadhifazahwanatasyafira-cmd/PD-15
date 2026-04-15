import java.util.Scanner;

public class loop {
    public static void main(String[] args) {
          /*    
          membuat program utk mneghitung sskm berdasarkan kegiatan dan poin sskm dari kegiatan yang diinputkan
          kegiatan bisa diinput hingga 5 data.

          output :
          bimbingan karir - 5 poin
          seminar ai - 3 poin
          total sskm = 8 poin
          
          */
         Scanner input = new Scanner (System.in);

         String namaKegiatan ="";
         int poin = 0,total =0;

         // pengulangan input data 5x
         // shortcut for >> fori+enter/tab

         for (int i = 1; i <= 5; i++) {
            // isi input 
            System.out.println("Data ke :" + i);
            System.out.print("Nama Kegiatan :");
            namaKegiatan = input.nextLine();
            System.out.print("Poin SSKM :");
            poin = input.nextInt();
            System.out.println();
            input.nextLine(); // resolve bug

            // hitung total 
            total += poin; // total = total + poin sskm
                            // 0 = 0+3
                            // 3 = 3+5
                            //dst
         }
          //output total SSKM
          System.out.println("Total :" + total);










        input.close();
          
    }
}
