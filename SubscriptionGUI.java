import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SubscriptionGUI extends JFrame
{
    //Declarations
    private ArrayList<AIModel> subscriptionPlans = new ArrayList<>();
    private CardLayout cardLayout;
    private JPanel mainContainer;
    private JTextField nameField, priceField, paramsField, contextField, tokensField, slotsField;

    public SubscriptionGUI()
    {
        setTitle("AI Subscription Management System");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(240, 238, 235));
        
        //CardLayout Declaration
        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);

        mainContainer.add(createHomePanel(), "Home");
        mainContainer.add(createRegistrationPanel(), "Registration");
        mainContainer.add(createPromptPanel(), "Prompt");
        mainContainer.add(createTeamPanel(), "Team");
        mainContainer.add(createDisplayPanel(), "Display");

        add(mainContainer);
        setVisible(true);
    }
    
    /**
     *  The landing page where the main menu is shown and user can go to other different panels.
     */
    private JPanel createHomePanel()
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(26, 26, 26));

        JLabel title = new JLabel("Main Menu", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(240, 237, 232));
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 22, 0));
        panel.add(title, BorderLayout.NORTH);

        JPanel gridPanel = new JPanel(new GridLayout(2, 2, 12, 12));
        gridPanel.setOpaque(false);
        gridPanel.setBorder(BorderFactory.createEmptyBorder(10, 18, 30, 18));
        
        //Card like Structure for Different Actions to Perform from Main Menu.
        gridPanel.add(makeCard("AI Model Registration",
                "Initialize new AI models by defining names, parameters, and context windows. Handles the creation of both Personal and Pro subscription plans.",
                "Add Plan", e -> cardLayout.show(mainContainer, "Registration"))); 
        gridPanel.add(makeCard("Prompt",
                "Simulate AI interactions by entering prompts. The system calculates total token usage and validates it against the model's context window limits.",
                "Give Prompt", e -> cardLayout.show(mainContainer, "Prompt")));
        gridPanel.add(makeCard("Team Management",
                "Manage organizational access by adding or removing members from Pro plans. This ensures team collaboration stays within the allocated seat quota.",
                "Manage Team", e -> cardLayout.show(mainContainer, "Team")));
        gridPanel.add(makeCard("Display",
                "Track model performance and real-time usage at a glance. Use this hub to monitor your remaining tokens, manage team slots, and export or load your subscription data.",
                "Display All", e -> cardLayout.show(mainContainer, "Display")));

        panel.add(gridPanel, BorderLayout.CENTER);
        return panel;
    }
    
    /**
     *  Makes card like structure each for different actions that can be performed from main menu.
     */
    private JPanel makeCard(String title, String desc, String btnText, ActionListener action)
    {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(36, 36, 36));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(55, 55, 55), 1, true),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titleLabel.setForeground(new Color(240, 237, 232));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(6));

        JLabel descLabel = new JLabel("<html><p style='width:140px'>" + desc + "</p></html>");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        descLabel.setForeground(new Color(136, 136, 136));
        card.add(descLabel);
        card.add(Box.createVerticalGlue());
        card.add(Box.createVerticalStrut(14));

        JButton btn = new JButton(btnText);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setBackground(new Color(240, 237, 232));
        btn.setForeground(new Color(26, 26, 26));
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        btn.addActionListener(action);
        card.add(btn);

        return card;
    }
    
    /**
     *  Can Register different new AI models.
     */
    public JPanel createRegistrationPanel()
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(26, 26, 26));

        JLabel titleLabel = new JLabel("AI Model Registration", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(240, 237, 232));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(24, 0, 16, 0));
        panel.add(titleLabel, BorderLayout.NORTH);

        // Radio buttons to choose plan type
        JRadioButton personalRadio = new JRadioButton("Personal Plan", true);
        JRadioButton proRadio = new JRadioButton("Pro Plan");
        JRadioButton[] radios = {personalRadio, proRadio};
        for (JRadioButton rb : radios)
        {
            rb.setForeground(new Color(240, 237, 232));
            rb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            rb.setOpaque(false);
            rb.setFocusPainted(false);
            rb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            rb.setIconTextGap(8);
        }

        ButtonGroup planGroup = new ButtonGroup();
        planGroup.add(personalRadio);
        planGroup.add(proRadio);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 4));
        radioPanel.setOpaque(false);
        radioPanel.add(personalRadio);
        radioPanel.add(proRadio);
        
        //Text Fields for User Inputs
        nameField    = new JTextField();
        priceField   = new JTextField();
        paramsField  = new JTextField();
        contextField = new JTextField();
        tokensField  = new JTextField();
        slotsField   = new JTextField();

        JLabel nameLabel    = new JLabel("Model Name:");
        JLabel priceLabel   = new JLabel("Price (NPR):");
        JLabel paramsLabel  = new JLabel("Parameters (B):");
        JLabel contextLabel = new JLabel("Context Window:");

        // This label text swaps based on plan type
        JLabel dynamicLabel = new JLabel("Available Tokens:");

        Color textColor = new Color(240, 237, 232);
        JLabel[] labels = {nameLabel, priceLabel, paramsLabel, contextLabel, dynamicLabel};
        for (JLabel lbl : labels)
        {
            lbl.setForeground(textColor);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        }

        JTextField[] fields = {nameField, priceField, paramsField, contextField, tokensField, slotsField};
        for (JTextField f : fields)
        {
            f.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            f.setBackground(new Color(26, 26, 26));
            f.setForeground(new Color(240, 237, 232));
            f.setCaretColor(new Color(240, 237, 232));
            f.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(55, 55, 55), 1),
                    BorderFactory.createEmptyBorder(2, 6, 2, 6)
            ));
        }

        // CardLayout panel holds tokensField and slotsField in the same slot
        CardLayout fieldCardLayout = new CardLayout();
        JPanel fieldSwitcher = new JPanel(fieldCardLayout);
        fieldSwitcher.setOpaque(false);
        fieldSwitcher.add(tokensField, "Tokens");
        fieldSwitcher.add(slotsField,  "Slots");
        fieldCardLayout.show(fieldSwitcher, "Tokens"); // default: Personal Plan

        // Fixed 5-row form — no empty gaps ever
        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.setOpaque(false);
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        form.add(nameLabel);    form.add(nameField);
        form.add(priceLabel);   form.add(priceField);
        form.add(paramsLabel);  form.add(paramsField);
        form.add(contextLabel); form.add(contextField);
        form.add(dynamicLabel); form.add(fieldSwitcher);



        // Switch label text and active field on radio selection
        personalRadio.addActionListener(e ->
        {
            dynamicLabel.setText("Available Tokens:");
            fieldCardLayout.show(fieldSwitcher, "Tokens");
            slotsField.setText("");
        });

        proRadio.addActionListener(e ->
        {
            dynamicLabel.setText("Team Slots:");
            fieldCardLayout.show(fieldSwitcher, "Slots");
            tokensField.setText("");
        });

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);
        JPanel northWrapper = new JPanel(new BorderLayout());
        northWrapper.setOpaque(false);
        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(55, 55, 55));
        centerPanel.add(separator, BorderLayout.NORTH); // replace radioPanel's position
        northWrapper.add(radioPanel, BorderLayout.NORTH);
        northWrapper.add(separator, BorderLayout.SOUTH);
        centerPanel.add(northWrapper, BorderLayout.NORTH);
        centerPanel.add(form, BorderLayout.CENTER);

        panel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setOpaque(false);

        JButton addButton   = new JButton("Add Plan");
        JButton backButton  = new JButton("Back");
        JButton clearButton = new JButton("Clear");

        JButton[] buttons = {addButton, backButton, clearButton};
        for (JButton btn : buttons)
        {
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            btn.setBackground(new Color(240, 237, 232));
            btn.setForeground(new Color(26, 26, 26));
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            buttonPanel.add(btn);
        }

        panel.add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e ->
        {
            try
            {
                String name    = nameField.getText().trim();
                double price   = Double.parseDouble(priceField.getText().trim());
                int params     = Integer.parseInt(paramsField.getText().trim());
                int context    = Integer.parseInt(contextField.getText().trim());

                if (personalRadio.isSelected())
                {
                    int tokens = Integer.parseInt(tokensField.getText().trim());
                    subscriptionPlans.add(new PersonalPlan(name, price, params, context, tokens));
                    JOptionPane.showMessageDialog(panel, "Personal Plan added successfully!");
                }
                else
                {
                    int slots = Integer.parseInt(slotsField.getText().trim());
                    subscriptionPlans.add(new ProPlan(name, price, params, context, slots));
                    JOptionPane.showMessageDialog(panel, "Pro Plan added successfully!");
                }
                clearFields();
            }
            catch (NumberFormatException ex)
            {
                JOptionPane.showMessageDialog(panel, "Invalid numeric values.");
            }
        });

        backButton.addActionListener(e -> cardLayout.show(mainContainer, "Home"));
        clearButton.addActionListener(e -> clearFields());

        return panel;
    }

    private void clearFields()
    {
        nameField.setText("");
        priceField.setText("");
        paramsField.setText("");
        contextField.setText("");
        tokensField.setText("");
        slotsField.setText("");
    }

    public int getIndex(String value)
    {
        try
        {
            int index = Integer.parseInt(value);
            if (index >= 0 && index < subscriptionPlans.size())
            {
                return index;
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Error: Index out of range.");
            }
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "Error: Enter a valid index.");
        }
        return -1;
    }

    public void checkPlanType(String userInput)
    {
        int index = getIndex(userInput);

        if (index != -1)
        {
            AIModel selected = subscriptionPlans.get(index);

            if (selected instanceof PersonalPlan)
            {
                JOptionPane.showMessageDialog(this, "Plan Type: Personal Plan");
            }
            else if (selected instanceof ProPlan)
            {
                JOptionPane.showMessageDialog(this, "Plan Type: Pro Plan");
            }
            else
            {
                JOptionPane.showMessageDialog(this, "Error: The selected item is not a recognized subscription plan.");
            }
        }
    }

    public JPanel createPromptPanel()
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(26, 26, 26));

        JLabel titleLabel = new JLabel("Test AI Prompt", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(240, 237, 232));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(24, 0, 16, 0));

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(55, 55, 55));

        JPanel northWrapper = new JPanel(new BorderLayout());
        northWrapper.setOpaque(false);
        northWrapper.add(titleLabel, BorderLayout.NORTH);
        northWrapper.add(separator, BorderLayout.SOUTH);
        panel.add(northWrapper, BorderLayout.NORTH);

        JTextField promptIndexField = new JTextField();
        JTextField expectedField    = new JTextField();
        JTextField purchaseField    = new JTextField();

        JTextArea promptArea = new JTextArea(2, 20);
        promptArea.setLineWrap(true);
        promptArea.setWrapStyleWord(true);
        promptArea.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        promptArea.setBackground(new Color(26, 26, 26));
        promptArea.setForeground(new Color(240, 237, 232));
        promptArea.setCaretColor(new Color(240, 237, 232));
        promptArea.setBorder(BorderFactory.createEmptyBorder(2, 6, 2, 6));

        JScrollPane scrollPane = new JScrollPane(promptArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(55, 55, 55), 1));
        scrollPane.getViewport().setBackground(new Color(26, 26, 26));

        JLabel indexLabel    = new JLabel("Plan Index:");
        JLabel expectedLabel = new JLabel("Expected Tokens:");
        JLabel promptLabel   = new JLabel("Prompt Text:");
        JLabel purchaseLabel = new JLabel("Buy Tokens (Personal):");

        JLabel[] labels = {indexLabel, expectedLabel, promptLabel, purchaseLabel};
        for (JLabel lbl : labels)
        {
            lbl.setForeground(new Color(240, 237, 232));
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        }

        JTextField[] fields = {promptIndexField, expectedField, purchaseField};
        for (JTextField f : fields)
        {
            f.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            f.setBackground(new Color(26, 26, 26));
            f.setForeground(new Color(240, 237, 232));
            f.setCaretColor(new Color(240, 237, 232));
            f.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(55, 55, 55), 1),
                    BorderFactory.createEmptyBorder(2, 6, 2, 6)
            ));
        }

        JPanel form = new JPanel(new GridLayout(4, 2, 8, 12));
        form.setOpaque(false);
        form.setPreferredSize(new Dimension(450, 300));

        form.add(indexLabel);    form.add(promptIndexField);
        form.add(expectedLabel); form.add(expectedField);
        form.add(promptLabel);   form.add(scrollPane);
        form.add(purchaseLabel); form.add(purchaseField);

        JPanel centerWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 60));
        centerWrapper.setOpaque(false);
        centerWrapper.add(form);
        panel.add(centerWrapper, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setOpaque(false);

        JButton promptBtn    = new JButton("Give Prompt");
        JButton purchaseBtn  = new JButton("Purchase Tokens");
        JButton clearBtn     = new JButton("Clear");
        JButton backBtn      = new JButton("Back");
        JButton checkTypeBtn = new JButton("Check Plan Type");

        JButton[] buttons = {promptBtn, purchaseBtn, clearBtn, backBtn, checkTypeBtn};
        for (JButton btn : buttons)
        {
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            btn.setBackground(new Color(240, 237, 232));
            btn.setForeground(new Color(26, 26, 26));
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            buttonPanel.add(btn);
        }
        JPanel buttonWrapper = new JPanel(new BorderLayout());
        buttonWrapper.setBackground(new Color(36, 36, 36));
        buttonWrapper.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(55, 55, 55)));
        buttonWrapper.setPreferredSize(new Dimension(0, 90));
        buttonWrapper.add(buttonPanel, BorderLayout.CENTER);

        panel.add(buttonWrapper, BorderLayout.SOUTH);


        promptBtn.addActionListener(e ->
        {
            int index = getIndex(promptIndexField.getText().trim());
            if (index != -1)
            {
                try
                {
                    int expected = Integer.parseInt(expectedField.getText().trim());
                    String promptText = promptArea.getText().trim();
                    AIModel selected = subscriptionPlans.get(index);

                    if (selected instanceof PersonalPlan)
                    {
                        JOptionPane.showMessageDialog(this, ((PersonalPlan) selected).enterPrompt(promptText, expected));
                    }
                    else if (selected instanceof ProPlan)
                    {
                        JOptionPane.showMessageDialog(this, ((ProPlan) selected).enterPrompt(promptText, expected));
                    }
                }
                catch (NumberFormatException ex)
                {
                    JOptionPane.showMessageDialog(this, "Error: Invalid expected tokens.");
                }
            }
        });

        purchaseBtn.addActionListener(e ->
        {
            int index = getIndex(promptIndexField.getText().trim());
            if (index != -1)
            {
                AIModel selected = subscriptionPlans.get(index);
                if (selected instanceof PersonalPlan)
                {
                    try
                    {
                        int amount = Integer.parseInt(purchaseField.getText().trim());
                        JOptionPane.showMessageDialog(this, ((PersonalPlan) selected).purchaseTokens(amount));
                        purchaseField.setText("");
                    }
                    catch (NumberFormatException ex)
                    {
                        JOptionPane.showMessageDialog(this, "Error: Enter a valid token amount.");
                    }
                }
                else
                {
                    JOptionPane.showMessageDialog(this, "Purchase tokens is only available for Personal Plans.");
                }
            }
        });

        clearBtn.addActionListener(e ->
        {
            promptIndexField.setText("");
            expectedField.setText("");
            promptArea.setText("");
            purchaseField.setText("");
        });

        backBtn.addActionListener(e -> cardLayout.show(mainContainer, "Home"));
        checkTypeBtn.addActionListener(e -> checkPlanType(promptIndexField.getText()));

        return panel;
    }

    public JPanel createTeamPanel()
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(26, 26, 26));

        JLabel titleLabel = new JLabel("Manage Team Members", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(240, 237, 232));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(24, 0, 16, 0));

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(55, 55, 55));

        JPanel northWrapper = new JPanel(new BorderLayout());
        northWrapper.setOpaque(false);
        northWrapper.add(titleLabel, BorderLayout.NORTH);
        northWrapper.add(separator, BorderLayout.SOUTH);
        panel.add(northWrapper, BorderLayout.NORTH);

        JTextField teamIndexField   = new JTextField();
        JTextField memberInputField = new JTextField();

        JLabel indexLabel  = new JLabel("Plan Index:");
        JLabel memberLabel = new JLabel("Member Name:");

        JLabel[] labels = {indexLabel, memberLabel};
        for (JLabel lbl : labels)
        {
            lbl.setForeground(new Color(240, 237, 232));
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        }

        JTextField[] fields = {teamIndexField, memberInputField};
        for (JTextField f : fields)
        {
            f.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            f.setBackground(new Color(26, 26, 26));
            f.setForeground(new Color(240, 237, 232));
            f.setCaretColor(new Color(240, 237, 232));
            f.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(55, 55, 55), 1),
                    BorderFactory.createEmptyBorder(2, 6, 2, 6)
            ));
        }

        JPanel formGrid = new JPanel(new GridLayout(2, 2, 8, 12));
        formGrid.setOpaque(false);
        formGrid.setPreferredSize(new Dimension(420, 120));

        formGrid.add(indexLabel);  formGrid.add(teamIndexField);
        formGrid.add(memberLabel); formGrid.add(memberInputField);

        JPanel inputArea = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 60));
        inputArea.setOpaque(false);
        inputArea.add(formGrid);
        panel.add(inputArea, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        buttonPanel.setOpaque(false);

        JButton addMemberBtn    = new JButton("Add Member");
        JButton removeMemberBtn = new JButton("Remove Member");
        JButton clearBtn        = new JButton("Clear");
        JButton backBtn         = new JButton("Back");
        JButton checkTypeBtn    = new JButton("Check Plan Type");

        JButton[] buttons = {addMemberBtn, removeMemberBtn, clearBtn, backBtn, checkTypeBtn};
        for (JButton btn : buttons)
        {
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            btn.setBackground(new Color(240, 237, 232));
            btn.setForeground(new Color(26, 26, 26));
            btn.setPreferredSize(new Dimension(150, 35));
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            buttonPanel.add(btn);
        }

        JPanel buttonWrapper = new JPanel(new BorderLayout());
        buttonWrapper.setBackground(new Color(36, 36, 36));
        buttonWrapper.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(55, 55, 55)));
        buttonWrapper.setPreferredSize(new Dimension(0, 90));
        buttonWrapper.add(buttonPanel, BorderLayout.CENTER);

        panel.add(buttonWrapper, BorderLayout.SOUTH);

        addMemberBtn.addActionListener(e ->
        {
            int index = getIndex(teamIndexField.getText().trim());
            if (index != -1 && subscriptionPlans.get(index) instanceof ProPlan)
            {
                JOptionPane.showMessageDialog(this, ((ProPlan) subscriptionPlans.get(index)).addMember(memberInputField.getText().trim()));
            }
            else if (index != -1)
            {
                JOptionPane.showMessageDialog(this, "Error: Selected index is not a Pro Plan.");
            }
        });

        removeMemberBtn.addActionListener(e ->
        {
            int index = getIndex(teamIndexField.getText().trim());
            if (index != -1 && subscriptionPlans.get(index) instanceof ProPlan)
            {
                JOptionPane.showMessageDialog(this, ((ProPlan) subscriptionPlans.get(index)).removeMember(memberInputField.getText().trim()));
            }
            else if (index != -1)
            {
                JOptionPane.showMessageDialog(this, "Error: Selected index is not a Pro Plan.");
            }
        });

        clearBtn.addActionListener(e ->
        {
            teamIndexField.setText("");
            memberInputField.setText("");
        });

        backBtn.addActionListener(e -> cardLayout.show(mainContainer, "Home"));
        checkTypeBtn.addActionListener(e -> checkPlanType(teamIndexField.getText()));

        return panel;
    }

    public JPanel createDisplayPanel()
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(26, 26, 26));

        JLabel titleLabel = new JLabel("All Subscription Plans", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(new Color(240, 237, 232));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(24, 0, 16, 0));

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(55, 55, 55));

        JPanel northWrapper = new JPanel(new BorderLayout());
        northWrapper.setOpaque(false);
        northWrapper.add(titleLabel, BorderLayout.NORTH);
        northWrapper.add(separator, BorderLayout.SOUTH);
        panel.add(northWrapper, BorderLayout.NORTH);

        String[] columns = {"Index", "Plan Type", "Model Name", "Price (NPR)", "Params (B)", "Context", "Details"};

        JTable table = new JTable()
        {
            public java.awt.Component prepareRenderer(javax.swing.table.TableCellRenderer renderer, int row, int col)
            {
                java.awt.Component c = super.prepareRenderer(renderer, row, col);
                c.setBackground(row % 2 == 0 ? new Color(36, 36, 36) : new Color(44, 44, 44));
                c.setForeground(new Color(240, 237, 232));
                return c;
            }
        };

        table.setEnabled(false);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setGridColor(new Color(55, 55, 55));
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.getTableHeader().setBackground(new Color(26, 26, 26));
        table.getTableHeader().setForeground(new Color(240, 237, 232));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(new Color(36, 36, 36));
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setOpaque(false);

        JButton exportBtn  = new JButton("Export to File");
        JButton loadBtn    = new JButton("Load From File");
        JButton backButton = new JButton("Back");

        JButton[] buttons = {exportBtn, loadBtn, backButton};
        for (JButton btn : buttons)
        {
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            btn.setBackground(new Color(240, 237, 232));
            btn.setForeground(new Color(26, 26, 26));
            btn.setOpaque(true);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            buttonPanel.add(btn);
        }

        JPanel buttonWrapper = new JPanel(new BorderLayout());
        buttonWrapper.setBackground(new Color(36, 36, 36));
        buttonWrapper.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(55, 55, 55)));
        buttonWrapper.add(buttonPanel, BorderLayout.CENTER);
        panel.add(buttonWrapper, BorderLayout.SOUTH);

        exportBtn.addActionListener(e ->
        {
            try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter("subscriptions.txt")))
            {
                for (int i = 0; i < subscriptionPlans.size(); i++)
                {
                    AIModel m = subscriptionPlans.get(i);
                    String type    = (m instanceof PersonalPlan) ? "Personal" : "Pro";
                    String details = (m instanceof PersonalPlan) ? ((PersonalPlan) m).getAvailableTokens() + " tokens" : ((ProPlan) m).getSlots() + " slots";
                    writer.println(i + "," + type + "," + m.getModelName() + "," + m.getPrice() + "," + m.getParameterCount() + "," + m.getContextWindow() + "," + details);
                }
                JOptionPane.showMessageDialog(this, "Exported successfully.");
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(this, "File error.");
            }
        });

        loadBtn.addActionListener(e ->
        {
            try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader("subscriptions.txt")))
            {
                subscriptionPlans.clear(); // ← clear old data first
                String line;
                while ((line = reader.readLine()) != null)
                {
                    String[] parts = line.split(",");
                    // parts: [index, type, name, price, params, context, details]
                    String type    = parts[1].trim();
                    String name    = parts[2].trim();
                    double price   = Double.parseDouble(parts[3].trim());
                    int params     = Integer.parseInt(parts[4].trim());
                    int context    = Integer.parseInt(parts[5].trim());
                    String details = parts[6].trim(); // e.g. "500 tokens" or "3 slots"
                    int detailVal  = Integer.parseInt(details.split(" ")[0].trim());

                    if (type.equals("Personal"))
                    {
                        subscriptionPlans.add(new PersonalPlan(name, price, params, context, detailVal));
                    }
                    else
                    {
                        subscriptionPlans.add(new ProPlan(name, price, params, context, detailVal));
                    }
                }
                // No need to manually update the table here —
                // componentShown will rebuild it correctly on next visit,
                // but refresh it now too so the user sees it immediately.
                String[][] data = new String[subscriptionPlans.size()][7];
                for (int i = 0; i < subscriptionPlans.size(); i++)
                {
                    AIModel m = subscriptionPlans.get(i);
                    data[i][0] = String.valueOf(i);
                    data[i][1] = (m instanceof PersonalPlan) ? "Personal" : "Pro";
                    data[i][2] = m.getModelName();
                    data[i][3] = String.valueOf(m.getPrice());
                    data[i][4] = String.valueOf(m.getParameterCount());
                    data[i][5] = String.valueOf(m.getContextWindow());
                    data[i][6] = (m instanceof PersonalPlan)
                            ? ((PersonalPlan) m).getAvailableTokens() + " tokens"
                            : ((ProPlan) m).getSlots() + " slots";
                }
                table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
                JOptionPane.showMessageDialog(this, "Loaded successfully.");
            }
            catch (Exception ex)
            {
                JOptionPane.showMessageDialog(this, "File not found or invalid format.");
            }
        });

        backButton.addActionListener(e -> cardLayout.show(mainContainer, "Home"));

        // ComponentListener automatically fires whenever this panel becomes visible.
        // We use ComponentAdapter (not ComponentListener directly) because ComponentAdapter
        // is an abstract class that provides empty implementations of all methods,
        // so we only need to override the one we care about: componentShown.
        panel.addComponentListener(new java.awt.event.ComponentAdapter()
        {
            // componentShown is called automatically every time this panel
            // is switched to via CardLayout — no button needed.
            public void componentShown(java.awt.event.ComponentEvent e)
            {
                // Rebuild the table data fresh from subscriptionPlans every time
                String[][] data = new String[subscriptionPlans.size()][7];
                for (int i = 0; i < subscriptionPlans.size(); i++)
                {
                    AIModel m = subscriptionPlans.get(i);
                    data[i][0] = String.valueOf(i);
                    data[i][1] = (m instanceof PersonalPlan) ? "Personal" : "Pro";
                    data[i][2] = m.getModelName();
                    data[i][3] = String.valueOf(m.getPrice());
                    data[i][4] = String.valueOf(m.getParameterCount());
                    data[i][5] = String.valueOf(m.getContextWindow());
                    data[i][6] = (m instanceof PersonalPlan) ? ((PersonalPlan) m).getAvailableTokens() + " tokens" : ((ProPlan) m).getSlots() + " slots";
                }
                // setModel replaces the entire table content with the new data
                table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
            }
        });

        return panel;
    }

    public static void main(String[] arg)
    {
        SwingUtilities.invokeLater(() -> new SubscriptionGUI());
    }
}