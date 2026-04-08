package Lessons.IfElse;

import javax.swing.*;
import java.text.*;

public class IfElse2
{
    public static void main(String[]args)
    {
        double area;
        String input1=JOptionPane.showInputDialog("Please enter a number");
        double radius=Double.parseDouble(input1);

        if(radius>=0)
        {
            area=radius*radius*Math.PI;
            System.out.println("The area for the circle of radius "+radius+" is "+DecimalFormat.getInstance().format(area));
        }
        else
        {
            System.out.println("Negative input");
        }
    }
}
