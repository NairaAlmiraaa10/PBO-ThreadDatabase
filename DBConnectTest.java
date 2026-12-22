
import java.sql.*;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DBConnectTest extends JFrame {

    // Komponen GUI
    JTextField txtId, txtNama, txtKapasitas, txtStatus;
    JTable table;
    DefaultTableModel model;

    JButton btnTambah, btnUbah, btnHapus, btnReset;

    JLabel lblStatus;

    // Membuat objek DAO
    RuanganDAO dao = new RuanganDAO();

    public DBConnectTest() {

        setTitle("LUMINA - Studio Foto");
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel Form
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 5));

        txtId = new JTextField();
        txtNama = new JTextField();
        txtKapasitas = new JTextField();
        txtStatus = new JTextField();

        panelForm.add(new JLabel("ID Ruangan"));
        panelForm.add(txtId);

        panelForm.add(new JLabel("Nama Ruangan"));
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Kapasitas"));
        panelForm.add(txtKapasitas);

        panelForm.add(new JLabel("Status"));
        panelForm.add(txtStatus);

        // Panel Tombol
        JPanel panelTombol = new JPanel();

        btnTambah = new JButton("Tambah");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnReset = new JButton("Reset");

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnReset);

        // Tabel
        model = new DefaultTableModel(
            new String[]{
                "ID Ruangan",
                "Nama Ruangan",
                "Kapasitas",
                "Status"
            }, 0
        );

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        // Layout Utama
        setLayout(new BorderLayout(10, 10));

        JPanel panelAtas = new JPanel(new BorderLayout(5, 5));

        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        add(panelAtas, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Label Status
        lblStatus = new JLabel("Siap");
        add(lblStatus, BorderLayout.SOUTH);

        // Tombol Tambah
        btnTambah.addActionListener(e -> tambahData());

        // Tombol Ubah
        btnUbah.addActionListener(e -> ubahData());

        // Tombol Hapus
        btnHapus.addActionListener(e -> hapusData());

        // Tombol Reset
        btnReset.addActionListener(e -> resetForm());

        // Mengambil data ketika baris tabel dipilih
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int baris = table.getSelectedRow();

                if (baris != -1) {

                    txtId.setText(
                        model.getValueAt(baris, 0).toString()
                    );

                    txtNama.setText(
                        model.getValueAt(baris, 1).toString()
                    );

                    txtKapasitas.setText(
                        model.getValueAt(baris, 2).toString()
                    );

                    txtStatus.setText(
                        model.getValueAt(baris, 3).toString()
                    );
                }
            }
        });

        // Menampilkan data awal menggunakan Thread
        tampilkanData();
    }

    // Mengatur tombol selama proses database
    void aturTombol(boolean aktif) {

        btnTambah.setEnabled(aktif);
        btnUbah.setEnabled(aktif);
        btnHapus.setEnabled(aktif);
        btnReset.setEnabled(aktif);
    }

    // Menjalankan proses database menggunakan SwingWorker
    private <T> void jalankanDiBackground(
        String pesan,
        Callable<T> tugas,
        Consumer<T> setelahSukses
    ) {

        aturTombol(false);
        lblStatus.setText(pesan);

        SwingWorker<T, Void> worker = new SwingWorker<T, Void>() {

           @Override
protected T doInBackground() throws Exception {

    long mulai = System.currentTimeMillis();

    T hasil = tugas.call();

    long selesai = System.currentTimeMillis();

    long durasi = selesai - mulai;

    if (durasi < 1500) {
        Thread.sleep(1500 - durasi);
    }

    return hasil;
}

            @Override
            protected void done() {

                try {

                    T hasil = get();

                    setelahSukses.accept(hasil);

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    JOptionPane.showMessageDialog(
                        DBConnectTest.this,
                        "Proses terganggu: " + e.getMessage()
                    );

                } catch (ExecutionException e) {

                    Throwable penyebab = e.getCause();

                    JOptionPane.showMessageDialog(
                        DBConnectTest.this,
                        penyebab.getMessage()
                    );

                } finally {

                    aturTombol(true);
                    lblStatus.setText("Siap");
                }
            }
        };

        worker.execute();
    }

    // Memperbarui isi tabel
    void perbaruiTabel(List<Object[]> data) {

        model.setRowCount(0);

        for (Object[] baris : data) {

            model.addRow(baris);
        }
    }

    // READ: Menampilkan data
    void tampilkanData() {

        jalankanDiBackground(
            "Loading...",

            () -> dao.tampilkanData(),

            data -> perbaruiTabel(data)
        );
    }

    // CREATE: Menambahkan data
    void tambahData() {

        try {

            String id = txtId.getText();
            String nama = txtNama.getText();

            int kapasitas = Integer.parseInt(
                txtKapasitas.getText()
            );

            String status = txtStatus.getText();

            jalankanDiBackground(
                "Saving...",

                () -> {

                    dao.tambahData(
                        id, nama, kapasitas, status
                    );

                    return dao.tampilkanData();
                },

                data -> {

                    perbaruiTabel(data);

                    JOptionPane.showMessageDialog(
                        this,
                        "Data berhasil ditambahkan!"
                    );

                    resetForm();
                }
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Kapasitas harus berupa angka!"
            );
        }
    }

    // UPDATE: Mengubah data
    void ubahData() {

        try {

            String id = txtId.getText();
            String nama = txtNama.getText();

            int kapasitas = Integer.parseInt(
                txtKapasitas.getText()
            );

            String status = txtStatus.getText();

            jalankanDiBackground(
                "Updating...",

                () -> {

                    int hasil = dao.ubahData(
                        id, nama, kapasitas, status
                    );

                    return dao.tampilkanData();
                },

                data -> {

                    perbaruiTabel(data);

                    JOptionPane.showMessageDialog(
                        this,
                        "Proses perubahan data selesai."
                    );

                    resetForm();
                }
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Kapasitas harus berupa angka!"
            );
        }
    }

    // DELETE: Menghapus data
    void hapusData() {

        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus data ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            String id = txtId.getText();

            jalankanDiBackground(
                "Deleting...",

                () -> {

                    int hasil = dao.hapusData(id);

                    return dao.tampilkanData();
                },

                data -> {

                    perbaruiTabel(data);

                    JOptionPane.showMessageDialog(
                        this,
                        "Proses penghapusan data selesai."
                    );

                    resetForm();
                }
            );
        }
    }

    // RESET: Mengosongkan form
    void resetForm() {

        txtId.setText("");
        txtNama.setText("");
        txtKapasitas.setText("");
        txtStatus.setText("");

        table.clearSelection();
    }

    // Main
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new DBConnectTest().setVisible(true);
        });
    }
}
