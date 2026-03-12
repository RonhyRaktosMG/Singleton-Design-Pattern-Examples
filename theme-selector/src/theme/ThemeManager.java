package theme;


public class ThemeManager 
{
    public ThemeManager() {

    }


    private static ThemeManager instance;

    public static ThemeManager getInstance()
    {
        if (ThemeManager.instance == null)
        {
            ThemeManager.instance = new ThemeManager();
        }
        return ThemeManager.instance;
    }


    private String currentTheme = "dark";
    private int fontSize = 12;


    public String getCurrentTheme() {
        return currentTheme;
    }

    public void setCurrentTheme(String currentTheme) {
        this.currentTheme = currentTheme;
    }

    public int getFontSize() {
        return fontSize;
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }

}