package view;

import model.Mahasiswa;
import service.MahasiswaService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainFrame extends JFrame {

    private JTextField txtNim, txtNama, txtJurusan;
    private JButton btnTambah, btnUpdate, btnDelete;
    private JTable table;
    private DefaultTableModel tableModel;

    private MahasiswaService service = new MahasiswaService();
    private int selectedIndex = -1;

    public MainFrame(){
        setTitle("CRUD Mahasiswa");
        setSize(1000, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new FlowLayout());
        setLayout(new BorderLayout());
        add(new JLabel("Aplikasi CRUD Mahasiswa "));

        // ===== FORM =====
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 5));

        panelForm.add(new JLabel("NIM"));
        txtNim = new JTextField();
        panelForm.add(txtNim);

        panelForm.add(new JLabel("Nama"));
        txtNama = new JTextField();
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Jurusan"));
        txtJurusan = new JTextField();
        panelForm.add(txtJurusan);

        btnTambah = new JButton("Tambah");
        btnUpdate = new JButton("Update");

        panelForm.add(btnTambah);
        panelForm.add(btnUpdate);

        add(panelForm, BorderLayout.NORTH);

        // ===== TABLE =====
        tableModel = new DefaultTableModel(new Object[]{"NIM", "Nama", "Jurusan"}, 0);
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== BUTTON DELETE =====
        btnDelete = new JButton("Delete");
        add(btnDelete, BorderLayout.SOUTH);

        // ===== EVENT =====

        // TAMBAH
        btnTambah.addActionListener(e -> {
            String nim = txtNim.getText();
            String nama = txtNama.getText();
            String jurusan = txtJurusan.getText();

            service.tambah(new Mahasiswa(nim, nama, jurusan));
            refreshTable();
            clearForm();
        });

        // UPDATE
        btnUpdate.addActionListener(e -> {
            if (selectedIndex >= 0) {
                String nim = txtNim.getText();
                String nama = txtNama.getText();
                String jurusan = txtJurusan.getText();

                service.update(selectedIndex, new Mahasiswa(nim, nama, jurusan));
                refreshTable();
                clearForm();
            }
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            if (selectedIndex >= 0) {
                service.delete(selectedIndex);
                refreshTable();
                clearForm();
            }
        });

        // KLIK TABEL
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                selectedIndex = table.getSelectedRow();

                txtNim.setText(tableModel.getValueAt(selectedIndex, 0).toString());
                txtNama.setText(tableModel.getValueAt(selectedIndex, 1).toString());
                txtJurusan.setText(tableModel.getValueAt(selectedIndex, 2).toString());
            }
        });

        setVisible(true);
    }

    // REFRESH TABLE
    private void refreshTable() {
        tableModel.setRowCount(0);

        for (Mahasiswa m : service.getAll()) {
            tableModel.addRow(new Object[]{
                    m.GetNim(),
                    m.GetNama(),
                    m.GetJurusan()
            });
        }
    }

    // CLEAR FORM
    private void clearForm() {
        txtNim.setText("");
        txtNama.setText("");
        txtJurusan.setText("");
        selectedIndex = -1;
    }
}