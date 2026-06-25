import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SIMULASI INPUT DATA DOSEN (TEACHER) ===");
        System.out.print("Masukkan nama Dosen: ");
        String teacherName = input.nextLine();
        System.out.print("Masukkan alamat Dosen: ");
        String teacherAddress = input.nextLine();

        Teacher teacher = new Teacher(teacherName, teacherAddress);

        // Simulasi tambah mata kuliah yang diampu
        System.out.print("Berapa banyak mata kuliah yang ingin diampu? ");
        int countT = input.nextInt();
        input.nextLine(); // membersihkan buffer newline

        for (int i = 1; i <= countT; i++) {
            System.out.print("Masukkan nama mata kuliah ke-" + i + ": ");
            String matkul = input.nextLine();
            if (teacher.addCourse(matkul)) {
                System.out.println("-> Berhasil menambahkan mata kuliah.");
            } else {
                System.out.println("-> Gagal! Mata kuliah '" + matkul + "' sudah ada.");
            }
        }

        System.out.println("\n=== SIMULASI INPUT DATA MAHASISWA (STUDENT) ===");
        System.out.print("Masukkan nama Mahasiswa: ");
        String studentName = input.nextLine();
        System.out.print("Masukkan alamat Mahasiswa: ");
        String studentAddress = input.nextLine();

        Student student = new Student(studentName, studentAddress);

        // Simulasi tambah nilai mata kuliah mahasiswa
        System.out.print("Berapa banyak mata kuliah yang diambil mahasiswa? ");
        int countS = input.nextInt();
        input.nextLine(); 

        for (int i = 1; i <= countS; i++) {
            System.out.print("Nama mata kuliah ke-" + i + ": ");
            String matkulS = input.nextLine();
            System.out.print("Nilai untuk " + matkulS + ": ");
            int grade = input.nextInt();
            input.nextLine(); 
            
            student.addCourseGrade(matkulS, grade);
        }

        // --- OUTPUT HASIL SIMULASI ---
        System.out.println("\n=================================");
        System.out.println("        RINGKASAN DATA          ");
        System.out.println("=================================");
        
        System.out.println(teacher.toString());
        System.out.println("Daftar Mata Kuliah diampu:");
        teacher.printCourses();

        System.out.println();

        System.out.println(student.toString());
        System.out.println("Daftar Nilai:");
        student.printGrades();
        System.out.printf("Rata-rata Nilai: %.2f\n", student.getAverageGrade());
        
        // Contoh demonstrasi validasi method removeCourse pada Teacher
        System.out.println("\n--- Demo Pengujian Method Hapus (Teacher) ---");
        System.out.print("Masukkan mata kuliah yang ingin dihapus dari Dosen: ");
        String courseToRemove = input.nextLine();
        if (teacher.removeCourse(courseToRemove)) {
            System.out.println("-> Berhasil menghapus mata kuliah: " + courseToRemove);
        } else {
            System.out.println("-> Gagal! Mata kuliah '" + courseToRemove + "' tidak ditemukan.");
        }
        
        System.out.println("Daftar terbaru Mata Kuliah diampu:");
        teacher.printCourses();

        input.close();
    }
}