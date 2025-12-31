package com.orgsurat.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.orgsurat.model.IncomingLetter;
import com.orgsurat.model.Letter;
import com.orgsurat.model.OutgoingLetter;
import com.orgsurat.repository.LetterRepository;
import com.orgsurat.util.LetterNumberGenerator;

public class LetterService {

    private final LetterRepository repo = new LetterRepository();

    public String generateNextNumber(String unit) throws Exception {
        List<Letter> all = repo.findAll();   // collection
        int next = all.size() + 1;           // perhitungan
        return LetterNumberGenerator.generate(next, unit);
    }

    public void createIncoming(String number, String subject, String sender, String receiver, LocalDate date) throws Exception {
        Letter l = new IncomingLetter(0, number, subject, sender, receiver, date);
        repo.create(l);
    }

    public void createOutgoing(String number, String subject, String sender, String receiver, LocalDate date) throws Exception {
        Letter l = new OutgoingLetter(0, number, subject, sender, receiver, date);
        repo.create(l);
    }

    public List<Letter> listAll() throws Exception {
        return repo.findAll();
    }

    public Optional<Letter> findById(int id) throws Exception {
        return repo.findById(id);
    }

    public void update(int id, String subject, String sender, String receiver, LocalDate date) throws Exception {
        Optional<Letter> opt = repo.findById(id);
        if (opt.isEmpty()) {
            throw new IllegalArgumentException("ID surat tidak ditemukan.");
        }
        Letter l = opt.get();
        l.setSubject(subject);
        l.setSender(sender);
        l.setReceiver(receiver);
        l.setLetterDate(date);
        repo.update(l);
    }

    public void delete(int id) throws Exception {
        repo.delete(id);
    }

    // ====== SEED DATA ======
    public void seedSampleLetters() throws Exception {
        int total = repo.count();
        if (total > 0) {
            throw new IllegalStateException("Database sudah berisi " + total + " data. Reset dulu kalau mau seed ulang.");
        }

        // 12 contoh data (campur INCOMING & OUTGOING)
        createIncoming("001/UKM/ORG/2025", "Undangan Rapat Koordinasi", "BEM FTI", "UKM TI", LocalDate.of(2025, 1, 10));
        createOutgoing("002/UKM/ORG/2025", "Permohonan Peminjaman Ruang", "UKM TI", "BAAK", LocalDate.of(2025, 1, 12));
        createIncoming("003/HMJ/ORG/2025", "Surat Tugas Kepanitiaan", "HMJ SI", "Panitia Dies Natalis", LocalDate.of(2025, 1, 15));
        createOutgoing("004/HMJ/ORG/2025", "Pengajuan Dana Kegiatan", "HMJ SI", "Wakil Dekan", LocalDate.of(2025, 1, 18));
        createIncoming("005/BEM/ORG/2025", "Undangan Audiensi", "Rektorat", "BEM", LocalDate.of(2025, 1, 20));
        createOutgoing("006/BEM/ORG/2025", "Laporan Kegiatan Open Recruitment", "BEM", "Kaprodi", LocalDate.of(2025, 1, 25));

        createIncoming("007/UKM/ORG/2025", "Konfirmasi Jadwal Pembinaan", "Pembina UKM", "UKM TI", LocalDate.of(2025, 2, 1));
        createOutgoing("008/UKM/ORG/2025", "Undangan Pelatihan Internal", "UKM TI", "Anggota UKM", LocalDate.of(2025, 2, 3));
        createIncoming("009/HMJ/ORG/2025", "Surat Dispensasi Kelas", "Dosen Pengampu", "HMJ SI", LocalDate.of(2025, 2, 6));
        createOutgoing("010/HMJ/ORG/2025", "Permohonan Narasumber Seminar", "HMJ SI", "Alumni", LocalDate.of(2025, 2, 9));
        createIncoming("011/BEM/ORG/2025", "Surat Balasan Kerja Sama", "Sponsor", "BEM", LocalDate.of(2025, 2, 12));
        createOutgoing("012/BEM/ORG/2025", "Pengumuman Hasil Seleksi Panitia", "BEM", "Mahasiswa", LocalDate.of(2025, 2, 15));
    }

    public void resetLetters() throws Exception {
        repo.deleteAll();
    }
}
