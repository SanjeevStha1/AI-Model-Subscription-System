public abstract class AIModel
{
    private String modelName;
    private double a;
    private int parameterCount;
    private int contextWindow;

    //Constructor
    public AIModel(String modelName, double b, int parameterCount, int contextWindow)
    {
        this.modelName = modelName;
        a = b;
        this.parameterCount = parameterCount;
        this.contextWindow = contextWindow;
    }

    //Getter Methods
    public String getModelName()
    {
        return this.modelName;
    }

    public double getPrice()
    {
        return this.a;
    }

    public int getParameterCount()
    {
        return this.parameterCount;
    }

    public int getContextWindow()
    {
        return this.contextWindow;
    }

    /**
     * Count the number of words in the prompt provided by splitting based on spaces.
     * Calculated total tokens by adding the tokens used for prompt and expected tokens use for output.
     * If total tokens exceeds the context window limit then throws exception.
     * Else returns the total token usage.
     */
    public int calculateTotalToken(String promptText, int expectedOutputTokens)
    {
        String[] tokens = promptText.split("\\s+");
        int inputTokens = tokens.length;
        int totalTokens = inputTokens + expectedOutputTokens;

        if (totalTokens > this.contextWindow)
        {
            throw new IllegalArgumentException("Error: Total tokens (" + totalTokens + ") exceed model limit of " + this.contextWindow + ".");
        }

        return totalTokens;
    }

    public abstract String display();
}