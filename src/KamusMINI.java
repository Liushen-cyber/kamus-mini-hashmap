import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class KamusMINI extends JFrame {

    // ===== Exception khusus =====
    static class KataTidakDitemukanException extends Exception {
        public KataTidakDitemukanException(String pesan) {
            super(pesan);
        }
    }

    // ===== Palet warna =====
    private static final Color BIRU_TUA   = new Color(30, 58, 138);
    private static final Color BIRU       = new Color(37, 99, 235);
    private static final Color BIRU_HOVER = new Color(29, 78, 216);
    private static final Color LATAR      = new Color(244, 246, 250);
    private static final Color GARIS      = new Color(209, 213, 219);
    private static final Color TEKS       = new Color(31, 41, 55);
    private static final Color TEKS_PUDAR = new Color(107, 114, 128);
    private static final Color MERAH      = new Color(220, 38, 38);
    private static final Color HIJAU      = new Color(22, 163, 74);

    private static final String FONT = "Segoe UI";

    private final HashMap<String, String> kamus = new HashMap<>();

    private JTextField txtKata;
    private JTextField txtTerjemahan;
    private JLabel lblStatus;

    // ===== Tombol biru membulat dengan efek hover =====
    static class TombolBulat extends JButton {
        private boolean hover = false;

        TombolBulat(String teks) {
            super(teks);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font(FONT, Font.BOLD, 14));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(160, 42));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }
                @Override public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(hover ? BIRU_HOVER : BIRU);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public KamusMINI() {
        isiKamus();
        buatTampilan();
    }

    // ===== DATA: 110 kosakata Inggris -> Indonesia =====
    private void isiKamus() {
        String[][] data = {
            {"apple","apel"},{"book","buku"},{"water","air"},{"fire","api"},
            {"house","rumah"},{"car","mobil"},{"cat","kucing"},{"dog","anjing"},
            {"bird","burung"},{"fish","ikan"},{"rice","nasi"},{"bread","roti"},
            {"milk","susu"},{"egg","telur"},{"chicken","ayam"},{"meat","daging"},
            {"vegetable","sayur"},{"fruit","buah"},{"sugar","gula"},{"salt","garam"},
            {"coffee","kopi"},{"tea","teh"},{"table","meja"},{"chair","kursi"},
            {"door","pintu"},{"window","jendela"},{"room","kamar"},{"kitchen","dapur"},
            {"bed","tempat tidur"},{"school","sekolah"},{"teacher","guru"},{"student","siswa"},
            {"friend","teman"},{"family","keluarga"},{"mother","ibu"},{"father","ayah"},
            {"brother","saudara laki-laki"},{"sister","saudara perempuan"},{"child","anak"},
            {"man","laki-laki"},{"woman","perempuan"},{"boy","anak laki-laki"},
            {"girl","anak perempuan"},{"day","hari"},{"night","malam"},{"morning","pagi"},
            {"afternoon","siang"},{"evening","sore"},{"sun","matahari"},{"moon","bulan"},
            {"star","bintang"},{"sky","langit"},{"cloud","awan"},{"rain","hujan"},
            {"wind","angin"},{"mountain","gunung"},{"river","sungai"},{"sea","laut"},
            {"beach","pantai"},{"forest","hutan"},{"tree","pohon"},{"flower","bunga"},
            {"grass","rumput"},{"road","jalan"},{"city","kota"},{"village","desa"},
            {"country","negara"},{"market","pasar"},{"shop","toko"},{"money","uang"},
            {"work","kerja"},{"job","pekerjaan"},{"time","waktu"},{"year","tahun"},
            {"week","minggu"},{"month","bulan"},{"big","besar"},{"small","kecil"},
            {"long","panjang"},{"short","pendek"},{"tall","tinggi"},{"new","baru"},
            {"old","lama"},{"good","baik"},{"bad","buruk"},{"beautiful","cantik"},
            {"happy","bahagia"},{"sad","sedih"},{"angry","marah"},{"hot","panas"},
            {"cold","dingin"},{"fast","cepat"},{"slow","lambat"},{"easy","mudah"},
            {"difficult","sulit"},{"eat","makan"},{"drink","minum"},{"sleep","tidur"},
            {"walk","berjalan"},{"run","berlari"},{"read","membaca"},{"write","menulis"},
            {"speak","berbicara"},{"listen","mendengarkan"},{"see","melihat"},
            {"buy","membeli"},{"sell","menjual"},{"love","cinta"},
            {"computer","komputer"},{"phone","telepon"}
        };
        for (String[] pasangan : data) {
            kamus.put(pasangan[0], pasangan[1]);
        }
    }

    // ===== Pembuat komponen =====
    private Border borderField(Color warna) {
        return BorderFactory.createCompoundBorder(
                new LineBorder(warna, 1, true),
                new EmptyBorder(6, 10, 6, 10));
    }

    private JTextField buatField(boolean bisaDiketik) {
        JTextField f = new JTextField();
        f.setFont(new Font(FONT, Font.PLAIN, 15));
        f.setForeground(TEKS);
        f.setEditable(bisaDiketik);
        f.setBackground(bisaDiketik ? Color.WHITE : new Color(249, 250, 251));
        f.setBorder(borderField(GARIS));
        f.setPreferredSize(new Dimension(260, 40));

        if (bisaDiketik) {
            f.addFocusListener(new FocusAdapter() {
                @Override public void focusGained(FocusEvent e) {
                    f.setBorder(borderField(BIRU));
                }
                @Override public void focusLost(FocusEvent e) {
                    f.setBorder(borderField(GARIS));
                }
            });
        }
        return f;
    }

    private JLabel buatLabel(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(new Font(FONT, Font.BOLD, 13));
        l.setForeground(TEKS);
        return l;
    }

    // ===== GUI =====
    private void buatTampilan() {
        setTitle("Kamus Mini");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(LATAR);
        setContentPane(root);

        // --- Header ---
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 2));
        header.setBackground(BIRU_TUA);
        header.setBorder(new EmptyBorder(18, 0, 18, 0));
        header.setPreferredSize(new Dimension(440, 90));

        JLabel judul = new JLabel("Kamus Mini", SwingConstants.CENTER);
        judul.setFont(new Font(FONT, Font.BOLD, 24));
        judul.setForeground(Color.WHITE);

        JLabel subjudul = new JLabel("Kamus Inggris \u2192 Indonesia", SwingConstants.CENTER);
        subjudul.setFont(new Font(FONT, Font.PLAIN, 13));
        subjudul.setForeground(new Color(191, 219, 254));

        header.add(judul);
        header.add(subjudul);
        root.add(header, BorderLayout.NORTH);

        // --- Kartu form ---
        JPanel kartu = new JPanel(new GridBagLayout());
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(GARIS, 1, true),
                new EmptyBorder(22, 24, 22, 24)));

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;

        txtKata = buatField(true);
        txtTerjemahan = buatField(false);

        c.gridy = 0; c.insets = new Insets(0, 0, 6, 0);
        kartu.add(buatLabel("Kata"), c);

        c.gridy = 1; c.insets = new Insets(0, 0, 16, 0);
        kartu.add(txtKata, c);

        c.gridy = 2; c.insets = new Insets(0, 0, 6, 0);
        kartu.add(buatLabel("Terjemahan"), c);

        c.gridy = 3; c.insets = new Insets(0, 0, 20, 0);
        kartu.add(txtTerjemahan, c);

        TombolBulat btnTerjemahkan = new TombolBulat("Terjemahkan");
        JPanel wadahTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        wadahTombol.setBackground(Color.WHITE);
        wadahTombol.add(btnTerjemahkan);

        c.gridy = 4; c.insets = new Insets(0, 0, 12, 0);
        kartu.add(wadahTombol, c);

        lblStatus = new JLabel("Ketik kata Bahasa Inggris, lalu tekan Enter",
                SwingConstants.CENTER);
        lblStatus.setFont(new Font(FONT, Font.PLAIN, 12));
        lblStatus.setForeground(TEKS_PUDAR);

        c.gridy = 5; c.insets = new Insets(0, 0, 0, 0);
        kartu.add(lblStatus, c);

        JPanel wadahKartu = new JPanel(new BorderLayout());
        wadahKartu.setBackground(LATAR);
        wadahKartu.setBorder(new EmptyBorder(22, 28, 10, 28));
        wadahKartu.add(kartu, BorderLayout.CENTER);
        root.add(wadahKartu, BorderLayout.CENTER);

        // --- Footer ---
        JLabel footer = new JLabel(
                "Copyright by UMM 2026  |  " + kamus.size() + " kosakata",
                SwingConstants.CENTER);
        footer.setFont(new Font(FONT, Font.PLAIN, 11));
        footer.setForeground(TEKS_PUDAR);
        footer.setBorder(new EmptyBorder(8, 0, 14, 0));
        root.add(footer, BorderLayout.SOUTH);

        // --- Event ---
        btnTerjemahkan.addActionListener(e -> terjemahkan());
        txtKata.addActionListener(e -> terjemahkan()); // tekan Enter

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    // ===== LOGIKA PENCARIAN + EXCEPTION =====
    private void terjemahkan() {
        String k = txtKata.getText().trim().toLowerCase();

        try {
            if (k.isEmpty()) {
                throw new KataTidakDitemukanException("Masukkan kata terlebih dahulu!");
            }

            String hasil = kamus.get(k);

            if (hasil == null) { // sesuai spesifikasi: hasil get(k) null
                throw new KataTidakDitemukanException("Kata tidak ada di kamus");
            }

            txtTerjemahan.setText(hasil);
            lblStatus.setForeground(HIJAU);
            lblStatus.setText("Terjemahan ditemukan");

        } catch (KataTidakDitemukanException ex) {
            txtTerjemahan.setText("");
            lblStatus.setForeground(MERAH);
            lblStatus.setText(ex.getMessage());
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new KamusMINI().setVisible(true));
    }
}