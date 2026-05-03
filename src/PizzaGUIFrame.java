import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;

public class PizzaGUIFrame extends JFrame
{
    private JRadioButton thinCrustButton;
    private JRadioButton regularCrustButton;
    private JRadioButton deepDishButton;
    private ButtonGroup crustGroup;
    private JComboBox<String> sizeComboBox;
    private JCheckBox pepperoniBox;
    private JCheckBox sausageBox;
    private JCheckBox mushroomsBox;
    private JCheckBox onionsBox;
    private JCheckBox extraCheeseBox;
    private JCheckBox olivesBox;
    private JTextArea receiptArea;
    private JButton orderButton;
    private JButton clearButton;
    private JButton quitButton;
    private DecimalFormat moneyFormat = new DecimalFormat("$0.00");

    public PizzaGUIFrame()
    {
        setTitle("Pizza Order Form");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createOptionPanel();
        createBottomSection();

        setSize(750, 650);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    private void createOptionPanel()
    {
        JPanel optionsPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        optionsPanel.add(createCrustPanel());
        optionsPanel.add(createSizePanel());
        optionsPanel.add(createToppingsPanel());
        add(optionsPanel, BorderLayout.CENTER);
    }

    private JPanel createCrustPanel()
    {
        JPanel crustPanel = new JPanel(new GridLayout(3,1));
        crustPanel.setBorder(BorderFactory.createTitledBorder("Crust"));

        thinCrustButton = new JRadioButton("Thin");
        regularCrustButton = new JRadioButton("Regular");
        deepDishButton = new JRadioButton("Deep-dish");

        crustGroup = new ButtonGroup();
        crustGroup.add(thinCrustButton);
        crustGroup.add(regularCrustButton);
        crustGroup.add(deepDishButton);

        crustPanel.add(thinCrustButton);
        crustPanel.add(regularCrustButton);
        crustPanel.add(deepDishButton);

        return crustPanel;
    }
    private JPanel createSizePanel()
    {
        JPanel sizePanel = new JPanel(new FlowLayout());
        sizePanel.setBorder(BorderFactory.createTitledBorder("Size"));

        String[] sizes = {"Small", "Medium", "Large", "Super"};
        sizeComboBox = new JComboBox<>(sizes);
        sizeComboBox.setSelectedIndex(-1);

        sizePanel.add(sizeComboBox);
        return sizePanel;
    }
    private JPanel createToppingsPanel()
    {
        JPanel toppingsPanel = new JPanel(new GridLayout(6, 1));
        toppingsPanel.setBorder(BorderFactory.createTitledBorder("Toppings"));

        pepperoniBox = new JCheckBox("Pepperoni");
        sausageBox = new JCheckBox("Sausage");
        mushroomsBox = new JCheckBox("Mushrooms");
        onionsBox = new JCheckBox("Onions");
        extraCheeseBox = new JCheckBox("Extra Cheese");
        olivesBox = new JCheckBox("Olives");

        toppingsPanel.add(pepperoniBox);
        toppingsPanel.add(sausageBox);
        toppingsPanel.add(mushroomsBox);
        toppingsPanel.add(onionsBox);
        toppingsPanel.add(extraCheeseBox);
        toppingsPanel.add(olivesBox);

        return toppingsPanel;
    }
    private void createBottomSection()
    {
        JPanel bottomSection = new JPanel(new BorderLayout());
        JPanel receiptPanel = new JPanel(new BorderLayout());
        receiptPanel.setBorder(BorderFactory.createTitledBorder("Receipt"));

        receiptArea = new JTextArea(12, 40);
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(receiptArea);
        receiptPanel.add(scrollPane, BorderLayout.CENTER);
        JPanel buttonPanel = new JPanel();

        orderButton = new JButton("Order");
        clearButton = new JButton("Clear");
        quitButton = new JButton("Quit");

        orderButton.addActionListener(e -> createOrder());
        clearButton.addActionListener(e -> clearForm());
        quitButton.addActionListener(e -> quitProgram());

        buttonPanel.add(orderButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(quitButton);

        bottomSection.add(receiptPanel, BorderLayout.CENTER);
        bottomSection.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomSection, BorderLayout.SOUTH);
    }
    private void createOrder()
    {
        String crust = getSelectedCrust();
        String size = (String) sizeComboBox.getSelectedItem();

        if(crust.equals(""))
        {
            JOptionPane.showMessageDialog(this, "Please select a crust.");
            return;

        }
        if (size == null)
        {
            JOptionPane.showMessageDialog(this, "Please select a size.");
            return;
        }
        int toppingCount = getToppingCount();
        if (toppingCount == 0)
        {
            JOptionPane.showMessageDialog(this, "Please select at least one topping.");
            return;
        }
        double sizeCost = getSizeCost(size);
        double toppingCost = toppingCount * 1.00;
        double subTotal = sizeCost + toppingCost;
        double tax = subTotal * 0.07;
        double total = subTotal + tax;

        receiptArea.setText("");
        receiptArea.append("=========================================\n");
        receiptArea.append("Type of Crust & Size         Price\n");
        receiptArea.append(String.format(crust + " " + size + " Pizza        " + moneyFormat.format(sizeCost) + "\n\n"));
        receiptArea.append("Ingredient                   Price\n");

        appendTopping("Pepperoni", pepperoniBox);
        appendTopping("Sausage", sausageBox);
        appendTopping("Mushrooms", mushroomsBox);
        appendTopping("Onions", onionsBox);
        appendTopping("Extra Cheese", extraCheeseBox);
        appendTopping("Olives", olivesBox);

        receiptArea.append("\n");
        receiptArea.append("Sub-total:                       " + moneyFormat.format(subTotal) + "\n");
        receiptArea.append("Tax:                             " + moneyFormat.format(tax) + "\n");
        receiptArea.append("-----------------------------------------\n");
        receiptArea.append("Total:                         " + moneyFormat.format(total) + "\n");
        receiptArea.append("=========================================\n");
    }
    private String getSelectedCrust()
    {
        if (thinCrustButton.isSelected())
        {
            return "Thin";
        }
        else if (regularCrustButton.isSelected())
        {
            return "Regular";
        }
        else if (deepDishButton.isSelected())
        {
            return "Deep-dish";
        }
        else
        {
            return "";
        }
    }
    private double getSizeCost(String size)
    {
        if (size.equals("Small"))
        {
            return 8.00;
        }
        else if (size.equals("Medium"))
        {
            return 12.00;
        }
        else if (size.equals("Large"))
        {
            return 16.00;
        }
        else 
        {
            return 20.00;
        }
    }
    private int getToppingCount()
    {
        int count = 0;
        if (pepperoniBox.isSelected())
        {
            count++;
        }
        if (sausageBox.isSelected())
        {
            count++;
        }
        if (mushroomsBox.isSelected())
        {
            count++;
        }
        if (onionsBox.isSelected())
        {
            count++;
        }
        if (extraCheeseBox.isSelected())
        {
            count++;
        }
        if (olivesBox.isSelected())
        {
            count++;
        }
        return count;
    }
    private void appendTopping(String topping, JCheckBox box)
    {
        if (box.isSelected())
        {
            receiptArea.append(topping + "                     " + moneyFormat.format(1.00) + "\n");
        }
    }
    private void clearForm()
    {
        crustGroup.clearSelection();
        sizeComboBox.setSelectedIndex(-1);
        
        pepperoniBox.setSelected(false);
        sausageBox.setSelected(false);
        mushroomsBox.setSelected(false);
        onionsBox.setSelected(false);
        extraCheeseBox.setSelected(false);
        olivesBox.setSelected(false);
        
        receiptArea.setText("");
    }
    private void quitProgram()
    {
        int choice = JOptionPane.showConfirmDialog(
                this, "Are you sure you want to quit?", "Confirm Quit",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }
}
