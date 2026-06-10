


package lectordearchivos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import javax.annotation.processing.ProcessingEnvironment;
/**
 *
 * @author Miguel
 */
public class ArchivosPlanosEjemplo {
    
    public static void main(String[] args) {
        
        int lineCount = 0;
        int wordCount = 0;
        
        try(BufferedReader reader = new BufferedReader(new FileReader("Persona.txt"))){
            String line;
            while((line=reader.readLine())!=null){
                lineCount++;
                String[] words = line.split(" ");
                wordCount = wordCount + words.length;        
                
            }
            
        } catch (IOException e){
            
        }
        
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("Persona.txt"))){
            writer.write("Numero de lineas. " + lineCount);
            writer.newLine();    
            writer.write("Numero de palabras. "+wordCount);
            
            
        } catch (IOException e){
//            e.printStackTrace();
        }
        System.out.println("Proceso completado. Verifica el archivo ''");
    }
    
    
}    


