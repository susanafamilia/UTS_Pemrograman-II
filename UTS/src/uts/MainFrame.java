package uts;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    ProductManager manager = new ProductManager();

    JTextField txtId = new JTextField();
    JTextField txtNama = new JTextField();
    JTextField txtKategori = new JTextField();
    JTextField txtHarga = new JTextField();
    JTextField txtStok = new JTextField();
    JTextField txtCari = new JTextField();

    JTextArea area = new JTextArea();

    JButton btnTambah = new JButton("Tambah");
    JButton btnHapus = new JButton("Hapus");
    JButton btnCari = new JButton("Cari");
    JButton btnSortHarga = new JButton("Sort Harga");
    JButton btnSortKategori = new JButton("Sort Kategori");

    public MainFrame() {

        setTitle("Aplikasi Manajemen Produk");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // PANEL INPUT
        JPanel panelInput = new JPanel();
        panelInput.setLayout(new GridLayout(6, 2, 5, 5));

        panelInput.add(new JLabel("ID"));
        panelInput.add(txtId);

        panelInput.add(new JLabel("Nama"));
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Kategori"));
        panelInput.add(txtKategori);

        panelInput.add(new JLabel("Harga"));
        panelInput.add(txtHarga);

        panelInput.add(new JLabel("Stok"));
        panelInput.add(txtStok);

        panelInput.add(btnTambah);
        panelInput.add(btnHapus);

        add(panelInput, BorderLayout.NORTH);

        // AREA DATA
        area.setEditable(false);
        add(new JScrollPane(area), BorderLayout.CENTER);

        // PANEL BAWAH
        JPanel panelBawah = new JPanel(new BorderLayout());

        panelBawah.add(txtCari, BorderLayout.CENTER);

        JPanel panelButton = new JPanel();

        panelButton.add(btnCari);
        panelButton.add(btnSortHarga);
        panelButton.add(btnSortKategori);

        panelBawah.add(panelButton, BorderLayout.EAST);

        add(panelBawah, BorderLayout.SOUTH);

        // EVENT TAMBAH
        btnTambah.addActionListener(e -> tambahProduk());

        // EVENT HAPUS
        btnHapus.addActionListener(e -> hapusProduk());

        // EVENT CARI
        btnCari.addActionListener(e -> cariProduk());

        // SORT HARGA
        btnSortHarga.addActionListener(e -> {
            manager.sortHarga();
            tampilkanData();
        });

        // SORT KATEGORI
        btnSortKategori.addActionListener(e -> {
            manager.sortKategori();
            tampilkanData();
        });

        setVisible(true);
    }

    // METHOD TAMBAH
    private void tambahProduk() {

        try {

            int id = Integer.parseInt(txtId.getText());
            String nama = txtNama.getText();
            String kategori = txtKategori.getText();
            int harga = Integer.parseInt(txtHarga.getText());
            int stok = Integer.parseInt(txtStok.getText());

            Product p = new Product(id, nama, kategori, harga, stok);

            manager.tambahProduk(p);

            JOptionPane.showMessageDialog(this,
                    "Produk berhasil ditambahkan");

            tampilkanData();

            clearForm();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Input salah!");
        }
    }

    // METHOD HAPUS
    private void hapusProduk() {

        try {

            Product p = manager.hapusProduk();

            JOptionPane.showMessageDialog(this,
                    "Produk dihapus : " + p.getNama());

            tampilkanData();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    // METHOD CARI
    private void cariProduk() {

        String keyword = txtCari.getText();

        Product p = manager.cariProduk(keyword);

        if (p != null) {

            JOptionPane.showMessageDialog(this,
                    "Data ditemukan:\n" + p.toString());

        } else {

            JOptionPane.showMessageDialog(this,
                    "Produk tidak ditemukan");
        }
    }

    // TAMPILKAN DATA
    private void tampilkanData() {

        area.setText("");

        int no = 1;

        for (Product p : manager.getProduk()) {

            area.append(no + ". "
                    + p.toString() + "\n");

            no++;
        }
    }

    // CLEAR FORM
    private void clearForm() {

        txtId.setText("");
        txtNama.setText("");
        txtKategori.setText("");
        txtHarga.setText("");
        txtStok.setText("");
    }
}