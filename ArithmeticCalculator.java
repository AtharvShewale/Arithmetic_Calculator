import javax.swing.*;
import java.awt.event.*;

class ArithmeticCalculator
{
    public static void main(String arg[])
    {
        new Calculator(480, 400, "Arithmetic Calculator");
    }
}

class Calculator extends WindowAdapter implements ActionListener
{
    JFrame mainframe;
    JButton b1, b2, b3, b4, b5;
    JTextField t1, t2;
    JLabel lobj;

    public Calculator(int width, int height, String title)
    {
        mainframe = new JFrame(title);
        mainframe.setSize(width, height);
        mainframe.setLayout(null);

        mainframe.addWindowListener(this);

        b1 = new JButton("Add");
        b2 = new JButton("Sub");
        b3 = new JButton("Mult");
        b4 = new JButton("Div");
        b5 = new JButton("Mod");

        t1 = new JTextField();
        t2 = new JTextField();
        lobj = new JLabel();

        b1.setBounds(10,  280, 80, 40);
        b2.setBounds(100, 280, 80, 40);
        b3.setBounds(190, 280, 80, 40);
        b4.setBounds(280, 280, 80, 40);
        b5.setBounds(370, 280, 80, 40);

        t1.setBounds(100, 100, 100, 40);
        t2.setBounds(270, 100, 100, 40);

        lobj.setBounds(80, 30, 300, 40);

        mainframe.add(b1);
        mainframe.add(b2);
        mainframe.add(b3);
        mainframe.add(b4);
        mainframe.add(b5);
        mainframe.add(t1);
        mainframe.add(t2);
        mainframe.add(lobj);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);

        mainframe.setVisible(true);
    }

    public void windowClosing(WindowEvent e)
    {
        System.exit(0);
    }

    public void actionPerformed(ActionEvent e)
    {
        try
        {
            int no1 = Integer.parseInt(t1.getText());
            int no2 = Integer.parseInt(t2.getText());

            if (e.getSource() == b1)
                lobj.setText("Addition is: " + (no1 + no2));

            else if (e.getSource() == b2)
                lobj.setText("Subtraction is: " + (no1 - no2));

            else if (e.getSource() == b3)
                lobj.setText("Multiplication is: " + (no1 * no2));

            else if (e.getSource() == b4)
            {
                if (no2 == 0)
                    lobj.setText("Division by zero not allowed");
                else
                    lobj.setText("Division is: " + ((double) no1 / no2));
            }

            else if (e.getSource() == b5)
                lobj.setText("Modulus is: " + (no1 % no2));
        }
        catch (NumberFormatException ex)
        {
            lobj.setText("Please enter valid numbers");
        }
    }
}
