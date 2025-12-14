package file.management;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {
    private String filePath;
    private FileWriter fileWriter;
    private FileReader fileReader;

    public FileManager(String filePath){
        this.filePath = filePath;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void write(String content) throws IOException {
        this.fileWriter = new FileWriter(filePath);
        this.fileWriter.write(content);
        this.fileWriter.flush();
    }

    public String read() throws IOException {
        this.fileReader = new FileReader(filePath);
        String str = "";
        while(true){
            char lido = (char) this.fileReader.read();
            if(lido == (char) -1){
                break;
            }
            str += lido;
        }
        return str;
    }
}
