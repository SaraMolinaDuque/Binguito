import javax.swing.*;
import java.awt.event.*;

public class FrmBingo extends JFrame {

    private JLabel lblTotalTablas;
    private JLabel lblTabla;

    private JTextField txtTotalTablas;

    private JButton btnIniciar;
    private JButton btnSacarBalota;

    private JComboBox<String> cmbTablas;

    private JTable tblBingo;
    private JTable tblTabla;

    private JScrollPane spBalotas;
    private JScrollPane spTabla;

    private Tabla[] tablas;

    public FrmBingo() {

        setTitle("Juego de Bingo");
        setSize(900, 650);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        crearControles();
        registrarEventos();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void crearControles() {

        lblTotalTablas = new JLabel("Total Tablas");
        lblTotalTablas.setBounds(20, 20, 100, 25);
        add(lblTotalTablas);

        txtTotalTablas = new JTextField();
        txtTotalTablas.setBounds(120, 20, 100, 25);
        add(txtTotalTablas);

        btnIniciar = new JButton("Iniciar");
        btnIniciar.setBounds(240, 20, 120, 30);
        add(btnIniciar);

        btnSacarBalota = new JButton("Sacar Balota");
        btnSacarBalota.setBounds(380, 20, 150, 30);
        btnSacarBalota.setEnabled(false);
        add(btnSacarBalota);

        lblTabla = new JLabel("Tabla");
        lblTabla.setBounds(20, 70, 100, 25);
        add(lblTabla);

        cmbTablas = new JComboBox<>();
        cmbTablas.setBounds(120, 70, 150, 25);
        add(cmbTablas);

        tblBingo = new JTable();
        tblBingo.setEnabled(false);

        spBalotas = new JScrollPane(tblBingo);
        spBalotas.setBounds(20, 120, 380, 420);
        add(spBalotas);

        tblTabla = new JTable();
        tblTabla.setEnabled(false);

        spTabla = new JScrollPane(tblTabla);
        spTabla.setBounds(450, 120, 380, 250);
        add(spTabla);
    }

    private void registrarEventos() {

        btnIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarJuego();
            }
        });

        btnSacarBalota.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sacarBalota();
            }
        });

        cmbTablas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarTablaSeleccionada();
            }
        });
    }

    private void iniciarJuego() {

        int totalTablas;

        try {
            totalTablas = Integer.parseInt(txtTotalTablas.getText());

            if (totalTablas <= 0) {
                totalTablas = 2;
            }

        } catch (Exception ex) {
            totalTablas = 2;
            txtTotalTablas.setText("2");
        }

        tablas = new Tabla[totalTablas];

        cmbTablas.removeAllItems();

        for (int i = 0; i < totalTablas; i++) {

            tablas[i] = new Tabla(i + 1);

            cmbTablas.addItem("Tabla " + (i + 1));
        }

        Cantor.iniciar();

        Cantor.mostrarBalotas(tblBingo);

        btnSacarBalota.setEnabled(true);

        if (cmbTablas.getItemCount() > 0) {
            cmbTablas.setSelectedIndex(0);
        }
    }

    private void mostrarTablaSeleccionada() {

        int indice = cmbTablas.getSelectedIndex();

        if (indice >= 0 && tablas != null) {
            tablas[indice].mostrar(tblTabla);
        }
    }

    private void sacarBalota() {

        int numero = Cantor.sacarBalota();

        if (numero <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "El juego ya terminó"
            );
            JOptionPane.showMessageDialog(
                this,
                "Salió la balota: " + numero
            );
            return;
        }

        Cantor.mostrarBalotas(tblBingo);

        mostrarTablaSeleccionada();

        for (int i = 0; i < tablas.length; i++) {

            if (tablas[i].verificarBingo()) {

                JOptionPane.showMessageDialog(
                        this,
                        "¡¡BINGO para el jugador " + (i + 1) + "!!"
                );

                btnSacarBalota.setEnabled(false);
                return;
            }

            if (tablas[i].verificarBinguito()) {

                JOptionPane.showMessageDialog(
                        this,
                        "BINGUITO para el jugador " + (i + 1)
                );
            }
        }

        if (Cantor.obtenerTotalBalotasSacadas() == 75) {

            btnSacarBalota.setEnabled(false);

            JOptionPane.showMessageDialog(
                    this,
                    "No quedan más balotas por sacar"
            );
        }
    }
}