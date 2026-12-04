/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Index;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Omar Yoval Aviles
 */
public class Ventas1 extends javax.swing.JFrame {
 Connection con=null;
      Statement stmt=null;
       
    /**
     * Creates new form Ventas1
     */
    public Ventas1() {
        initComponents();
        setTitle("@Bombos CORPORACION");
        setLocationRelativeTo(null);
        setResizable(false);
        eliminarproductos();
        mostrartabla();
    }
public void eliminarproductos(){
try {

            String url = "jdbc:mysql://localhost:3306/elydenn";
            String usuario = "root";
            String contraseña = "root";

            Class.forName("com.mysql.jdbc.Driver").newInstance();
            con = DriverManager.getConnection(url,usuario,contraseña);
            if ( con != null )
            System.out.println("Se ha establecido una conexión a la base de datos " +
                "\n " + url );

            stmt = con.createStatement();
               stmt.executeUpdate(" DELETE from registrop Where cantidad<=0;");
                System.out.println("Se han eliminado los registros " +  "\n " + url );
        } catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Registro.class.getName()).log(Level.SEVERE, null, ex);
        }

        finally {
            if (con != null) {
                try {
                    con.close();
                    stmt.close();
                } catch ( SQLException e ) {
                    System.out.println( e.getMessage());
                }
            }
        }
}
public void confirmar(){
    String cadena2,cadena3,cadena4,cadena5,cadena6;

        cadena2 = rb_id.getText();
        cadena3 = rb_producto.getText();
        cadena4 = rb_descrip.getText();
        cadena5 = rb_precio.getText();
        cadena6 = rb_cantidad.getText();
         
        String p;
        double a;
        p=rb_existen.getText();
        a=Double.parseDouble(p);
      
    try {

                String url = "jdbc:mysql://localhost:3306/elydenn";
                String usuario = "root";
                String contraseña = "root";

                Class.forName("com.mysql.jdbc.Driver").newInstance();
                con = DriverManager.getConnection(url,usuario,contraseña);
                if ( con != null )
                System.out.println("Se ha establecido una conexión a la base de datos " +
                    "\n " + url );

                stmt = con.createStatement();
       if(a<=0){
      
       javax.swing.JOptionPane.showMessageDialog(this,"¡No hay prodcutos suficientes en existencia! \n","AVISO!",javax.swing.JOptionPane.INFORMATION_MESSAGE);
            
       }else if(a>=1){
                stmt.executeUpdate("INSERT INTO registrov VALUES(default, '"+cadena2+"','"+cadena3+"','"+cadena4+"','" +cadena5+"','"+cadena6+"')");
                stmt.executeUpdate("UPDATE registrop SET cantidad=cantidad - '"+cadena6+"' Where codigo='"+cadena2+"' AND cantidad>=1;");
                 javax.swing.JOptionPane.showMessageDialog(this,"Los valores han sido ingresados a la base de datos  \n","AVISO!",javax.swing.JOptionPane.INFORMATION_MESSAGE);
      
       }   
              
      
               
               
        // if(actualizar.isSelected()){
          //   javax.swing.JOptionPane.showMessageDialog(this,"gfasgsa  \n","AVISO!",javax.swing.JOptionPane.INFORMATION_MESSAGE);
      
        //stmt.executeUpdate("UPDATE registrop SET cantidad=cantidad - '"+cadena6+"' Where codigo='"+cadena2+"' AND cantidad>=1;");
         //}
             
            
          } catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException ex) {
                Logger.getLogger(Registro.class.getName()).log(Level.SEVERE, null, ex);
            }

            finally {
                if (con != null) {
                    try {
                        con.close();
                        stmt.close();
                    } catch ( SQLException e ) {
                        System.out.println( e.getMessage());
                    }
                }
            }
}
public void mostrartabla(){
 try {

            String url = "jdbc:mysql://localhost:3306/elydenn";
            String usuario = "root";
            String contraseña = "root";

            Class.forName("com.mysql.jdbc.Driver").newInstance();
            con = DriverManager.getConnection(url,usuario,contraseña);
            if ( con != null )
            System.out.println("Se ha establecido una conexión a la base de datos " +
                "\n " + url );

            stmt = con.createStatement();


            ResultSet rst = stmt.executeQuery(" select *from registrov;");
            ResultSetMetaData rsMd=rst.getMetaData();
            int numeroColumnas =rsMd.getColumnCount();
            
            DefaultTableModel modelo=new DefaultTableModel();
            this.rb_tablec.setModel(modelo);
             modelo.fireTableDataChanged();
            for(int x=1;x<=numeroColumnas;x++){
            modelo.addColumn(rsMd.getColumnLabel(x));
            }
            while(rst.next()){
            Object [] fila=new Object [numeroColumnas];
            for(int y=0;y<numeroColumnas;y++){
            fila[y]=rst.getObject(y+1);
            }
            modelo.addRow(fila);
                    }
            

        } catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Registro.class.getName()).log(Level.SEVERE, null, ex);
        }

        finally {
            if (con != null) {
                try {
                    con.close();
                    stmt.close();
                } catch ( SQLException e ) {
                    System.out.println( e.getMessage());
                }
            }
        }
 }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        Inicio = new javax.swing.JPanel();
        Salir = new javax.swing.JButton();
        jLabel15 = new javax.swing.JLabel();
        Registro = new javax.swing.JPanel();
        btn_venta = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        rb_id = new javax.swing.JTextField();
        rb_producto = new javax.swing.JTextField();
        rb_descrip = new javax.swing.JTextField();
        rb_cantidad = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        rb_precio = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        rb_result5 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        rb_existen = new javax.swing.JTextField();
        btn_venta1 = new javax.swing.JButton();
        Consulta = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        rb_idc = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        rb_tablec = new javax.swing.JTable();
        rb_mostarc = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu_salir = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenu_Ventanas = new javax.swing.JMenu();
        jMenu_registr1 = new javax.swing.JMenuItem();
        jMenu_ganan = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(240, 240, 228));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel2.setText("REGISTRO DE VENTAS");

        jTabbedPane1.setAlignmentX(1.0F);
        jTabbedPane1.setAlignmentY(1.0F);
        jTabbedPane1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jTabbedPane1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N

        Inicio.setBackground(new java.awt.Color(255, 255, 255));

        Salir.setBackground(new java.awt.Color(204, 204, 204));
        Salir.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        Salir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/regresar.png"))); // NOI18N
        Salir.setText("Regresar");
        Salir.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 0, 255)));
        Salir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirActionPerformed(evt);
            }
        });

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/BOMBOS2.png"))); // NOI18N

        javax.swing.GroupLayout InicioLayout = new javax.swing.GroupLayout(Inicio);
        Inicio.setLayout(InicioLayout);
        InicioLayout.setHorizontalGroup(
            InicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, InicioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Salir, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel15)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        InicioLayout.setVerticalGroup(
            InicioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, InicioLayout.createSequentialGroup()
                .addContainerGap(312, Short.MAX_VALUE)
                .addComponent(Salir)
                .addGap(63, 63, 63))
            .addGroup(InicioLayout.createSequentialGroup()
                .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Inicio", Inicio);

        Registro.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btn_venta.setBackground(new java.awt.Color(204, 204, 204));
        btn_venta.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        btn_venta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/hucha.png"))); // NOI18N
        btn_venta.setText("Vender");
        btn_venta.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 0, 255)));
        btn_venta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_venta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ventaActionPerformed(evt);
            }
        });

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("CODIGO DE BARRAS");
        jLabel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        rb_id.setFont(new java.awt.Font("Monospaced", 0, 24)); // NOI18N
        rb_id.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        rb_id.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        rb_id.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                rb_idKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                rb_idKeyTyped(evt);
            }
        });

        rb_producto.setEditable(false);
        rb_producto.setBackground(new java.awt.Color(235, 235, 240));
        rb_producto.setFont(new java.awt.Font("Monospaced", 0, 24)); // NOI18N
        rb_producto.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        rb_producto.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        rb_producto.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        rb_producto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                rb_productoKeyTyped(evt);
            }
        });

        rb_descrip.setEditable(false);
        rb_descrip.setBackground(new java.awt.Color(235, 235, 240));
        rb_descrip.setColumns(4);
        rb_descrip.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        rb_descrip.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        rb_descrip.setAlignmentX(0.1F);
        rb_descrip.setAlignmentY(0.1F);
        rb_descrip.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        rb_descrip.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        rb_descrip.setDoubleBuffered(true);
        rb_descrip.setDragEnabled(true);
        rb_descrip.setFocusCycleRoot(true);
        rb_descrip.setMargin(new java.awt.Insets(1, 1, 1, 1));
        rb_descrip.setScrollOffset(5);
        rb_descrip.setSelectionEnd(12);
        rb_descrip.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                rb_descripKeyTyped(evt);
            }
        });

        rb_cantidad.setFont(new java.awt.Font("Monospaced", 0, 24)); // NOI18N
        rb_cantidad.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        rb_cantidad.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        rb_cantidad.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                rb_cantidadKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                rb_cantidadKeyTyped(evt);
            }
        });

        jLabel11.setBackground(new java.awt.Color(255, 255, 255));
        jLabel11.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("PRECIO");
        jLabel11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel10.setBackground(new java.awt.Color(255, 255, 255));
        jLabel10.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("DESCRIPCION");
        jLabel10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("PRODUCTO");
        jLabel8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel12.setBackground(new java.awt.Color(255, 255, 255));
        jLabel12.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("CANTIDAD");
        jLabel12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        rb_precio.setEditable(false);
        rb_precio.setBackground(new java.awt.Color(235, 235, 240));
        rb_precio.setFont(new java.awt.Font("Monospaced", 0, 24)); // NOI18N
        rb_precio.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        rb_precio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        rb_precio.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createEtchedBorder(), javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0))));

        rb_result5.setBackground(new java.awt.Color(51, 51, 0));
        rb_result5.setFont(new java.awt.Font("Arial", 2, 48)); // NOI18N
        rb_result5.setForeground(new java.awt.Color(51, 0, 51));
        rb_result5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jLabel13.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setText("Pagar:");
        jLabel13.setToolTipText("");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rb_result5, javax.swing.GroupLayout.DEFAULT_SIZE, 171, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, 177, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(63, Short.MAX_VALUE)
                .addComponent(rb_result5, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel5Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jLabel13)
                    .addContainerGap(122, Short.MAX_VALUE)))
        );

        jLabel14.setBackground(new java.awt.Color(255, 255, 255));
        jLabel14.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("En existencia");
        jLabel14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        rb_existen.setEditable(false);
        rb_existen.setBackground(new java.awt.Color(235, 235, 240));
        rb_existen.setFont(new java.awt.Font("Monospaced", 0, 24)); // NOI18N
        rb_existen.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        rb_existen.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        rb_existen.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                rb_existenKeyReleased(evt);
            }
        });

        btn_venta1.setBackground(new java.awt.Color(204, 204, 204));
        btn_venta1.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        btn_venta1.setText("Sueltos");
        btn_venta1.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 0, 255)));
        btn_venta1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_venta1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_venta1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout RegistroLayout = new javax.swing.GroupLayout(Registro);
        Registro.setLayout(RegistroLayout);
        RegistroLayout.setHorizontalGroup(
            RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RegistroLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RegistroLayout.createSequentialGroup()
                            .addComponent(jLabel5)
                            .addGap(87, 87, 87)
                            .addComponent(rb_id))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RegistroLayout.createSequentialGroup()
                            .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(rb_descrip, javax.swing.GroupLayout.DEFAULT_SIZE, 189, Short.MAX_VALUE)
                                .addComponent(rb_producto)
                                .addComponent(rb_precio)))
                        .addGroup(RegistroLayout.createSequentialGroup()
                            .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 277, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(RegistroLayout.createSequentialGroup()
                            .addGap(329, 329, 329)
                            .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(rb_cantidad)
                                .addComponent(rb_existen))))
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(59, 59, 59)
                .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_venta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_venta1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        RegistroLayout.setVerticalGroup(
            RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RegistroLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(RegistroLayout.createSequentialGroup()
                        .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(rb_id))
                        .addGap(13, 13, 13)
                        .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(rb_producto))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(RegistroLayout.createSequentialGroup()
                                .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(51, 51, 51))
                            .addComponent(rb_descrip, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(RegistroLayout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(RegistroLayout.createSequentialGroup()
                        .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(rb_precio))
                        .addGap(18, 18, 18)
                        .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(rb_existen))
                        .addGap(11, 11, 11)
                        .addGroup(RegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(rb_cantidad, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(RegistroLayout.createSequentialGroup()
                        .addComponent(btn_venta)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn_venta1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(392, 392, 392))
        );

        jTabbedPane1.addTab("Venta de productos", Registro);

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel6.setText("CODIGO DE BARRAS");
        jLabel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        rb_idc.setFont(new java.awt.Font("Monospaced", 0, 18)); // NOI18N
        rb_idc.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        rb_idc.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        rb_idc.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                rb_idcKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                rb_idcKeyTyped(evt);
            }
        });

        rb_tablec.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        rb_tablec.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Id venta", "Codigo", "Nombre", "Descripcion", "Precio", "Existencia"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(rb_tablec);
        if (rb_tablec.getColumnModel().getColumnCount() > 0) {
            rb_tablec.getColumnModel().getColumn(0).setResizable(false);
        }

        rb_mostarc.setBackground(new java.awt.Color(204, 204, 204));
        rb_mostarc.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        rb_mostarc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/ojo.png"))); // NOI18N
        rb_mostarc.setText("Actualizar");
        rb_mostarc.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 0, 255)));
        rb_mostarc.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        rb_mostarc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_mostarcActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout ConsultaLayout = new javax.swing.GroupLayout(Consulta);
        Consulta.setLayout(ConsultaLayout);
        ConsultaLayout.setHorizontalGroup(
            ConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ConsultaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ConsultaLayout.createSequentialGroup()
                        .addComponent(jScrollPane2)
                        .addContainerGap())
                    .addGroup(ConsultaLayout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(18, 18, 18)
                        .addComponent(rb_idc, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 87, Short.MAX_VALUE)
                        .addComponent(rb_mostarc, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(53, 53, 53))))
        );
        ConsultaLayout.setVerticalGroup(
            ConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ConsultaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ConsultaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(rb_idc, javax.swing.GroupLayout.Alignment.TRAILING))
                    .addComponent(rb_mostarc, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 347, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Consulta de ventas", Consulta);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(181, 181, 181)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 423, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 813, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 478, Short.MAX_VALUE))
        );

        jMenu_salir.setText("Inicio");

        jMenuItem1.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_ESCAPE, java.awt.event.InputEvent.CTRL_MASK));
        jMenuItem1.setText("Salir");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu_salir.add(jMenuItem1);

        jMenuBar1.add(jMenu_salir);

        jMenu_Ventanas.setText("Edit");

        jMenu_registr1.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_1, java.awt.event.InputEvent.CTRL_MASK));
        jMenu_registr1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/nota1.png"))); // NOI18N
        jMenu_registr1.setText("Registro");
        jMenu_registr1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu_registr1ActionPerformed(evt);
            }
        });
        jMenu_Ventanas.add(jMenu_registr1);

        jMenu_ganan.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_3, java.awt.event.InputEvent.CTRL_MASK));
        jMenu_ganan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/analitica1.png"))); // NOI18N
        jMenu_ganan.setText("Ganancias");
        jMenu_ganan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu_gananActionPerformed(evt);
            }
        });
        jMenu_Ventanas.add(jMenu_ganan);

        jMenuBar1.add(jMenu_Ventanas);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_ventaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ventaActionPerformed
 String cadena2,cadena3,cadena4,cadena5,cadena6;

        cadena2 = rb_id.getText();
        cadena3 = rb_producto.getText();
        cadena4 = rb_descrip.getText();
        cadena5 = rb_precio.getText();
        cadena6 = rb_cantidad.getText();
         
        String p;
        double a;
        p=rb_existen.getText();
        a=Double.parseDouble(p);
      
       
        if (rb_id.getText().equals("") && (rb_cantidad.getText().equals("")) )  {

            javax.swing.JOptionPane.showMessageDialog(this,"Ningun campo deve permanecer vacio! \n","AVISO!",javax.swing.JOptionPane.INFORMATION_MESSAGE);
            rb_id.requestFocus();
            
        } else {
            if(JOptionPane.showConfirmDialog(rootPane,"Confirmar compra","Mensaje de confirmacion ",
               JOptionPane.WARNING_MESSAGE,
               JOptionPane.YES_OPTION)
               ==JOptionPane.YES_OPTION){
            confirmar();
            }
            
              }
          this.rb_result5.setText("");
        this.rb_existen.setText("");
        this.rb_producto.setText("");
        this.rb_descrip.setText("");
        this.rb_cantidad.setText("");
        this.rb_id.setText("");
        this.rb_precio.setText("");
    }//GEN-LAST:event_btn_ventaActionPerformed

    private void rb_idKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rb_idKeyTyped
        char car = evt.getKeyChar();
        if( rb_id.getText().length()>=9 )
        evt.consume();
        if(( car<'0' || car>'9' ))
        evt.consume();
    }//GEN-LAST:event_rb_idKeyTyped

    private void rb_idcKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rb_idcKeyTyped
        char car = evt.getKeyChar();
        if( rb_id.getText().length()>=9 )
        evt.consume();
        if(( car<'0' || car>'9' ))
        evt.consume();
    }//GEN-LAST:event_rb_idcKeyTyped

    private void rb_cantidadKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rb_cantidadKeyReleased
         String p,c;
        double a,b,r;
        p=rb_precio.getText();
        c=rb_cantidad.getText();
        a=Double.parseDouble(p);
        b=Double.parseDouble(c);
        r=a*b;
        rb_result5.setText("$"+r);
    }//GEN-LAST:event_rb_cantidadKeyReleased

    private void SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirActionPerformed
       Inicio obj=new Inicio();
       obj.setVisible(true);
        dispose();
    }//GEN-LAST:event_SalirActionPerformed

    private void rb_idKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rb_idKeyReleased
       String cadena2;
        cadena2 = rb_id.getText();
        

            rb_id.requestFocus();
       

        //else {
        try {

            String url = "jdbc:mysql://localhost:3306/elydenn";
            String usuario = "root";
            String contraseña = "root";

            Class.forName("com.mysql.jdbc.Driver").newInstance();
            con = DriverManager.getConnection(url,usuario,contraseña);
            if ( con != null )
            System.out.println("Se ha establecido una conexión a la base de datos " +
                "\n " + url );

            stmt = con.createStatement();
            ResultSet registro = stmt.executeQuery("select * from registrop where codigo="+cadena2);
            if (registro.next()==true){
                
               rb_producto.setText(registro.getString("producto"));
                rb_descrip.setText(registro.getString("descripcion"));
                rb_precio.setText(registro.getString("precio"));
                rb_existen.setText(registro.getString("cantidad"));
               
            }else
           JOptionPane.showMessageDialog(this,"No existe un producto con dicho código \n","AVISO!",javax.swing.JOptionPane.INFORMATION_MESSAGE);
        } catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Registro.class.getName()).log(Level.SEVERE, null, ex);
        }

        finally {
            if (con != null) {
                try {
                    con.close();
                    stmt.close();
                } catch ( SQLException e ) {
                    System.out.println( e.getMessage());
                }
            }
        }
        this.rb_idc.setText("");
        
    }//GEN-LAST:event_rb_idKeyReleased

    private void rb_existenKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rb_existenKeyReleased
     
    }//GEN-LAST:event_rb_existenKeyReleased

    private void rb_cantidadKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rb_cantidadKeyTyped
      char car = evt.getKeyChar();
        if( rb_id.getText().length()>=4 ) 
            evt.consume();
        if(( car<'0' || car>'9' ))
        evt.consume();
    }//GEN-LAST:event_rb_cantidadKeyTyped

    private void rb_idcKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rb_idcKeyReleased
                             
  String cadena2;
        cadena2 = rb_idc.getText();
 try {

            String url = "jdbc:mysql://localhost:3306/elydenn";
            String usuario = "root";
            String contraseña = "root";

            Class.forName("com.mysql.jdbc.Driver").newInstance();
            con = DriverManager.getConnection(url,usuario,contraseña);
            if ( con != null )
            System.out.println("Se ha establecido una conexión a la base de datos " +
                "\n " + url );

            stmt = con.createStatement();


            ResultSet rst = stmt.executeQuery("select * from registrov where codigo="+cadena2);
            ResultSetMetaData rsMd=rst.getMetaData();
            int numeroColumnas =rsMd.getColumnCount();
            
            DefaultTableModel modelo=new DefaultTableModel();
              this.rb_tablec.setModel(modelo);
            modelo.fireTableDataChanged();
            for(int x=1;x<=numeroColumnas;x++){
            modelo.addColumn(rsMd.getColumnLabel(x));
            }
            while(rst.next()){
            Object [] fila=new Object [numeroColumnas];
            for(int y=0;y<numeroColumnas;y++){
            fila[y]=rst.getObject(y+1);
            }
            modelo.addRow(fila);
                    }
            

        } catch (InstantiationException | IllegalAccessException | ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Registro.class.getName()).log(Level.SEVERE, null, ex);
        }

        finally {
            if (con != null) {
                try {
                    con.close();
                    stmt.close();
                } catch ( SQLException e ) {
                    System.out.println( e.getMessage());
                }
            }
        }
                                 
    
        
        
        
        
    }//GEN-LAST:event_rb_idcKeyReleased

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        Inicio obj=new Inicio();
        obj.setVisible(true);
        dispose();
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void rb_mostarcActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_mostarcActionPerformed
        mostrartabla();
    }//GEN-LAST:event_rb_mostarcActionPerformed

    private void jMenu_registr1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu_registr1ActionPerformed
        conf obj=new conf();
        obj.setVisible(true);
        dispose();
    }//GEN-LAST:event_jMenu_registr1ActionPerformed

    private void jMenu_gananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu_gananActionPerformed
        Ganancias obj=new Ganancias();
        obj.setVisible(true);
        dispose();
    }//GEN-LAST:event_jMenu_gananActionPerformed

    private void rb_productoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rb_productoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_rb_productoKeyTyped

    private void rb_descripKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rb_descripKeyTyped
 char ent=evt.getKeyChar();
        if((ent<'a'||ent>'z')&&(ent<'A'||ent>'Z')&&(ent<' '||ent>' ' ) && (ent<'Ñ'||ent>'ñ')  && (ent<'1'||ent>'9') || (rb_descrip.getText().length()==45)&&
            (!Character.isDigit(evt.getKeyChar())&& evt.getKeyChar()!='.')|| (rb_precio.getText().length()==6) )
        evt.consume();
    // TODO add your handling code here:
    }//GEN-LAST:event_rb_descripKeyTyped

    private void btn_venta1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_venta1ActionPerformed
       Sueltos obj=new Sueltos();
    obj.setVisible(true);
    dispose();
    }//GEN-LAST:event_btn_venta1ActionPerformed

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
            java.util.logging.Logger.getLogger(Ventas1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Ventas1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Ventas1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Ventas1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventas1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Consulta;
    private javax.swing.JPanel Inicio;
    private javax.swing.JPanel Registro;
    private javax.swing.JButton Salir;
    private javax.swing.JButton btn_venta;
    private javax.swing.JButton btn_venta1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenu jMenu_Ventanas;
    private javax.swing.JMenuItem jMenu_ganan;
    private javax.swing.JMenuItem jMenu_registr1;
    private javax.swing.JMenu jMenu_salir;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField rb_cantidad;
    private javax.swing.JTextField rb_descrip;
    private javax.swing.JTextField rb_existen;
    private javax.swing.JTextField rb_id;
    private javax.swing.JTextField rb_idc;
    private javax.swing.JButton rb_mostarc;
    private javax.swing.JTextField rb_precio;
    private javax.swing.JTextField rb_producto;
    private javax.swing.JLabel rb_result5;
    private javax.swing.JTable rb_tablec;
    // End of variables declaration//GEN-END:variables
}
