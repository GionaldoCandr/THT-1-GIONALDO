import java.util.Scanner;

public class tht {
   public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        
            System.out.println("=====SISTEM LOGICAL FAST SEND========");
               
                System.out.print("Masukkan Nama Klien :");
                    String nama = input.nextLine();

                System.out.print("Masukkan Berat (kg) :" );
                    float berat = input.nextFloat();

                System.out.print("Masukkan Jarak (km) :");
                    int jarak = input.nextInt(); 
                
                System.out.print("Masukkan Jumlah Box :");
                    int jumlah = input.nextInt();


            System.out.print("=======RESI PENGIRIMAN=======");
            
            
            int sisaTruk = jumlah % 150;
            int truk = (jumlah - sisaTruk) / 150;
    
                System.out.print("\nKlien :" + nama );
                System.out.print("\nTotal Box :" + jumlah);
                System.out.print("\nKebutuhan Armada:"   
                                +  "[" + truk + "] Truk penuh \n"
                                +  "[" + sisaTruk + "} Box via Pikap ");

            int menit = jarak % 60;
            int jam = (jarak - menit )/60;
                System.out.print( "\nEstimasi Waktu: " 
                    + "[" + jam + "] Jam \n "
                    + "[" + menit + "] Menit \n"
                 );

            System.out.print("\n===== RINCIAN BIAYA =====");

            int tJarak = 15000;
            int tBerat = 5500;    

            double dasarBiaya = (tJarak * jarak ) + (tBerat * berat);
            double  asuransi = dasarBiaya * 0.035 ;

            
        
            System.out.print( "\nDasar Biaya:  Rp[" + dasarBiaya + "]" );
            System.out.print ("\nAsuransi(3.5%) : RP[" + asuransi + "]");
            System.out.print ("\n--------------------------------------");
            System.out.print ("\nTOTAL BAYAR : RP[" + (dasarBiaya+asuransi) +"]") ;
            System.out.print ("\n=========================================================");

                 


    }
}