import java.io.*;

public class FileManager {

    public static void save(Object data, String filename) {

        try {

            ObjectOutputStream out =new ObjectOutputStream(
                            new FileOutputStream(filename)
                    );

            out.writeObject(data);
            out.close();

            System.out.println("Data Saved Successfully!");

        } catch (IOException e) {

            System.out.println("Error Saving Data!");
        }
    }

    public static Object load(String filename, Object defaultData) {

        File file = new File(filename);

        if (!file.exists()) {
            return defaultData;
        }

        try {

            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(filename)
                    );

            Object data = in.readObject();
            in.close();

            return data;

        } catch (Exception e) {

            System.out.println("Error Loading Data!");
            return defaultData;
            
        }
    }
}
