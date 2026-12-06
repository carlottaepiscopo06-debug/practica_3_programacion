package archives;
import list.ListPatients;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class serializationArchive {
    /**
     * Serializes and saves the waiting room list to a binary file.
     *
     * @param list     The ListPatients instance to save.
     * @param filePath The destination file path.
     * @throws IOException If an I/O error occurs while writing the file.
     */
    public void saveList(ListPatients list, String filePath) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(list);
        }
    }

    /**
     * Deserializes and loads a ListPatients instance from a binary file.
     *
     * @param filePath The path of the serialized file.
     * @return The restored ListPatients object.
     * @throws IOException            If an I/O error occurs while reading the file.
     * @throws ClassNotFoundException If a serialized class definition cannot be found.
     */
    public ListPatients loadList(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            return (ListPatients) ois.readObject();
        }
    }
}
