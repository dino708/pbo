import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class Frame extends JFrame {
    private User user;
    private DefaultListModel<Task> listModel;
    private JList<Task> taskJList;

    public Frame() {
        user = new User("User GUI");
        listModel = new DefaultListModel<>();
        taskJList = new JList<>(listModel);

        setTitle("To Do List App");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnAdd = new JButton("Tambah Tugas");
        JButton btnDone = new JButton("Tandai Selesai");
        JButton btnFilter = new JButton("Filter Belum Selesai");

        JPanel panelButton = new JPanel();
        panelButton.add(btnAdd);
        panelButton.add(btnDone);
        panelButton.add(btnFilter);

        add(new JScrollPane(taskJList), BorderLayout.CENTER);
        add(panelButton, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> showAddDialog());
        btnDone.addActionListener(e -> markTaskDone());
        btnFilter.addActionListener(e -> filterBelumSelesai());
    }

    private void showAddDialog() {
        String[] pilihan = {"Perkuliahan", "Pekerjaan", "Pribadi"};
        String jenis = (String) JOptionPane.showInputDialog(
                this,
                "Pilih Jenis Tugas",
                "Tambah Tugas",
                JOptionPane.PLAIN_MESSAGE,
                null,
                pilihan,
                pilihan[0]
        );

        if (jenis == null) return;

        String judul = JOptionPane.showInputDialog("Judul:");
        String desk = JOptionPane.showInputDialog("Deskripsi:");
        String deadlineStr = JOptionPane.showInputDialog("Deadline (yyyy-mm-dd):");
        LocalDate deadline = LocalDate.parse(deadlineStr);

        Task task = null;

        if (jenis.equals("Perkuliahan")) {
            String mk = JOptionPane.showInputDialog("Mata Kuliah:");
            task = new AcademicTask(judul, desk, mk, deadline);
        } else if (jenis.equals("Pekerjaan")) {
            String pr = JOptionPane.showInputDialog("Perusahaan:");
            task = new WorkTask(judul, desk, pr, deadline);
        } else {
            task = new PersonalTask(judul, desk, deadline);
        }

        user.addTask(task);
        listModel.addElement(task);
    }

    private void markTaskDone() {
        Task task = taskJList.getSelectedValue();
        if (task != null) {
            task.markAsCompleted();
            taskJList.repaint();
        }
    }

    private void filterBelumSelesai() {
        listModel.clear();
        for (Task t : user.getTaskList()) {
            if (t.getStatus() == StatusTask.BELUM_SELESAI) {
                listModel.addElement(t);
            }
        }
    }
}
