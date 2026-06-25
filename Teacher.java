public class Teacher extends Person {
    private int numCourses = 0;
    private String[] courses = new String[10]; // Batas maksimal contoh: 10 mata kuliah

    public Teacher(String name, String address) {
        super(name, address);
    }

    public boolean addCourse(String course) {
        // Cek apakah mata kuliah sudah ada
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                return false; // Return false jika sudah ada
            }
        }
        courses[numCourses] = course;
        numCourses++;
        return true;
    }

    public boolean removeCourse(String course) {
        int indexFound = -1;
        // Cari indeks mata kuliah yang ingin dihapus
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                indexFound = i;
                break;
            }
        }

        if (indexFound == -1) {
            return false; // Return false jika mata kuliah tidak ditemukan
        }

        // Geser sisa elemen array ke kiri untuk mengisi kekosongan
        for (int i = indexFound; i < numCourses - 1; i++) {
            courses[i] = courses[i + 1];
        }
        courses[numCourses - 1] = null; // Bersihkan slot terakhir
        numCourses--;
        return true;
    }

    public void printCourses() {
        if (numCourses == 0) {
            System.out.println("Belum mengampu mata kuliah apapun.");
            return;
        }
        for (int i = 0; i < numCourses; i++) {
            System.out.println("   - " + courses[i]);
        }
    }

    @Override
    public String toString() {
        return "Teacher: " + super.toString();
    }
}