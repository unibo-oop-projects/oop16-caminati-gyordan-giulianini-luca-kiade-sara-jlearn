package com.jlearn.controller.exercise;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.view.utilities.ExerciseType;
import com.jlearn.view.utilities.Pair;

/**
 * An class represent the csv file parser whit pattern iterator.
 */
public class ParserImpl implements Iterator<Pair<ExerciseType, List<Pair<String, List<String>>>>>, Parser {

    private static final String                                              ANSWER_REGEX          = "+";
    private static final String                                              QUESTION_REGEX        = "*";
    private static final char                                                WORD_REGEX            = '#';
    private int                                                              index;
    private static final String                                              EXERCISE_DELIMITER    = "----";
    private static final String                                              EXERCISE_DELIMITER_RE = "-";
    private final List<List<String>>                                         listaCombo;
    private final List<Pair<ExerciseType, List<Pair<String, List<String>>>>> lisModule;
    private final FileManager                                                fileManager;

    /**
     * Initialize the parser.
     */
    public ParserImpl() {
        this.fileManager = FileManagerImpl.getInstance();
        this.index = 0;
        this.lisModule = new ArrayList<>();
        this.listaCombo = new ArrayList<>();
    }

    private void clearData() {
        this.lisModule.clear();
        this.listaCombo.clear();
    }

    @Override
    public void inizializeParser(final int selectedIndex) throws IOException {
        this.clearData();
        this.resetIterator();
        try (Reader reader = this.fileManager.getCsvExerciseReader(selectedIndex)) {

            final List<String> listaRisp = new ArrayList<>();
            final List<String> listaDom = new ArrayList<>();
            final List<String> listaRispPoss = new ArrayList<>();
            String dom = null;
            final List<Pair<String, List<String>>> lisExercise = new ArrayList<>();
            // final Map<ExerciseType, Pair<String, List<String>>> mapViewDom =
            // new HashMap<>();

            for (final CSVRecord record : CSVFormat.DEFAULT.withDelimiter(WORD_REGEX)
                    .parse(reader)) {
                // listaRisp.add(QUESTION_REGEX);
                for (final String field : record) {

                    if (field.contains(EXERCISE_DELIMITER)) {

                        if (!listaRisp.isEmpty()) {
                            lisExercise.add(new Pair<String, List<String>>(dom, new ArrayList<>(listaRisp)));
                            listaRisp.clear();
                        }

                        this.lisModule.add(new Pair<>(ExerciseType.valueOf(field.replace(EXERCISE_DELIMITER_RE, "")),
                                new ArrayList<>(lisExercise)));

                        listaDom.clear();
                        lisExercise.clear();

                    } else {
                        if (field.contains(QUESTION_REGEX)) {

                            if (!listaRisp.isEmpty()) {
                                lisExercise.add(new Pair<String, List<String>>(dom, new ArrayList<>(listaRisp)));
                                listaRisp.clear();
                            }

                            dom = field.replace(QUESTION_REGEX, "")
                                    .trim();

                            if (!listaRispPoss.isEmpty()) {
                                this.listaCombo.add(new ArrayList<>(listaRispPoss));
                                listaRispPoss.clear();
                            }

                        } else if (field.contains(ANSWER_REGEX)) {
                            listaRisp.add(field.replace(ANSWER_REGEX, "")
                                    .trim());
                        } else {
                            listaRispPoss.add(field.trim());
                        }
                    }
                }

            }
        }

    }

    /*
     * private void setMapDom(final ExerciseType es, final Map<ExerciseType, List<String>> mapViewDom, final
     * List<String> listaDom, final List<String> listaRisp) { final List<String> risp = new ArrayList<>();
     * listaRisp.remove(listaRisp.lastIndexOf(QUESTION_REGEX)); listaRisp.remove(0);
     *
     * listaRisp.indexOf(QUESTION_REGEX); mapViewDom.put(es, new ArrayList<>(listaDom));
     *
     * for (final String dom : listaDom) { final int i = 0;
     *
     * while (i < listaRisp.size()) {
     *
     * if (!listaRisp.get(i).equals(QUESTION_REGEX)) { risp.add(listaRisp.get(i)); listaRisp.remove(i); } else {
     * listaRisp.remove(i); break; } }
     *
     * dom.getClass(); // consegno ha sara // System.out.println(ExerciseType.values()[es]); // System.out.println(dom);
     * // System.out.println(risp); risp.clear(); } // System.out.println("----" + ExerciseType.values()[es]); //
     * System.out.println("----" + listaDom); // System.out.println("----" + listaRisp);
     *
     * }
     */
    /**
     * Reset the Iterator to the starting index whit the same data.
     */
    public void resetIterator() {
        this.index = 0;
    }

    @Override
    public boolean hasNext() {
        return this.index < (ExerciseType.values().length);
    }

    @Override
    public Pair<ExerciseType, List<Pair<String, List<String>>>> next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        return this.lisModule.get(this.index++);
    }

    /**
     * Return the possible answer for {@link ExerciseType} Multi.
     *
     * @return {@link List} of {@link String} whit all possible answer into another {@link List}
     */
    public List<List<String>> getMultiExRisp() {
        return this.listaCombo;
    }

    @Override
    public List<ExerciseType> exerciseSequence() {
        return this.lisModule.stream().map(pair -> pair.getX()).collect(Collectors.toList());
    }

}
