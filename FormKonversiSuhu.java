c:\Users\Asus\Downloads\FormKonversiSuhu.java

// Deklarasi class utama
public class FormKonversiSuhu extends JFrame {

    // Deklarasi komponen GUI
    private JLabel lblJudul, lblInput, lblDari, lblKe, lblHasil;
    private JTextField txtInput;
    private JComboBox<String> cmbDari, cmbKe;
    private JButton btnKonversi, btnReset;
    private JRadioButton rdbManual, rdbOtomatis;
    private ButtonGroup modeGroup;

    // Konstruktor
    public FormKonversiSuhu() {
        // Pengaturan dasar JFrame
        setTitle("Aplikasi Konversi Suhu");
        setSize(450, 350);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ===== Label Judul =====
        lblJudul = new JLabel("Aplikasi Konversi Suhu");
        lblJudul.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblJudul.setBounds(100, 20, 300, 30);
        add(lblJudul);

        // ===== Label dan Input =====
        lblInput = new JLabel("Masukkan Nilai Suhu:");
        lblInput.setBounds(50, 70, 150, 25);
        add(lblInput);

        txtInput = new JTextField();
        txtInput.setBounds(220, 70, 150, 25);
        add(txtInput);

        // Batasi input hanya angka atau titik desimal
        txtInput.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '.' && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                    JOptionPane.showMessageDialog(null, "Masukkan hanya angka!");
                }
            }

            public void keyReleased(KeyEvent e) {
                if (rdbOtomatis.isSelected()) {
                    konversiSuhu();
                }
            }
        });

        // ===== ComboBox Suhu =====
        lblDari = new JLabel("Dari:");
        lblDari.setBounds(50, 110, 50, 25);
        add(lblDari);

        lblKe = new JLabel("Ke:");
        lblKe.setBounds(220, 110, 50, 25);
        add(lblKe);

        cmbDari = new JComboBox<>(new String[]{"Celcius", "Fahrenheit", "Reamur", "Kelvin"});
        cmbKe = new JComboBox<>(new String[]{"Celcius", "Fahrenheit", "Reamur", "Kelvin"});
        cmbDari.setBounds(90, 110, 100, 25);
        cmbKe.setBounds(250, 110, 120, 25);
        add(cmbDari);
        add(cmbKe);

        // ===== Tombol =====
        btnKonversi = new JButton("Konversi");
        btnKonversi.setBounds(90, 160, 100, 30);
        add(btnKonversi);

        btnReset = new JButton("Reset");
        btnReset.setBounds(220, 160, 100, 30);
        add(btnReset);

        // ===== RadioButton Mode =====
        rdbManual = new JRadioButton("Mode Manual", true);
        rdbOtomatis = new JRadioButton("Mode Otomatis");
        rdbManual.setBounds(90, 200, 130, 25);
        rdbOtomatis.setBounds(220, 200, 150, 25);

        modeGroup = new ButtonGroup();
        modeGroup.add(rdbManual);
        modeGroup.add(rdbOtomatis);
        add(rdbManual);
        add(rdbOtomatis);

        // ===== Label Hasil =====
        lblHasil = new JLabel("Hasil: ");
        lblHasil.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblHasil.setBounds(90, 240, 300, 25);
        add(lblHasil);

        // ===== Event Tombol Konversi =====
        btnKonversi.addActionListener(e -> konversiSuhu());

        // ===== Event Tombol Reset =====
        btnReset.addActionListener(e -> {
            txtInput.setText("");
            lblHasil.setText("Hasil: ");
            cmbDari.setSelectedIndex(0);
            cmbKe.setSelectedIndex(0);
        });

        // ===== Event ItemListener RadioButton =====
        rdbManual.addItemListener(e -> {
            if (rdbManual.isSelected()) {
                btnKonversi.setEnabled(true);
            }
        });

        rdbOtomatis.addItemListener(e -> {
            if (rdbOtomatis.isSelected()) {
                btnKonversi.setEnabled(false);
                konversiSuhu();
            }
        });

        // Tampilkan frame
        setVisible(true);
    }

    // ===== Fungsi Konversi Suhu =====
    private void konversiSuhu() {
        try {
            double input = Double.parseDouble(txtInput.getText());
            String dari = (String) cmbDari.getSelectedItem();
            String ke = (String) cmbKe.getSelectedItem();
            double celcius;

            // Konversi dari satuan asal ke Celcius
            switch (dari) {
                case "Fahrenheit": celcius = (input - 32) * 5 / 9; break;
                case "Reamur": celcius = input * 5 / 4; break;
                case "Kelvin": celcius = input - 273.15; break;
                default: celcius = input;
            }

            // Konversi dari Celcius ke satuan tujuan
            double hasil;
            switch (ke) {
                case "Fahrenheit": hasil = (celcius * 9 / 5) + 32; break;
                case "Reamur": hasil = celcius * 4 / 5; break;
                case "Kelvin": hasil = celcius + 273.15; break;
                default: hasil = celcius;
            }

            lblHasil.setText(String.format("Hasil: %.2f %s", hasil, ke));
        } catch (NumberFormatException ex) {
            lblHasil.setText("Input tidak valid!");
        }
    }

    // ===== Main Method (Program Utama) =====
    public static void main(String[] args) {
        SwingUtilities.invokeLater(FormKonversiSuhu::new);
    }
}
