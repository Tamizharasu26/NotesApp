import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SimpleNotesManager{
    private static final String FILE_NAME="notes.txt";
    public void saveNotes(List<String> notes){
        try (FileWriter fw = new FileWriter(FILE_NAME)){
            for(String note:notes){
                fw.write(note+System.lineSeparator());
            }
            System.out.println("Notes Saved.");
        } catch (Exception e) {
            System.out.println("Error in writing notes");
        }
    }
    public List<String> readNotes(){
        List<String> notes=new ArrayList<>();
        try(BufferedReader bf=new BufferedReader(new FileReader(FILE_NAME))){
            String line;
            while((line=bf.readLine())!=null){
                notes.add(line);
            }
        }
        catch(Exception e){
            System.out.println("Error in reading notes");
        }
        return notes;
    }
    public static void main(String[] args){
        SimpleNotesManager snm=new SimpleNotesManager();
        Scanner sc=new Scanner(System.in);
        List<String> notes=new ArrayList<>();
        while(true){
            System.out.println("1.Add Note");
            System.out.println("2.Save Notes to File");
            System.out.println("3>Read and View Notes from Files");
            System.out.println("4.Exit");
            System.out.print("Choose Option:");
            int ch=sc.nextInt();
            sc.nextLine();
            System.out.println();
            switch(ch){
                case 1:
                    System.out.print("Enter note:");
                    String note=sc.nextLine();
                    notes.add(note);
                    System.out.println("Note added in memory");
                    System.out.println();
                    break;
                case 2:
                    snm.saveNotes(notes);
                    System.out.println();
                    break;
                case 3:
                    List<String> savednotes=snm.readNotes();
                    if(savednotes.isEmpty()){
                        System.out.println("No notes exist");
                        System.out.println();
                    }else{
                        System.out.println("Saved Notes:");
                        for(String n:savednotes){
                            System.out.println(" - "+n);
                        }
                        System.out.println();
                    }
                    break;
                case 4:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Enter a valid choice!");
                    System.out.println();
                    break;
            }
        }
    }
}