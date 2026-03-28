import javax.swing.JOptionPane;

public class guijava {
    public static void main(String[] args) {

        // Menampilkan dialog input
        String pelajaran = JOptionPane.showInputDialog(
            null,
            "Anda sedang belajar apa?",
            "Input",
            JOptionPane.QUESTION_MESSAGE);

        if (pelajaran != null && !pelajaran.isEmpty()) {

            JOptionPane.showMessageDialog(
                null,
                "Belajar " + pelajaran + " sangat mudah",
                "Message",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
