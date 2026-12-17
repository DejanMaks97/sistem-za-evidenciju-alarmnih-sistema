package aplikacija;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Hashtable;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JFormattedTextField;
import javax.swing.JTextArea;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JComboBox;
import javax.swing.JSlider;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JButton;

import net.sourceforge.jdatepicker.impl.UtilDateModel;
import net.sourceforge.jdatepicker.impl.JDatePanelImpl;
import net.sourceforge.jdatepicker.impl.JDatePickerImpl;

import java.sql.SQLException;
import java.text.SimpleDateFormat;

public class App {

    private JFrame frame;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    App window = new App();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public App() {
        initialize();
    }

    private void initialize() {

        frame = new JFrame("Dejan Maksimovic MIT23/24");
        frame.setBounds(100, 100, 350, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblNazivKlijenta = new JLabel("Naziv klijenta:*");
        lblNazivKlijenta.setHorizontalAlignment(SwingConstants.RIGHT);
        lblNazivKlijenta.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblNazivKlijenta.setBounds(10, 30, 96, 13);
        frame.getContentPane().add(lblNazivKlijenta);

        JLabel lblAdresa = new JLabel("Adresa:*");
        lblAdresa.setHorizontalAlignment(SwingConstants.RIGHT);
        lblAdresa.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblAdresa.setBounds(10, 63, 96, 13);
        frame.getContentPane().add(lblAdresa);

        final JFormattedTextField formattedNazivKlijenta = new JFormattedTextField();
        formattedNazivKlijenta.setBounds(116, 28, 196, 19);
        frame.getContentPane().add(formattedNazivKlijenta);

        final JFormattedTextField formattedAdresa = new JFormattedTextField();
        formattedAdresa.setBounds(116, 61, 196, 19);
        frame.getContentPane().add(formattedAdresa);

        JLabel lblOpisRadova = new JLabel("Opis radova:*");
        lblOpisRadova.setHorizontalAlignment(SwingConstants.RIGHT);
        lblOpisRadova.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblOpisRadova.setBounds(10, 96, 96, 13);
        frame.getContentPane().add(lblOpisRadova);

        final JTextArea textAreaOpisRadova = new JTextArea();
        textAreaOpisRadova.setBounds(116, 96, 196, 36);
        frame.getContentPane().add(textAreaOpisRadova);

        JLabel lblVrstaObjekta = new JLabel("Vrsta objekta:");
        lblVrstaObjekta.setHorizontalAlignment(SwingConstants.RIGHT);
        lblVrstaObjekta.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblVrstaObjekta.setBounds(10, 191, 96, 13);
        frame.getContentPane().add(lblVrstaObjekta);

        final JRadioButton rdbtnKuca = new JRadioButton("Kuca");
        rdbtnKuca.setSelected(true);
        rdbtnKuca.setBounds(116, 188, 62, 21);
        frame.getContentPane().add(rdbtnKuca);

        final JRadioButton rdbtnStan = new JRadioButton("Stan");
        rdbtnStan.setBounds(180, 187, 64, 21);
        frame.getContentPane().add(rdbtnStan);

        final JRadioButton rdbtnLokal = new JRadioButton("Lokal");
        rdbtnLokal.setBounds(246, 187, 84, 21);
        frame.getContentPane().add(rdbtnLokal);

        ButtonGroup grupaObjekat = new ButtonGroup();
        grupaObjekat.add(rdbtnKuca);
        grupaObjekat.add(rdbtnStan);
        grupaObjekat.add(rdbtnLokal);

        JLabel lblDatum = new JLabel("Datum:");
        lblDatum.setHorizontalAlignment(SwingConstants.RIGHT);
        lblDatum.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblDatum.setBounds(10, 142, 96, 13);
        frame.getContentPane().add(lblDatum);

        final UtilDateModel model = new UtilDateModel();

        JDatePanelImpl datePanel = new JDatePanelImpl(model);
        JDatePickerImpl datePicker = new JDatePickerImpl(datePanel);

        datePicker.setBounds(116, 142, 116, 25);
        frame.getContentPane().add(datePicker);

        JLabel lblVrstaSistema = new JLabel("Vrsta sistema:");
        lblVrstaSistema.setHorizontalAlignment(SwingConstants.RIGHT);
        lblVrstaSistema.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblVrstaSistema.setBounds(10, 228, 96, 13);
        frame.getContentPane().add(lblVrstaSistema);

        final JComboBox<String> comboBox = new JComboBox<>(
        	    new String[] {"Select", "Zicni", "Bezicni", "Kombinovani"});
        comboBox.setBounds(116, 224, 96, 21);
        frame.getContentPane().add(comboBox);

        JLabel lblBrojUredjaja = new JLabel("Broj uredjaja:");
        lblBrojUredjaja.setHorizontalAlignment(SwingConstants.RIGHT);
        lblBrojUredjaja.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblBrojUredjaja.setBounds(10, 270, 96, 13);
        frame.getContentPane().add(lblBrojUredjaja);

        final JSlider slider = new JSlider(1, 20, 1);

        slider.setPaintLabels(true);
        slider.setPaintTicks(true);
        slider.setMinorTickSpacing(1);
        slider.setMajorTickSpacing(5);

        Hashtable<Integer, JLabel> oznake = new Hashtable<Integer, JLabel>();
        oznake.put(1, new JLabel("1"));
        oznake.put(5, new JLabel("5"));
        oznake.put(10, new JLabel("10"));
        oznake.put(15, new JLabel("15"));
        oznake.put(20, new JLabel("20"));

        slider.setLabelTable(oznake);
        slider.setBounds(116, 260, 200, 36);
        frame.getContentPane().add(slider);

        JLabel lblVrstaPlacanja = new JLabel("Nacin placanja:");
        lblVrstaPlacanja.setHorizontalAlignment(SwingConstants.RIGHT);
        lblVrstaPlacanja.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblVrstaPlacanja.setBounds(10, 320, 96, 13);
        frame.getContentPane().add(lblVrstaPlacanja);

        final JCheckBox chckbxGotovina = new JCheckBox("Gotovina");
        chckbxGotovina.setSelected(true);
        chckbxGotovina.setBounds(119, 316, 93, 21);
        frame.getContentPane().add(chckbxGotovina);

        final JCheckBox chckbxKartica = new JCheckBox("Kartica");
        chckbxKartica.setBounds(219, 316, 93, 21);
        frame.getContentPane().add(chckbxKartica);


JButton btnSacuvaj = new JButton("Sacuvaj");

btnSacuvaj.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {

        String naziv = formattedNazivKlijenta.getText().trim();
        String adresa = formattedAdresa.getText().trim();
        String opis = textAreaOpisRadova.getText().trim();

        // Provera obaveznih polja
     // Provera obaveznih polja
        if (!Validacija.proveriPodatke(naziv, adresa, opis)) {
            JOptionPane.showMessageDialog(frame,
                    "Polja sa zvezdicom* su obavezna!");
            return;
        }

        // Vrsta objekta
        String objekat = "";

        if (rdbtnKuca.isSelected()) {
            objekat = "Kuca";
        } else if (rdbtnStan.isSelected()) {
            objekat = "Stan";
        } else if (rdbtnLokal.isSelected()) {
            objekat = "Lokal";
        }

        // Vrsta placanja
        String placanje = "";

        if (chckbxGotovina.isSelected()) {
            placanje += "Gotovina ";
        }

        if (chckbxKartica.isSelected()) {
            placanje += "Kartica";
        }

        if (placanje.trim().isEmpty()) {
            placanje = "Nije izabrano";
        }

        placanje = placanje.trim();

        // Datum
        String datum = "";

        if (model.getValue() != null) {
            datum = new SimpleDateFormat("yyyy-MM-dd")
                    .format(model.getValue());
        }

        // Cuvanje u SQLite bazu
        try {
            InstalacijaRepository repository =
                    new InstalacijaRepository();

            repository.sacuvajInstalaciju(
                    naziv,
                    adresa,
                    opis,
                    datum,
                    objekat,
                    comboBox.getSelectedItem().toString(),
                    slider.getValue(),
                    placanje
            );

            JOptionPane.showMessageDialog(frame,
                    "Podaci su uspesno sacuvani!");

            // Brisanje forme nakon uspesnog cuvanja
            formattedNazivKlijenta.setText("");
            formattedAdresa.setText("");
            textAreaOpisRadova.setText("");
            model.setValue(null);
            rdbtnKuca.setSelected(true);
            comboBox.setSelectedIndex(0);
            slider.setValue(1);
            chckbxGotovina.setSelected(true);
            chckbxKartica.setSelected(false);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(frame,
                    "Greska pri cuvanju u bazu: " + ex.getMessage());
        }
    }
});



        btnSacuvaj.setBounds(127, 368, 85, 21);
        frame.getContentPane().add(btnSacuvaj);

        JButton btnObrisi = new JButton("Obrisi");
        btnObrisi.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	// Brisanje
            	formattedNazivKlijenta.setText("");
            	formattedAdresa.setText("");
            	textAreaOpisRadova.setText("");

            	model.setValue(null);

            	rdbtnKuca.setSelected(true);

            	comboBox.setSelectedIndex(0);

            	slider.setValue(1);

            	chckbxGotovina.setSelected(true);
            	chckbxKartica.setSelected(false);
            }
        });
        btnObrisi.setBounds(227, 368, 85, 21);
        frame.getContentPane().add(btnObrisi);
        
        JButton btnPrikaz = new JButton("Prikazi");
        btnPrikaz.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {

String naziv = formattedNazivKlijenta.getText().trim();
String adresa = formattedAdresa.getText().trim();
String opis = textAreaOpisRadova.getText().trim();

// Provera obaveznih polja
if (naziv.isEmpty() || adresa.isEmpty() || opis.isEmpty()) {
    JOptionPane.showMessageDialog(frame,
            "Polja sa zvezdicom* su obavezna!");
    return;
}

// Vrsta objekta
String objekat = "";

if (rdbtnKuca.isSelected()) {
    objekat = "Kuca";
} else if (rdbtnStan.isSelected()) {
    objekat = "Stan";
} else if (rdbtnLokal.isSelected()) {
    objekat = "Lokal";
}

// Vrsta placanja
String placanje = "";

if (chckbxGotovina.isSelected()) {
    placanje += "Gotovina ";
}

if (chckbxKartica.isSelected()) {
    placanje += "Kartica";
}

// Sastavljanje izvestaja
String izvestaj =
       
        "EVIDENCIJA INSTALACIJE ALARMNOG SISTEMA\n" +
        "------------------------------------------\n\n" +
        "NAZIV KLIJENTA: " + naziv + "\n" +
        "ADRESA: " + adresa + "\n" +
        "OPIS RADOVA: " + opis + "\n" +
        "DATUM: " + (model.getValue() == null
                ? "Nije izabran" : model.getValue()) + "\n" +
        "VRSTA OBJEKTA: " + objekat + "\n" +
        "VRSTA SISTEMA: " + comboBox.getSelectedItem() + "\n" +
        "BROJ UREDJAJA: " + slider.getValue() + "\n" +
        "PLACANJE: " + placanje + "\n\n";
   

// Novi prozor
JFrame prozor = new JFrame("Pregled instalacije");
prozor.setBounds(150, 150, 450, 450);
prozor.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
prozor.getContentPane().setLayout(null);

// Prikaz
JTextArea prikaz = new JTextArea(izvestaj);
prikaz.setFont(new Font("Monospaced", Font.PLAIN, 13));
prikaz.setEditable(false);
prikaz.setBounds(20, 20, 390, 340);
prozor.getContentPane().add(prikaz);

prozor.setVisible(true);

        	}
        });
        btnPrikaz.setBounds(21, 368, 85, 21);
        frame.getContentPane().add(btnPrikaz);
    }
}
