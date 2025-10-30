import java.awt.*;
import java.awt.event.*;

public class Menus extends Frame implements ActionListener {

    // Declare components
    MenuBar mb;
    Menu pages, edit, help;
    MenuItem loginItem, studentItem;

    Panel loginPanel, studentPanel;
    Label lblUser, lblPass, lblTitle, lblStudent;
    TextField txtUser, txtPass;
    Button btnLogin;

    public Menus() {
        // Frame settings
        setTitle("AWT MENU Practice");
        setSize(400, 300);
        setLayout(new BorderLayout());
        setBackground(Color.lightGray);

        // ----- MENU BAR -----
        mb = new MenuBar();

        pages = new Menu("Pages");
        edit = new Menu("Edit");
        help = new Menu("Help");

        loginItem = new MenuItem("Login");
        studentItem = new MenuItem("Student");

        // Add menu items
        pages.add(loginItem);
        pages.add(studentItem);

        // Add menus to menu bar
        mb.add(pages);
        mb.add(edit);
        mb.add(help);

        // Set the menu bar
        setMenuBar(mb);

        // ----- LOGIN PANEL -----
        loginPanel = new Panel(null);
        lblTitle = new Label("LOGIN PAGE");
        lblUser = new Label("Username:");
        lblPass = new Label("Password:");
        txtUser = new TextField();
        txtPass = new TextField();
        txtPass.setEchoChar('*');
        btnLogin = new Button("LOGIN");

        // Set component positions
        lblTitle.setBounds(150, 50, 100, 20);
        lblUser.setBounds(100, 90, 80, 20);
        txtUser.setBounds(180, 90, 120, 20);
        lblPass.setBounds(100, 120, 80, 20);
        txtPass.setBounds(180, 120, 120, 20);
        btnLogin.setBounds(150, 160, 80, 25);

        // Add components to login panel
        loginPanel.add(lblTitle);
        loginPanel.add(lblUser);
        loginPanel.add(txtUser);
        loginPanel.add(lblPass);
        loginPanel.add(txtPass);
        loginPanel.add(btnLogin);

        // ----- STUDENT PANEL -----
        studentPanel = new Panel();
        studentPanel.setLayout(new FlowLayout());
        lblStudent = new Label("SHIMO RUTAYISIRE Ines \n Reg no: 24RP01265");
        studentPanel.add(lblStudent);

        // Add listeners
        loginItem.addActionListener(this);
        studentItem.addActionListener(this);

        // Default view
        add(loginPanel);

        // Frame close action
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                dispose();
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Remove all panels before switching
        remove(loginPanel);
        remove(studentPanel);

        if (e.getSource() == loginItem) {
            add(loginPanel);
        } else if (e.getSource() == studentItem) {
            add(studentPanel);
        }

        // Refresh frame
        validate();
        repaint();
    }

    public static void main(String[] args) {
        new Menus();
    }
}