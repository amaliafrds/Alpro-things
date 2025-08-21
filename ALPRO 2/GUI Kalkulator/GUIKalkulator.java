package TugasKalkulator;
import TugasKalkulator.cKalkulator;
import java.awt.Color;

public class GUIKalkulator extends javax.swing.JFrame {
    private String hitungMod, hitungArg, hitungKon, hitungPlus, hitungMin, hitungKali, hitungKuadrat, hitungKubik, hitungPolar;
    private String hasil=null;
    private double R3, I3;
    cKalkulator K1 = new cKalkulator();
    public GUIKalkulator() {
        initComponents();
    }
    public void operasi2(){
        hasil = txtHasil.getText();
        this.hasil = hasil.replace(" ", "").replace("i", "");
        String[] parts = hasil.split("\\s*[-+]\\s*");
        double R3 = Double.parseDouble(parts[0]);
        String tanda = hasil.contains("+") ? "" : "-";
        String I = parts[1]; 
        I = I.replace("i", "");
        I = tanda + I;
        double I3 = Double.parseDouble(I);          
    }
public void operasi(){
        
        if(rbtZ1.isSelected()&&rbtZ2.isSelected()){
            K1.setR1(Double.parseDouble(txtR1.getText()));
            K1.setR2(Double.parseDouble(txtR2.getText()));
            K1.setI1(Double.parseDouble(txtI1.getText()));
            K1.setI2(Double.parseDouble(txtI2.getText()));
            this.hitungKali=String.valueOf(K1.hitungKali());
            this.hitungMin=String.valueOf(K1.hitungMin());
            this.hitungPlus=String.valueOf(K1.hitungPlus());
            this.hitungArg="KESALAHAN";
            this.hitungKon="KESALAHAN";
            this.hitungMod="KESALAHAN";
            this.hitungKuadrat="KESALAHAN";
            this.hitungKubik="KESALAHAN";
            this.hitungPolar="KESALAHAN";
        }else if(rbtZ1.isSelected()&&rbtHasil.isSelected()){
            operasi2();
            K1.setR1(Double.parseDouble(txtR1.getText()));
            K1.setR2(R3);
            K1.setI1(Double.parseDouble(txtI1.getText()));
            K1.setI2(I3);
            this.hitungKali=String.valueOf(K1.hitungKali());
            this.hitungMin=String.valueOf(K1.hitungMin());
            this.hitungPlus=String.valueOf(K1.hitungPlus());
            this.hitungArg="KESALAHAN";
            this.hitungKon="KESALAHAN";
            this.hitungMod="KESALAHAN";
            this.hitungKuadrat="KESALAHAN";
            this.hitungKubik="KESALAHAN";
            this.hitungPolar="KESALAHAN";
         }else if(rbtZ2.isSelected()&&rbtHasil.isSelected()){
            operasi2();
            K1.setR1(Double.parseDouble(txtR2.getText()));
            K1.setR2(R3);
            K1.setI1(Double.parseDouble(txtI2.getText()));
            K1.setI2(I3);
            this.hitungKali=String.valueOf(K1.hitungKali());
            this.hitungMin=String.valueOf(K1.hitungMin());
            this.hitungPlus=String.valueOf(K1.hitungPlus());
            this.hitungArg="KESALAHAN";
            this.hitungKon="KESALAHAN";
            this.hitungMod="KESALAHAN";
            this.hitungKuadrat="KESALAHAN";
            this.hitungKubik="KESALAHAN";
            this.hitungPolar="KESALAHAN";
        } else if(rbtZ1.isSelected()){
            K1.setR1(Double.parseDouble(txtR1.getText()));
            K1.setI1(Double.parseDouble(txtI1.getText()));
            this.hitungKali="KESALAHAN";
            this.hitungMin="KESALAHAN";
            this.hitungPlus="KESALAHAN";
            this.hitungArg=String.valueOf(K1.hitungArg(Double.parseDouble(txtR1.getText()), Double.parseDouble(txtI1.getText())));
            this.hitungKon=String.valueOf(K1.hitungKon(Double.parseDouble(txtR1.getText()), Double.parseDouble(txtI1.getText())));
            this.hitungMod=String.valueOf(K1.hitungMod(Double.parseDouble(txtR1.getText()), Double.parseDouble(txtI1.getText())));
            this.hitungKuadrat=String.valueOf(K1.hitungKuadrat(Double.parseDouble(txtR1.getText()), Double.parseDouble(txtI1.getText())));
            this.hitungKubik=String.valueOf( K1.hitungKubik(Double.parseDouble(txtR1.getText()), Double.parseDouble(txtI1.getText())));
            this.hitungPolar=String.valueOf(K1.hitungPolar(Double.parseDouble(txtR1.getText()), Double.parseDouble(txtI1.getText())));
        }else if(rbtZ2.isSelected()){
            
            K1.setR1(Double.parseDouble(txtR2.getText()));
            K1.setI1(Double.parseDouble(txtI2.getText()));
            this.hitungKali="KESALAHAN";
            this.hitungMin="KESALAHAN";
            this.hitungPlus="KESALAHAN";
            this.hitungArg=String.valueOf( K1.hitungArg(Double.parseDouble(txtR2.getText()), Double.parseDouble(txtI2.getText())));
            this.hitungKon=String.valueOf(K1.hitungKon(Double.parseDouble(txtR2.getText()), Double.parseDouble(txtI2.getText())));
            this.hitungMod=String.valueOf(K1.hitungMod(Double.parseDouble(txtR2.getText()), Double.parseDouble(txtI2.getText())));
            this.hitungKuadrat=String.valueOf(K1.hitungKuadrat(Double.parseDouble(txtR2.getText()), Double.parseDouble(txtI2.getText())));
            this.hitungKubik=String.valueOf(K1.hitungKubik(Double.parseDouble(txtR2.getText()), Double.parseDouble(txtI2.getText())));
            this.hitungPolar=String.valueOf(K1.hitungPolar(Double.parseDouble(txtR2.getText()), Double.parseDouble(txtI2.getText())));
        }else if(rbtHasil.isSelected()){
            operasi2();
            K1.setR1(R3);
            K1.setI1(I3);
            this.hitungKali="KESALAHAN";
            this.hitungMin="KESALAHAN";
            this.hitungPlus="KESALAHAN";
            this.hitungArg=String.valueOf( K1.hitungArg(R3, I3));
            this.hitungKon=String.valueOf(K1.hitungKon(R3, I3));
            this.hitungMod=String.valueOf(K1.hitungMod(R3, I3));
            this.hitungKuadrat=String.valueOf(K1.hitungKuadrat(R3, I3));
            this.hitungKubik=String.valueOf(K1.hitungKubik(R3, I3));
            this.hitungPolar=String.valueOf(K1.hitungPolar(R3, I3));
        }
    }
    public void munculZ1(){
        if(Double.parseDouble(txtI1.getText())>=0){
            txtDisplay.append("Z1 : " + String.valueOf(txtR1.getText()+ "+" +txtI1.getText()) + "i\n");
        }else{
            txtDisplay.append("Z1 : " + String.valueOf(txtR1.getText()+ "" +txtI1.getText()) + "i\n");
        }
    }
    public void munculZ2(){
        if(Double.parseDouble(txtI2.getText())>=0){
            txtDisplay.append("Z2 : " + String.valueOf(txtR2.getText()+ "+" +txtI2.getText()) + "i\n");
        }else{
        txtDisplay.append("Z2 : " + String.valueOf(txtR2.getText()+ "" + txtI2.getText()) + "i\n");
        }
    }
    
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        Background = new javax.swing.JPanel();
        InputData = new javax.swing.JPanel();
        rbtZ1 = new javax.swing.JRadioButton();
        rbtZ2 = new javax.swing.JRadioButton();
        rbtHasil = new javax.swing.JRadioButton();
        txtR1 = new javax.swing.JTextField();
        txtI1 = new javax.swing.JTextField();
        txtI2 = new javax.swing.JTextField();
        txtHasil = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btZ1 = new javax.swing.JButton();
        btZ2 = new javax.swing.JButton();
        txtR2 = new javax.swing.JTextField();
        Display = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDisplay = new javax.swing.JTextArea();
        cbWarna = new javax.swing.JComboBox<>();
        Operasi = new javax.swing.JPanel();
        btMod = new javax.swing.JButton();
        btPlus = new javax.swing.JButton();
        btKuadrat = new javax.swing.JButton();
        btArg = new javax.swing.JButton();
        btMin = new javax.swing.JButton();
        btKubik = new javax.swing.JButton();
        btKon = new javax.swing.JButton();
        btKali = new javax.swing.JButton();
        btPolar = new javax.swing.JButton();
        btClear = new javax.swing.JButton();
        btCopy = new javax.swing.JButton();
        btClose = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        InputData.setBorder(javax.swing.BorderFactory.createTitledBorder("Input data"));

        rbtZ1.setText("Bilangan Komplek 1 (Z1)");

        rbtZ2.setText("Bilangan Komplek 2 (Z2)");

        rbtHasil.setText("Hasil Operasi");
        rbtHasil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtHasilActionPerformed(evt);
            }
        });

        txtR1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtR1ActionPerformed(evt);
            }
        });

        txtHasil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHasilActionPerformed(evt);
            }
        });

        jLabel1.setText("+");

        jLabel2.setText("+");

        jLabel3.setText("i");

        jLabel4.setText("i");

        btZ1.setText(">>");
        btZ1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btZ1ActionPerformed(evt);
            }
        });

        btZ2.setText(">>");
        btZ2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btZ2ActionPerformed(evt);
            }
        });

        txtR2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtR2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout InputDataLayout = new javax.swing.GroupLayout(InputData);
        InputData.setLayout(InputDataLayout);
        InputDataLayout.setHorizontalGroup(
            InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InputDataLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(rbtZ1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(rbtZ2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(rbtHasil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InputDataLayout.createSequentialGroup()
                        .addGroup(InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtR1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtR2, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtI1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtI2, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                        .addGap(12, 12, 12)
                        .addGroup(InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(InputDataLayout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btZ1, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(InputDataLayout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 9, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btZ2, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(txtHasil, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        InputDataLayout.setVerticalGroup(
            InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InputDataLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtR1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbtZ1)
                    .addComponent(jLabel1)
                    .addComponent(txtI1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(btZ1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbtZ2)
                    .addComponent(txtI2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel4)
                    .addComponent(btZ2)
                    .addComponent(txtR2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(InputDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtHasil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rbtHasil))
                .addContainerGap(11, Short.MAX_VALUE))
        );

        Display.setBorder(javax.swing.BorderFactory.createTitledBorder("Display"));

        txtDisplay.setColumns(20);
        txtDisplay.setRows(5);
        jScrollPane1.setViewportView(txtDisplay);

        javax.swing.GroupLayout DisplayLayout = new javax.swing.GroupLayout(Display);
        Display.setLayout(DisplayLayout);
        DisplayLayout.setHorizontalGroup(
            DisplayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, DisplayLayout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );
        DisplayLayout.setVerticalGroup(
            DisplayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(DisplayLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane1)
                .addGap(25, 25, 25))
        );

        cbWarna.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Putih", "Merah", "Biru", "Hijau", "Hitam", "Abu", "Magenta" }));
        cbWarna.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbWarnaActionPerformed(evt);
            }
        });

        Operasi.setBorder(javax.swing.BorderFactory.createTitledBorder("Operasi"));

        btMod.setText("Modulus");
        btMod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btModActionPerformed(evt);
            }
        });

        btPlus.setText("Tambah");
        btPlus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btPlusActionPerformed(evt);
            }
        });

        btKuadrat.setText("x^2");
        btKuadrat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btKuadratActionPerformed(evt);
            }
        });

        btArg.setText("Argument");
        btArg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btArgActionPerformed(evt);
            }
        });

        btMin.setText("Kurang");
        btMin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btMinActionPerformed(evt);
            }
        });

        btKubik.setText("x^3");
        btKubik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btKubikActionPerformed(evt);
            }
        });

        btKon.setText("Konjugate");
        btKon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btKonActionPerformed(evt);
            }
        });

        btKali.setText("Kali");
        btKali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btKaliActionPerformed(evt);
            }
        });

        btPolar.setText("Polar");
        btPolar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btPolarActionPerformed(evt);
            }
        });

        btClear.setText("Clear");
        btClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btClearActionPerformed(evt);
            }
        });

        btCopy.setText("Salin Hasil");
        btCopy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCopyActionPerformed(evt);
            }
        });

        btClose.setText("Close");
        btClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCloseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout OperasiLayout = new javax.swing.GroupLayout(Operasi);
        Operasi.setLayout(OperasiLayout);
        OperasiLayout.setHorizontalGroup(
            OperasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, OperasiLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(OperasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btCopy, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btClose, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(OperasiLayout.createSequentialGroup()
                        .addComponent(btClear, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(OperasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btKuadrat, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btMod, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btPlus, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(OperasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btArg, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE)
                            .addComponent(btKubik, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE)
                            .addComponent(btMin, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(OperasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btKali, javax.swing.GroupLayout.DEFAULT_SIZE, 86, Short.MAX_VALUE)
                            .addComponent(btPolar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btKon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(18, 18, 18))
        );
        OperasiLayout.setVerticalGroup(
            OperasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(OperasiLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(OperasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btClear, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, OperasiLayout.createSequentialGroup()
                        .addGroup(OperasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btMod)
                            .addComponent(btArg)
                            .addComponent(btKon))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(OperasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btPlus)
                            .addComponent(btMin)
                            .addComponent(btKali))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(OperasiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btKuadrat)
                            .addComponent(btKubik)
                            .addComponent(btPolar))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btCopy)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btClose)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jLabel5.setText("by Nailus-112 & Lia-125");

        javax.swing.GroupLayout BackgroundLayout = new javax.swing.GroupLayout(Background);
        Background.setLayout(BackgroundLayout);
        BackgroundLayout.setHorizontalGroup(
            BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, BackgroundLayout.createSequentialGroup()
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel5))
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(InputData, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Operasi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                        .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(Display, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbWarna, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(27, 27, 27))
        );
        BackgroundLayout.setVerticalGroup(
            BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(BackgroundLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(BackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, BackgroundLayout.createSequentialGroup()
                        .addComponent(Display, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cbWarna, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(BackgroundLayout.createSequentialGroup()
                        .addComponent(InputData, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Operasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>                        
   
    private void btPolarActionPerformed(java.awt.event.ActionEvent evt) {                                        
        operasi();       
        txtHasil.setText(this.hitungPolar);
    }                                       

    private void btModActionPerformed(java.awt.event.ActionEvent evt) {                                      
        operasi();
        txtHasil.setText(this.hitungMod);
    }                                     

    private void txtR1ActionPerformed(java.awt.event.ActionEvent evt) {                                      
       
    }                                     

    private void txtR2ActionPerformed(java.awt.event.ActionEvent evt) {                                      
        // TODO add your handling code here:
    }                                     

    private void btArgActionPerformed(java.awt.event.ActionEvent evt) {                                      
        operasi();
        txtHasil.setText(this.hitungArg);
    }                                     

    private void btKonActionPerformed(java.awt.event.ActionEvent evt) {                                      
        operasi();
        txtHasil.setText(this.hitungKon);
    }                                     

    private void btPlusActionPerformed(java.awt.event.ActionEvent evt) {                                       
        operasi();
        txtHasil.setText(this.hitungPlus);
    }                                      

    private void btMinActionPerformed(java.awt.event.ActionEvent evt) {                                      
        operasi();
        txtHasil.setText(this.hitungMin);
    }                                     

    private void btKaliActionPerformed(java.awt.event.ActionEvent evt) {                                       
        operasi();
        txtHasil.setText(this.hitungKali);
    }                                      

    private void btKuadratActionPerformed(java.awt.event.ActionEvent evt) {                                          
        operasi();
        txtHasil.setText(this.hitungKuadrat);
    }                                         

    private void btKubikActionPerformed(java.awt.event.ActionEvent evt) {                                        
        operasi();
        txtHasil.setText(this.hitungKubik);
    }                                       

    private void btCopyActionPerformed(java.awt.event.ActionEvent evt) {                                       
        txtDisplay.append(String.valueOf((txtHasil.getText())));
        String W = (String.valueOf(cbWarna.getSelectedItem()));
        switch (W) {
            case "Putih":
                txtDisplay.setBackground(Color.WHITE);
                break;
            case "Merah":
                txtDisplay.setBackground(Color.RED);
                break;
            case "Biru":
                txtDisplay.setBackground(Color.BLUE);
                break;
            case "Hijau":
                txtDisplay.setBackground(Color.GREEN);
                break;
            case "Hitam" :
                txtDisplay.setBackground(Color.BLACK);
                break;
            case "Abu" :
                txtDisplay.setBackground(Color.GRAY);
                break;
            case "Magenta" :
                txtDisplay.setBackground(Color.MAGENTA);
                break;
            default:
                break;
        }
       

    }                                      

    private void cbWarnaActionPerformed(java.awt.event.ActionEvent evt) {                                        
        // TODO add your handling code here:
    }                                       

    private void btZ1ActionPerformed(java.awt.event.ActionEvent evt) {                                     
        munculZ1();
    }                                    

    private void btZ2ActionPerformed(java.awt.event.ActionEvent evt) {                                     
        munculZ2();
    }                                    

    private void btCloseActionPerformed(java.awt.event.ActionEvent evt) {                                        
       System.exit(0);
    }                                       

    private void btClearActionPerformed(java.awt.event.ActionEvent evt) {                                        
        // TODO add your handling code here:
        rbtZ1.setSelected(false);
        rbtZ2.setSelected(false);
        rbtHasil.setSelected(false);
        txtR1.setText("");
        txtR2.setText("");
        txtI1.setText("");
        txtI2.setText("");
        txtHasil.setText("");
        txtDisplay.setText("");
    }                                       

    private void txtHasilActionPerformed(java.awt.event.ActionEvent evt) {                                         
        // TODO add your handling code here:
    }                                        

    private void rbtHasilActionPerformed(java.awt.event.ActionEvent evt) {                                         
        // TODO add your handling code here:
        
    }                                        

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(GUIKalkulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GUIKalkulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GUIKalkulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GUIKalkulator.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GUIKalkulator().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                     
    private javax.swing.JPanel Background;
    private javax.swing.JPanel Display;
    private javax.swing.JPanel InputData;
    private javax.swing.JPanel Operasi;
    private javax.swing.JButton btArg;
    private javax.swing.JButton btClear;
    private javax.swing.JButton btClose;
    private javax.swing.JButton btCopy;
    private javax.swing.JButton btKali;
    private javax.swing.JButton btKon;
    private javax.swing.JButton btKuadrat;
    private javax.swing.JButton btKubik;
    private javax.swing.JButton btMin;
    private javax.swing.JButton btMod;
    private javax.swing.JButton btPlus;
    private javax.swing.JButton btPolar;
    private javax.swing.JButton btZ1;
    private javax.swing.JButton btZ2;
    private javax.swing.JComboBox<String> cbWarna;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton rbtHasil;
    private javax.swing.JRadioButton rbtZ1;
    private javax.swing.JRadioButton rbtZ2;
    private javax.swing.JTextArea txtDisplay;
    private javax.swing.JTextField txtHasil;
    private javax.swing.JTextField txtI1;
    private javax.swing.JTextField txtI2;
    private javax.swing.JTextField txtR1;
    private javax.swing.JTextField txtR2;
    // End of variables declaration                   
}
