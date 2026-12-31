
package services;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileDataStore {

    public static void saveData(Object data, String filePath)
            throws IOException {

        Path path = Paths.get(filePath);

        Path parent = path.toAbsolutePath().getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(path.toFile()))) {

            output.writeObject(data);
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> T loadData(String filePath)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(filePath))) {

            return (T) input.readObject();
        }
    }
}
