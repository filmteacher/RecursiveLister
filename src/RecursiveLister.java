import javax.swing.*;
import java.io.File;

public class RecursiveLister
{
    public String listFiles(File startingDirectory)
    {
        File[] fileListing = startingDirectory.listFiles();
        String resultsText = "\nFiles and directories in " + startingDirectory.getName() + ": \n";

        if (fileListing == null) {
            return "";
        }

        for (File child : fileListing)
        {
            if (child.isDirectory())
            {
                resultsText = resultsText + "Directory: " + child.getName() + "\n";
                resultsText = resultsText + (listFiles(child));
            }
            else
            {
                resultsText = resultsText + "File: " + child.getName() +"\n";
            }
        }

        return resultsText;
    }
}
