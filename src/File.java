import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class File {

    private  Path path;
    public Path getPath() {
        return path;
    }

    public void setPath(Path path) throws FileNotFoundException {
        if (isFileExists(path.toString())) {
            this.path = path;
        } else {
            throw new FileNotFoundException();
        }

    }



    public boolean isFileExists(String filePath) {
        Path path = Path.of(filePath);
        return Files.exists(path);
    }



    public File(String filePath) throws FileNotFoundException {
        if (isFileExists(filePath)){
            this.path = Path.of(filePath);
        } else {
            throw new FileNotFoundException();
        }
    }
    public long byteCount() throws IOException {
        return Files.size(path);
    }
    public long noOfLines() throws IOException{
        List<String> lines = Files.readAllLines(path);
        return lines.size();
    }

    public long readingNoOfLinesFromTheString() throws IOException {
        String content = Files.readString(path);
        int linesCount = 0;
        for (int i = 0; i < content.length(); i+=1) {
            if (content.charAt(i) == '\n') {
                linesCount += 1;
            }
        }
        return linesCount;
    }
    public long readingFromTheBuffer() throws  IOException {
        BufferedReader bufferedReader = Files.newBufferedReader(path);
        int count = 0;
        int charcode;
        while(( charcode = bufferedReader.read()) != -1) {
            if (charcode == '\n') {
                count += 1;
            }
        }
        return count;
    }
    public long returnTheNumberOfWords() throws IOException{
        BufferedReader bufferedReader = Files.newBufferedReader(path);
        long words = 0;
        int charCode;
        boolean lastReadCharacterIsASpaceString = true;
        String sample = "";
        while((charCode = bufferedReader.read()) != -1) {
            if ( lastReadCharacterIsASpaceString && !Character.isWhitespace( charCode)) {
                sample += (char) charCode;
                words += 1;
                lastReadCharacterIsASpaceString = false;
            } else if (!lastReadCharacterIsASpaceString && Character.isWhitespace(charCode)) {
                lastReadCharacterIsASpaceString = true;
            }
        }
        System.out.println("my sample string "+sample);
        return words;
    }

    public long returnTheCharacterCount() throws IOException {
        BufferedReader bufferedReader = Files.newBufferedReader(path);
        long count = 0;
        int charCode;
        while((charCode = bufferedReader.read()) != -1) {
            count+=1;
        }
        return count;
    }

    public String getFileName() {
        return path.getFileName().toString();
    }



}
