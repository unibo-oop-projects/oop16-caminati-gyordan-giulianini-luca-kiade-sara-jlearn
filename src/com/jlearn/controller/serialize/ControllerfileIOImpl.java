package com.jlearn.controller.serialize;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

/**
 * Implement ControllerfileIOImpl interface whit same function.
 */
public class ControllerfileIOImpl implements ControllerfileIO {

    private final File file1;

    /**
     * Prepare the file and.
     *
     * @throws IOException
     *             an error with the file
     **/
    public ControllerfileIOImpl() throws IOException {
        this.file1 = new File(System.getProperty("user.home") + System.getProperty("file.separator") + "topars.csv");

        this.checkfile(this.file1);
    }

    @Override
    public void readExercise() {

        this.genImputStream(this.file1);
    }

    @Override
    public void saveStats() {
        // TODO Auto-generated method stub

    }

    @Override
    public void readStats() {
        // TODO Auto-generated method stub

    }

    private void checkfile(final File file) throws IOException {

        if (!file.exists() && !file.createNewFile()) {
            System.out.println("ERROR CAN'T CREATE NEW FILE");
        }

        if (!file.canRead()) {
            file.setReadable(true);
        }

        if (!file.canWrite()) {
            file.setWritable(true);
        }

    }

    private ObjectOutputStream genOutputStream(final File file) {
        try (ObjectOutputStream fileout = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(file)))) {
            return fileout;
        } catch (final FileNotFoundException exception) {
            System.out.println("A problem whit acces file" + exception.getMessage());
        } catch (final SecurityException exception) {
            System.out.println("Problem whit the permission of the file writable,redable" + exception.getMessage());
        } catch (final IOException exception) {
            System.out.println("Error on writing" + exception.getMessage());
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    private ObjectInputStream genImputStream(final File file) {
        try (ObjectInputStream filein = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(file)))) {
            return filein;
        } catch (final FileNotFoundException exception) {
            System.out.println("A problem whit acces file" + exception.getMessage());
        } catch (final SecurityException exception) {
            System.out.println("Problem whit the permission of the file writable,redable" + exception.getMessage());
        } catch (final IOException exception) {
            System.out.println("Error on writing" + exception.getMessage());
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    private BufferedWriter getBufferedsWriter(final File file) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            return writer;
        } catch (final IOException exception) {
            // TODO: handle exception
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    private BufferedReader getBufferedReader(final File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            return reader;
        } catch (final IOException exception) {
            // TODO: handle exception
        } catch (final Exception exception) {
            System.out.println(exception.getMessage());
            exception.printStackTrace();
        }
        return null;

    }

    public void getcsv(final File file) throws IOException {

        final Reader io = this.getBufferedReader(file);
        for (final CSVRecord record : CSVFormat.DEFAULT.withDelimiter('|').withDelimiter(':').parse(io)) {
            final List<String> lista = new ArrayList<>();
            for (final String field : record) {
                System.out.print("\"" + field + "\", ");
                lista.add(field);
            }
            System.out.println(lista);
        }
    }

}
