    import java.text.NumberFormat;
    public class Gaji {
        public static void main(String[] args) {
    long[] Gaji_seluruh = {5000000, 6500000, 9500000};
    NumberFormat formatter = NumberFormat.getInstance();
    double[] Persen_lembur = {0.3, 0.32, 0.34, 0.36, 0.38};
    
   for ( int i = 0; i < Gaji_seluruh.length; i++) {
        if (Gaji_seluruh[i] * Persen_lembur[0] > 0) {
            long total = Gaji_seluruh[i]+ (long)(Gaji_seluruh[i] * Persen_lembur[0]);
            long total2 = (long)(Gaji_seluruh[i] * Persen_lembur[0]);
            System.out.println("Gaji Karyawan Golongan " + (char)('A' + i) + " mendapatkan bonus atas Lembur 1 jam sebesar 30% yaitu Rp " + formatter.format(total2));
            System.out.println("Gaji Karyawan Golongan " + (char)('A' + i) + " total gaji setelah lembur 1 jam yaitu Rp " + formatter.format(total));
        }
        if (Gaji_seluruh[i] * Persen_lembur[1] > 0) {
            long total = Gaji_seluruh[i]+ (long)(Gaji_seluruh[i] * Persen_lembur[1]);
            long total3 = (long)(Gaji_seluruh[i] * Persen_lembur[1]);
            System.out.println("Gaji Karyawan Golongan " + (char)('A' + i) + " mendapatkan bonus atas Lembur 2 jam sebesar 32% yaitu Rp " + formatter.format(total3));
            System.out.println("Gaji Karyawan Golongan " + (char)('A' + i) + " total gaji setelah lembur 2 jam yaitu Rp " + formatter.format(total));
        } 
        if (Gaji_seluruh[i] * Persen_lembur[2] > 0) {
            long total = Gaji_seluruh[i]+ (long)(Gaji_seluruh[i] * Persen_lembur[2]);
            long total4 = (long)(Gaji_seluruh[i] * Persen_lembur[2]);
            System.out.println("Gaji Karyawan Golongan " + (char)('A' + i) + " mendapatkan bonus atas Lembur 3 jam sebesar 34% yaitu Rp " + formatter.format(total4));
            System.out.println("Gaji Karyawan Golongan " + (char)('A' + i) + " total gaji setelah lembur 3 jam yaitu Rp " + formatter.format(total));
        }
        if (Gaji_seluruh[i] * Persen_lembur[3] > 0) {
            long total = Gaji_seluruh[i]+ (long)(Gaji_seluruh[i] * Persen_lembur[3]);
            long total5 = (long)(Gaji_seluruh[i] * Persen_lembur[3]);
            System.out.println("Gaji Karyawan Golongan " + (char)('A' + i) + " mendapatkan bonus atas Lembur 4 jam sebesar 36% yaitu Rp " + formatter.format(total5));
            System.out.println("Gaji Karyawan Golongan " + (char)('A' + i) + " total gaji setelah lembur 4 jam yaitu Rp " + formatter.format(total));
        }
         if (Gaji_seluruh[i] * Persen_lembur[4] > 0) {
            long total = Gaji_seluruh[i]+ (long)(Gaji_seluruh[i] * Persen_lembur[4]);
            long total6 = (long)(Gaji_seluruh[i] * Persen_lembur[4]);
            System.out.println("Gaji Karyawan Golongan " + (char)('A' + i) + " mendapatkan bonus atas Lembur diatas 5 jam sebesar 38% yaitu Rp " + formatter.format(total6));
            System.out.println("Gaji Karyawan Golongan " + (char)('A' + i) + " total gaji setelah lembur 5 jam yaitu Rp " + formatter.format(total));
        }
    }
}   
}

