package uts;

import java.util.Collections;
import java.util.Comparator;
import java.util.Stack;

public class ProductManager {

    private Stack<Product> stackProduk = new Stack<>();

    // Tambah produk
    public void tambahProduk(Product p) {

        stackProduk.push(p);

        System.out.println("Produk ditambahkan : "
                + p.getNama());
    }

    // Hapus produk
    public Product hapusProduk() throws Exception {

        if (stackProduk.isEmpty()) {

            throw new Exception("Stok produk kosong!");
        }

        Product p = stackProduk.pop();

        System.out.println("Produk dihapus : "
                + p.getNama());

        return p;
    }

    // Ambil data produk
    public Stack<Product> getProduk() {

        return stackProduk;
    }

    // Cari produk
    public Product cariProduk(String nama) {

        for (Product p : stackProduk) {

            if (p.getNama().equalsIgnoreCase(nama)) {

                return p;
            }
        }

        return null;
    }

    // Sorting harga
    public void sortHarga() {

        Collections.sort(stackProduk,
                Comparator.comparingInt(Product::getHarga));
    }

    // Sorting kategori
    public void sortKategori() {

        Collections.sort(stackProduk,
                Comparator.comparing(Product::getKategori));
    }
}