import java.awt.*;
import java.awt.event.*;

public class EmployeeInformationSystem implements ActionListener {

    Frame f;
    TextField teid, tename;
    Button submit, reset;
    CheckboxGroup cg;
    Choice ch;
    Checkbox java, python, sql, male, female;
    TextArea adr;
    MenuBar mb;
    Label eid, ename, dept, gender, adrr, skills;

    EmployeeInformationSystem() {

        f = new Frame("Employee Information System");

        eid = new Label("Employee id:");
        teid = new TextField();

        ename = new Label("Employee name:");
        tename = new TextField();

        dept = new Label("Department:");
        ch = new Choice();
        ch.add("CSE");
        ch.add("IT");
        ch.add("HR");
        ch.add("Finance");
        ch.add("Marketing");

        gender = new Label("Gender:");
        cg = new CheckboxGroup();
        male = new Checkbox("Male", cg, false);
        female = new Checkbox("Female", cg, true);

        skills = new Label("Skills:");
        java = new Checkbox("Java");
        python = new Checkbox("Python");
        sql = new Checkbox("SQL");

        adrr = new Label("Address:");
        adr = new TextArea();

        submit = new Button("Submit");
        reset = new Button("Reset");

        mb = new MenuBar();
        Menu file = new Menu("File");
        MenuItem new1 = new MenuItem("NEW");
        MenuItem save = new MenuItem("SAVE");
        MenuItem exit = new MenuItem("EXIT");

        file.add(new1);
        file.add(save);
        file.add(exit);
        mb.add(file);
        f.setMenuBar(mb);

        eid.setBounds(50, 70, 100, 30);
        teid.setBounds(170, 70, 150, 30);

        ename.setBounds(50, 110, 100, 30);
        tename.setBounds(170, 110, 150, 30);

        dept.setBounds(50, 150, 100, 30);
        ch.setBounds(170, 150, 150, 30);

        gender.setBounds(50, 190, 100, 30);
        male.setBounds(170, 190, 70, 30);
        female.setBounds(250, 190, 80, 30);

        skills.setBounds(50, 230, 100, 30);
        java.setBounds(170, 230, 60, 30);
        python.setBounds(240, 230, 70, 30);
        sql.setBounds(320, 230, 60, 30);

        adrr.setBounds(50, 270, 100, 30);
        adr.setBounds(170, 270, 180, 60);

        submit.setBounds(120, 350, 80, 35);
        reset.setBounds(230, 350, 80, 35);

        f.add(eid);
        f.add(teid);
        f.add(ename);
        f.add(tename);
        f.add(dept);
        f.add(ch);
        f.add(gender);
        f.add(male);
        f.add(female);
        f.add(skills);
        f.add(java);
        f.add(python);
        f.add(sql);
        f.add(adrr);
        f.add(adr);
        f.add(submit);
        f.add(reset);

        submit.addActionListener(this);
        reset.addActionListener(this);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });

        f.setLayout(null);
        f.setSize(500, 450);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == submit) {

            System.out.println("Employee Details");
            System.out.println("-----------------------------");
            System.out.println("Employee ID : " + teid.getText());
            System.out.println("Employee Name : " + tename.getText());
            System.out.println("Department : " + ch.getSelectedItem());
            System.out.println("Gender : " + cg.getSelectedCheckbox().getLabel());

            System.out.print("Skills : ");

            if (java.getState())
                System.out.print("Java ");

            if (python.getState())
                System.out.print("Python ");

            if (sql.getState())
                System.out.print("SQL ");

            System.out.println();
            System.out.println("Address : " + adr.getText());
            System.out.println("-----------------------------");

        } else if (e.getSource() == reset) {

            teid.setText("");
            tename.setText("");

            ch.select(0);

            male.setState(true);

            java.setState(false);
            python.setState(false);
            sql.setState(false);

            adr.setText("");

            System.out.println("Form Reset Successfully.");
        }
    }

    public static void main(String[] args) {
        new EmployeeInformationSystem();
    }
}