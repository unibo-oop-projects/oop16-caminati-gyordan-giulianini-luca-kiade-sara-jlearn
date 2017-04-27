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

        this.chechkfile(this.file1);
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

    private void chechkfile(final File file) throws IOException {

        if (!file.exists()) {
            file.createNewFile();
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
        } catch (final FileNotFoundException e) {
            System.out.println("A problem whit acces file" + e.getMessage());
        } catch (final SecurityException e) {
            System.out.println("Problem whit the permission of the file writable,redable" + e.getMessage());
        } catch (final NullPointerException e) {
            System.out.println("Check is not null!" + e.getMessage());
        } catch (final IOException e) {
            System.out.println("Error on writing" + e.getMessage());
        } catch (final Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return null;

    }

    private ObjectInputStream genImputStream(final File file) {
        try (ObjectInputStream filein = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(file)))) {
            return filein;
        } catch (final FileNotFoundException e) {
            System.out.println("A problem whit acces file" + e.getMessage());
        } catch (final SecurityException e) {
            System.out.println("Problem whit the permission of the file writable,redable" + e.getMessage());
        } catch (final NullPointerException e) {
            System.out.println("Check is not null!" + e.getMessage());
        } catch (final IOException e) {
            System.out.println("Error on writing" + e.getMessage());
        } catch (final Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return null;

    }

    private BufferedWriter getBufferedsWriter(final File file) {
        try (final BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            return writer;
        } catch (final IOException e) {
            // TODO: handle exception
        } catch (final Exception e) {
            // TODO: handle exception
        }
        return null;

    }

    private BufferedReader getBufferedReader(final File file) {
        try (final BufferedReader writer = new BufferedReader(new FileReader(file))) {
            return writer;
        } catch (final IOException e) {
            // TODO: handle exception
        } catch (final Exception e) {
            // TODO: handle exception
        }
        return null;

    }

}
