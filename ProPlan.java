import java.util.ArrayList;

public class ProPlan extends AIModel
{
    private ArrayList<String> teamMembers = new ArrayList<>();
    private int slots;
    
    //Constructor
    public ProPlan(String modelName, double price, int parameterCount, int contextWindow, int slots)
    {
        super(modelName, price, parameterCount, contextWindow);
        this.slots = slots;
    }
    
    //Getter method
    public int getSlots()
    {
        return this.slots;
    }
    
    /**
     * If enough slots available then add the member to team and decrement slots.
     */
    public String addMember(String name)
    {
        if (this.slots > 0)
        {
            this.teamMembers.add(name);
            this.slots -= 1;
            return name + " has been added to the team. Slots remaining: " + this.slots;
        }
        else
        {
            return "No available slots.";
        }
    }
    
    /**
     * Remove the member from team and decrement slots.
     */
    public String removeMember(String name)
    {
        name = name.trim();
        if (this.teamMembers.contains(name)) //Checking if person is in the team.
        {
            this.teamMembers.remove(name);
            this.slots += 1;
            return name + " has been removed. Slots now available: " + this.slots;
        }
        else
        {
            return name + " is not in the team.";
        }
    }
    
    /**
     * Takes prompt and expected tokens as parameter.
     * Calculate the total tokens used.
     * Unlimited tokens for Pro Plan so no decrement.
     */
    public String enterPrompt(String prompt, int expectedTokens)
    {
        try
        {
            int totalUsed = calculateTotalToken(prompt, expectedTokens);
            return "Pro Prompt processed.\nTokens Used: " + totalUsed + "\n(No tokens deducted from Pro Plan)";
        }
        catch (IllegalArgumentException e)
        {
            return e.getMessage();
        }
    }

    @Override
    //Overiding for Pro Plan specific Display.
    public String display()
    {
        return "AI Model Name: " + getModelName() +
                "\nPrice (per 1 Lakh tokens): NPR " + getPrice() +
                "\nParameter Count: " + getParameterCount() + " Billion" +
                "\nContext Window Size: " + getContextWindow() +
                "\nAvailable Team Slots: " + this.slots;
    }
}