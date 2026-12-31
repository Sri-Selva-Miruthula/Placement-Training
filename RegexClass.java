import java.util.regex.*;

class RegexClass
{
    public static void main(String[] args)
    {
        String input = "Java123 Python456 Java789";

        // 1. COMPILE
        Pattern p = Pattern.compile("[0-9]+");

        // 2. MATCHER
        Matcher m = p.matcher(input);

        // 3. matches()
        System.out.println("Matches: " + m.matches());

        // 4. find()
        m.reset();

        System.out.println("\nFinding Numbers:");

        while(m.find())
        {
            System.out.println(m.group());
        }

        // 5. lookingAt()
        m.reset();

        System.out.println("\nLooking At: " + m.lookingAt());

        // 6. group()
        m.reset();

        if(m.find())
        {
            System.out.println("\nGroup: " + m.group());
        }

        // 7. start()
        m.reset();

        if(m.find())
        {
            System.out.println("Start Index: " + m.start());
        }

        // 8. end()
        m.reset();

        if(m.find())
        {
            System.out.println("End Index: " + m.end());
        }

        // 9. replaceAll()
        System.out.println("\nReplace All:");

        m.reset();

        System.out.println(m.replaceAll("*"));

        // 10. replaceFirst()
        m.reset();

        System.out.println("\nReplace First:");

        System.out.println(m.replaceFirst("*"));

        // 11. Pattern.matches()
        System.out.println("\nPattern Matches:");

        System.out.println(Pattern.matches("[0-9]+", "12345"));

        // 12. pattern()
        System.out.println("\nRegex Pattern:");

        System.out.println(p.pattern());

        // 13. Pattern.quote()
        System.out.println("\nPattern Quote:");

        String quoted = Pattern.quote("Java.");

        System.out.println("Java.".matches(quoted));
    }
}