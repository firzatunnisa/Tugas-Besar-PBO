package com.orgsurat;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import com.orgsurat.model.Letter;
import com.orgsurat.service.LetterService;

public class App {

    private static final Scanner sc = new Scanner(System.in);
    private static final LetterService service = new LetterService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== SISTEM SURAT MENYURAT ORGANISASI ===");
            System.out.println("1. Buat Surat Masuk");
            System.out.println("2. Buat Surat Keluar");
            System.out.println("3. Lihat Semua Surat");
            System.out.println("4. Update Surat (by ID)");
            System.out.println("5. Delete Surat (by ID)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> createLetter(true);
                    case "2" -> createLetter(false);
                    case "3" -> listAll();
                    case "4" -> updateById();
                    case "5" -> deleteById();
                    case "0" -> {
                        System.out.println("Keluar...");
                        return;
                    }
                    default -> System.out.println("Menu tidak valid.");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    // CREATE (Surat Masuk / Surat Keluar)
    private static void createLetter(boolean incoming) throws Exception {
        System.out.print("Unit (contoh: UKM/HMJ/BEM): ");
        String unit = sc.nextLine().trim();

        String number = service.generateNextNumber(unit);
        System.out.println("Nomor surat otomatis: " + number);

        System.out.print("Perihal: ");
        String subject = sc.nextLine().trim();

        System.out.print(incoming ? "Pengirim: " : "Pengirim (Organisasi): ");
        String sender = sc.nextLine().trim();

        System.out.print(incoming ? "Penerima (Organisasi): " : "Penerima: ");
        String receiver = sc.nextLine().trim();

        LocalDate date = inputDate("Tanggal surat (YYYY-MM-DD): ");

        if (incoming) {
            service.createIncoming(number, subject, sender, receiver, date);
            System.out.println("Surat masuk berhasil dibuat.");
        } else {
            service.createOutgoing(number, subject, sender, receiver, date);
            System.out.println("Surat keluar berhasil dibuat.");
        }
    }

    // READ (tampilkan semua)
    private static void listAll() throws Exception {
        List<Letter> list = service.listAll();

        if (list == null || list.isEmpty()) {
            System.out.println("Belum ada data surat.");
            return;
        }

        System.out.println("\n--- DAFTAR SURAT ---");
        System.out.printf("%-4s | %-35s | %-8s | %-40s | %-12s | %-28s | %-28s%n",
                "ID", "No Surat", "Jenis", "Perihal", "Tanggal", "Dari", "Ke");
        System.out.println("-".repeat(4 + 3 + 35 + 3 + 8 + 3 + 40 + 3 + 12 + 3 + 28 + 3 + 28));

        for (Letter l : list) {
            if (l == null) continue;

            // tentukan jenis dari pola nomor surat (lebih aman, tanpa import IncomingLetter)
            String jenis = detectJenis(l.getLetterNumber());

            System.out.printf("%-4d | %-35s | %-8s | %-40s | %-12s | %-28s | %-28s%n",
                    l.getId(),
                    nz(l.getLetterNumber()),
                    jenis,
                    cut(nz(l.getSubject()), 40),
                    String.valueOf(l.getLetterDate()),
                    cut(nz(l.getSender()), 28),
                    cut(nz(l.getReceiver()), 28)
            );
        }
    }

    // UPDATE
    private static void updateById() throws Exception {
        int id = inputInt("Masukkan ID surat yang diupdate: ");

        System.out.print("Perihal baru: ");
        String subject = sc.nextLine().trim();

        System.out.print("Pengirim baru: ");
        String sender = sc.nextLine().trim();

        System.out.print("Penerima baru: ");
        String receiver = sc.nextLine().trim();

        LocalDate date = inputDate("Tanggal surat baru (YYYY-MM-DD): ");

        service.update(id, subject, sender, receiver, date);
        System.out.println("Surat berhasil diupdate.");
    }

    // DELETE
    private static void deleteById() throws Exception {
        int id = inputInt("Masukkan ID surat yang dihapus: ");
        service.delete(id);
        System.out.println("Surat berhasil dihapus.");
    }

    // VALIDASI INPUT ANGKA (loop + exception handling)
    private static int inputInt(String label) {
        while (true) {
            try {
                System.out.print(label);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka.");
            }
        }
    }

    // VALIDASI INPUT TANGGAL (loop + exception handling)
    private static LocalDate inputDate(String label) {
        while (true) {
            try {
                System.out.print(label);
                return LocalDate.parse(sc.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Format tanggal salah. Contoh benar: 2025-12-28");
            }
        }
    }

    // Helper: deteksi jenis surat dari nomor surat
    // Format kamu: 010/ORG/UKM ROBOTIKA UNAND/12/2025
    // Kalau ada kata "UKM" -> INCOMING, kalau ada "BEM" atau "HIMA/HMJ" -> OUTGOING (kamu boleh ubah rule ini)
    private static String detectJenis(String nomor) {
        String s = nz(nomor).toUpperCase();
        if (s.contains("/UKM")) return "INCOMING";
        if (s.contains("/BEM") || s.contains("/HIMA") || s.contains("/HMJ")) return "OUTGOING";
        return "UNKNOWN";
    }

    // Helper: null-safe string
    private static String nz(String s) {
        return (s == null) ? "" : s;
    }

    // Helper: potong biar tabel rapi
    private static String cut(String s, int max) {
        if (s == null) return "";
        if (s.length() <= max) return s;
        return s.substring(0, Math.max(0, max - 3)) + "...";
    }
}
