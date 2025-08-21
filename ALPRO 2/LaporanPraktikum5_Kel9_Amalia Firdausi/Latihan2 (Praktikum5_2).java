import java.util.ArrayList;
public class Praktikum5_2 extends javax.swing.JFrame {
    private final  String Nama;
    private final  String Sn;
    private final int Age;
    public Praktikum5_2(String Nama, String Sn, int Age) {
        initComponents();
        this.Nama = Nama;
        this.Sn = Sn;
        this.Age = Age;
   }
            
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt = new javax.swing.JTextArea();
        Cek1 = new javax.swing.JCheckBox();
        Cek2 = new javax.swing.JCheckBox();
        Cek3 = new javax.swing.JCheckBox();
        RBT1 = new javax.swing.JRadioButton();
        RBT2 = new javax.swing.JRadioButton();
        RBT3 = new javax.swing.JRadioButton();
        BTCancel = new javax.swing.JButton();
        BTKirim = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        txt.setColumns(20);
        txt.setRows(5);
        jScrollPane1.setViewportView(txt);

        Cek1.setText("Chess");
        Cek1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Cek1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Cek1ActionPerformed(evt);
            }
        });

        Cek2.setText("Checkers");
        Cek2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        Cek2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Cek2ActionPerformed(evt);
            }
        });

        Cek3.setText("Crossword");
        Cek3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        buttonGroup1.add(RBT1);
        RBT1.setText("E-Cash");
        RBT1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        buttonGroup1.add(RBT2);
        RBT2.setText("Credit");
        RBT2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        RBT2.setMaximumSize(new java.awt.Dimension(60, 21));
        RBT2.setMinimumSize(new java.awt.Dimension(60, 21));
        RBT2.setPreferredSize(new java.awt.Dimension(60, 21));

        buttonGroup1.add(RBT3);
        RBT3.setText("Debit");
        RBT3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        RBT3.setMaximumSize(new java.awt.Dimension(60, 21));
        RBT3.setMinimumSize(new java.awt.Dimension(60, 21));
        RBT3.setPreferredSize(new java.awt.Dimension(60, 21));
        RBT3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RBT3ActionPerformed(evt);
            }
        });

        BTCancel.setText("Cancel");
        BTCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTCancelActionPerformed(evt);
            }
        });

        BTKirim.setText("Submit");
        BTKirim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTKirimActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Cek1, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(Cek3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(Cek2, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addComponent(BTCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 91, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(RBT1, javax.swing.GroupLayout.DEFAULT_SIZE, 72, Short.MAX_VALUE)
                                    .addComponent(RBT2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(RBT3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addContainerGap(45, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(57, 57, 57)
                                .addComponent(BTKirim)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Cek1)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(Cek2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Cek3))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(RBT1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(RBT2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(RBT3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BTCancel)
                    .addComponent(BTKirim))
                .addContainerGap(33, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>                        

    private void RBT3ActionPerformed(java.awt.event.ActionEvent evt) {                                     

    }                                    

    private void Cek1ActionPerformed(java.awt.event.ActionEvent evt) {                                     

    }                                    

    private void BTKirimActionPerformed(java.awt.event.ActionEvent evt) {                                        

        String pay = null;
        if(RBT1.isSelected()){
            pay = "E-cash";
        }else if (RBT2.isSelected()){
            pay = "Credit";
        }else if (RBT3.isSelected()){
            pay = "Debit";
        }
        ArrayList Game = new ArrayList();
        if(Cek1.isSelected()){
            Game.add("Chess");
        }if(Cek2.isSelected()){
            Game.add("Checkers");
        }if(Cek3.isSelected()){
            Game.add("Crossword");
        }
        txt.setText("Name\t: " + this.Nama + "\nSurename\t: " + this.Sn + "\nAge\t: " + this.Age +" years old "+ "\nItem Game\t: "+Game+"\nPayment  \t: "+pay);
    }                                       

    private void BTCancelActionPerformed(java.awt.event.ActionEvent evt) {                                         
        System.exit(0);
    }                                        

    private void Cek2ActionPerformed(java.awt.event.ActionEvent evt) {                                     

    }                                    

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
            java.util.logging.Logger.getLogger(Praktikum5_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Praktikum5_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Praktikum5_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Praktikum5_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Praktikum5_2(" "," ",0).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify                     
    private javax.swing.JButton BTCancel;
    public javax.swing.JButton BTKirim;
    private javax.swing.JCheckBox Cek1;
    private javax.swing.JCheckBox Cek2;
    private javax.swing.JCheckBox Cek3;
    private javax.swing.JRadioButton RBT1;
    private javax.swing.JRadioButton RBT2;
    private javax.swing.JRadioButton RBT3;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txt;
    // End of variables declaration                   

}
