public class PersonalPlan extends AIModel
{
    private int availableTokens;
    
    //Constructor
    public PersonalPlan(String modelName, double price, int parameterCount, int contextWindow, int availableTokens)
    {
        super(modelName, price, parameterCount, contextWindow);
        this.availableTokens = availableTokens;
    }
    
    //Getter Method
    public int getAvailableTokens()
    {
        return this.availableTokens;
    }
    
    /**
     * Users can buy tokens and add it to their available tokens.
     */
    public String purchaseTokens(int tokens)
    {
        if (tokens < 0)
        {
            return "You must enter a positive value or upgrade to pro plan.";
        }
        else
        {
            this.availableTokens += tokens;
            return "Tokens successfully added to your monthly quota.";
        }
    }
    
    /**
     * Takes prompt and expected tokens as parameter.
     * Calculate the total tokens used.
     * Compare with available tokens. If enough prompt is processed else prompt to buy more tokens.
     * Decrease the token used from total tokens available.
     */
    public String enterPrompt(String prompt, int expectedTokens)
    {
        try
        {
            int totalUsed = calculateTotalToken(prompt, expectedTokens);

            if (this.availableTokens >= totalUsed)
            {
                this.availableTokens -= totalUsed;
                return "Prompt processed.\nTokens Used: " + totalUsed + "\nRemaining: " + this.availableTokens;
            }
            else
            {
                return "Monthly Plan has been reached. Buy more tokens.";
            }
        }
        catch (IllegalArgumentException e)
        {
            return e.getMessage();
        }
    }

    @Override
    public String display() // Overriding Parent Class display method for Personal Plan Specific Display.
    {
        return "AI Model Name: " + getModelName() +
                "\nPrice (per 1 Lakh tokens): NPR " + getPrice() +
                "\nParameter Count: " + getParameterCount() + " Billion" +
                "\nContext Window Size: " + getContextWindow() +
                "\nPlan Type: Personal Plan" +
                "\nTokens Available: " + availableTokens;
    }
}