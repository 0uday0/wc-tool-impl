import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            int argsLength = args.length;
            String filePath = "";
            if (argsLength >0 ) {
                filePath = args[argsLength-1];
            }
            String[] supportedOptions ={"-c","-l","-w","-m"};
            if (Arrays.asList(supportedOptions).contains(filePath) || argsLength == 0) {
                // No file is provided then read from the STD input
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
                String inputString = "";
                long countLines = 0;
                long byteCount = 0;
                long wordCount =0;
                long characterCount = 0;
                int charCode;
                boolean lastReadIsASpaceCharacter = true;
                while ((charCode = bufferedReader.read()) != -1) {
                    if ((char) charCode == '\n') {
                        countLines += 1;
                    }
                    if (lastReadIsASpaceCharacter && !Character.isWhitespace(charCode)) {
                        wordCount += 1;
                        lastReadIsASpaceCharacter=false;
                    } else if (!lastReadIsASpaceCharacter && Character.isWhitespace(charCode)) {
                        lastReadIsASpaceCharacter=true;
                    }
                    characterCount +=1;
                    byteCount  += String.valueOf((char) charCode).getBytes().length;


                }

                if (argsLength == 0) {
                    System.out.printf("%s %s %s",byteCount,countLines,wordCount);
                }

                System.out.println(inputString);
                for (int i = 0; i < argsLength; i+= 1) {

                    if (args[i].equals("-c")) {
                        byteCount += inputString.getBytes().length;
                        System.out.println("The total Byte count is "+byteCount);
                    }
                    if (args[i].equals("-l")) {
                        System.out.println("The total line count is "+countLines);
                    }
                    if(args[i].equals("-w")){

                        System.out.println("The total word count is "+wordCount);
                    }
                    if (args[i].equals("-m")) {

                        System.out.println("The total character count is "+characterCount);
                    }
                }

            }
            File file = new File(filePath);
            for (int i = 0; i < argsLength-1; i += 1) {
                switch (args[i]) {
                    case "-c":
                        System.out.println(file.byteCount());
                        break;
                    case "-l":
                        System.out.println(file.noOfLines());
                        System.out.println(file.readingNoOfLinesFromTheString());
                        System.out.println(file.readingFromTheBuffer());

                        break;
                    case "-w":
                        System.out.println(file.returnTheNumberOfWords());
                        break;
                    case "-m":
                        System.out.println(file.returnTheCharacterCount());
                        break;
                    default:
                        System.out.println("Not a valid option");
                        break;
                }
            }
            if (argsLength == 1) {
                System.out.printf("%s %s %s %s %n",file.byteCount(),file.noOfLines(),file.returnTheNumberOfWords(),file.getFileName());
            }

        }
        catch (FileNotFoundException e) {
            System.out.println("No file is present in the provided path "+args[args.length-1]);
            e.printStackTrace();
        }
        catch (IOException e) {
            System.out.println("Coudnt read the byte count for the provided file "+args[args.length-1]);
            e.printStackTrace();
        }

    }
}