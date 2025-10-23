public class  MataPelajaran {
    public static void main(String[] args) {
        String[] pelajaran = {
            "Matematika",
            "Bahasa Indonesia",
            "Ipa",
            "Ips",
            "Pendidikan Pancasila"
        };

        System.out.println("Daftar Mata Pelajaran");
        for (int i =0; i< pelajaran.length; i++) {
            System.out.println((i + i) + "." + pelajaran[i]);
        }
    }
}
