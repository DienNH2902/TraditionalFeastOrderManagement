/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tool;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ACER
 */
public class FileUtils {

    public static <T> List<T> readFile(String filePath) {
    List<T> result = new ArrayList<>();
    File f = new File(filePath);
    // Check if file exists and has content before opening stream
    if (!f.exists() || f.length() == 0) {
        System.out.println("File not exist");
        return result; 
    }

    try (FileInputStream fis = new FileInputStream(f);
         ObjectInputStream ois = new ObjectInputStream(fis)) {
        
        // Use the available() check from your reference images
        while (fis.available() > 0) {
            T x = (T) ois.readObject();
            result.add(x);
        }
    } catch (Exception ex) {
        System.out.println("Read file error!");
        ex.printStackTrace(); // Use this to see the exact error type
    }
    return result;
}

    public static <T> void saveFile(List<T> list, String path) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(path))) {

            for (T t : list) {
                oos.writeObject(t);
            }

        } catch (Exception e) {
            System.out.println("Save file error!");
        }
    }
}
