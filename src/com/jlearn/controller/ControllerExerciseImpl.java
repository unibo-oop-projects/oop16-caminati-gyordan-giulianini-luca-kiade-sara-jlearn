package com.jlearn.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.log4j.Logger;

import com.jlearn.controller.exercise.AudioAgentImpl;
import com.jlearn.controller.exercise.ParserImpl;
import com.jlearn.controller.exercise.TimerAgentImpl;
import com.jlearn.controller.exercise.TimerEventImpl;
import com.jlearn.controller.serialize.FileManager;
import com.jlearn.controller.serialize.FileManagerImpl;
import com.jlearn.model.checker.UnitChecker;
import com.jlearn.model.checker.UnitCheckerImpl;
import com.jlearn.model.exercises.AudioExerciseBuilder;
import com.jlearn.model.exercises.CompleteExerciseBuilder;
import com.jlearn.model.exercises.Exercise;
import com.jlearn.model.exercises.MultiExerciseBuilder;
import com.jlearn.model.exercises.TrueFalseExerciseBuilder;
import com.jlearn.model.exercises.Unit;
import com.jlearn.model.exercises.UnitImpl;
import com.jlearn.view.ui.UIExercise;
import com.jlearn.view.ui.UITheory;
import com.jlearn.view.utilities.QuestionToView;
import com.jlearn.view.utilities.enums.ExerciseType;
import com.jlearn.view.utilities.enums.NotificationType;
import com.jlearn.view.utilities.enums.NotificationType.Duration;

import eu.hansolo.enzo.notification.NotificationEvent;
import javafx.application.Platform;
import javafx.event.EventHandler;

/**
 * Exercises controller,controls timer and other features.
 */
public final class ControllerExerciseImpl implements ControllerExercise, UpdatableUi {

    private final Set<UIExercise> uiExercise;
    private final Set<UITheory> uiTheory;
    private final TimerAgentImpl agentTimer;
    private final AudioAgentImpl agentAudioExercise;

    private int actualUnit;
    private final List<ExerciseType> exerciseSequence;
    private static final String COMPLETE_QUESTION_REGEX = ",";
    private final FileManager fileManager;
    private Unit unit;
    private final ControllerLogic controllerLogic;

    private UnitChecker checker;
    private static final Logger LOG = Logger.getLogger(ControllerExerciseImpl.class);

    private static ControllerExercise controllerExObj;
    private final ParserImpl pars = new ParserImpl();

    /**
     * The constructor.
     *
     * @throws IOException
     *             Input/Output Exception
     */
    private ControllerExerciseImpl() {
        // LOG.setLevel(Level.OFF);
        this.fileManager = FileManagerImpl.getInstance();
        this.exerciseSequence = new ArrayList<>();
        this.agentAudioExercise = new AudioAgentImpl();

        this.controllerLogic = ControllerLogicImpl.getInstance();
        this.actualUnit = 0;
        this.uiExercise = new HashSet<>();
        this.uiTheory = new HashSet<>();
        this.agentTimer = new TimerAgentImpl(10, "AudioAgent");
        this.startTimer();
        this.pauseTimer();
        this.agentTimer.attacheController(this);

    }

    /**
     *
     * @return The only instance of {@link ControllerExercise}
     */
    public static ControllerExercise getInstance() {

        synchronized (ControllerExerciseImpl.class) {
            if (controllerExObj == null) {

                controllerExObj = new ControllerExerciseImpl();
            }
        }
        return controllerExObj;
    }

    @Override
    public void attacheExerciseUI(final UIExercise observedUI) {
        this.uiExercise.add(observedUI);
    }

    @Override
    public void attacheTheoryUI(final UITheory observedUI) {

        this.uiTheory.add(observedUI);

    }

    @Override
    public void pauseTimer() {
        this.agentTimer.pauseTimer();

    }

    @Override
    public void resumeTimer() {
        this.agentTimer.resumeTimer();
    }

    @Override
    public void timerChanged(final TimerEventImpl ev) {
        this.uiExercise.forEach((jfxcontroller) -> jfxcontroller.updateTimerView(ev));

    }

    private void showPopUp(final String title, final String message, final NotificationType.Duration secondsDuration,
            final NotificationType notiType, final EventHandler<NotificationEvent> ev) {

        Platform.runLater(() -> {
            this.uiExercise.forEach((jfxcontroller) -> jfxcontroller.showNotificationPopup(title, message,
                    secondsDuration, notiType, ev));
        });

    }

    private void fileNotFoundExp() {
        this.showPopUp("I/O Error", "Error File not found, see log.", Duration.VERY_VERY_LONG, NotificationType.ERROR,
                null);
    }

    private void strangeIOExp() {
        this.showPopUp("Strange I/O Error", "Some Error occured, see log. ", Duration.VERY_VERY_LONG,
                NotificationType.ERROR,
                null);

    }

    private void strangeExp() {
        this.showPopUp("Strange Error", "Some Error occured, see log.", Duration.VERY_VERY_LONG,
                NotificationType.ERROR, null);

    }

    // LA VIEW MI CHIAMA NON APPENA L'UTENTE SELEZIONA IL LIVELLO
    @Override
    public boolean moduleSelected(final int selectedIndex) {

        if (this.controllerLogic.checkUser()) {
            final Map<ExerciseType, List<String>> mapViewDom = new HashMap<>();

            LOG.debug("Level: " + selectedIndex + System.getProperty("line.separator") + "Load List");

            try {
                this.initAudio(selectedIndex);
                this.pars.inizializeParser(selectedIndex);

                // PREPARO MAPPA PER NINI
                this.pars.forEachRemaining(exercise -> {
                    mapViewDom.put(exercise.getX(),
                            exercise.getY().stream().map(pair -> pair.getX()).collect(Collectors.toList()));
                });

                this.unit = this.initUnit(this.pars);

                Platform.runLater(() -> {
                    this.uiExercise.forEach((jfxcontroller) -> jfxcontroller
                            .setViewModule(QuestionToView.getQuestionToView(mapViewDom,
                                    this.pars.getMultiExRisp(),
                                    mapViewDom.values().iterator().next().size())));

                });
                this.actualUnit = selectedIndex;
            } catch (

            final FileNotFoundException e) {
                this.fileNotFoundExp();
                LOG.error("File csv not found! :", e);
            } catch (final IOException e) {
                LOG.error("I/O Error! :", e);
                this.strangeIOExp();
            } catch (final Exception e) {
                LOG.error("Strange Error! :", e);
                this.strangeExp();
            }
            this.agentTimer.changeStartTime(this.controllerLogic.getActualDiff().getSecs());

            this.resumeTimer();
            return true;
        } else {
            this.showPopUp("Error User", "Select one User", Duration.MEDIUM, NotificationType.WARNING, null);
            return false;
        }

    }

    private UnitImpl initUnit(final ParserImpl pars) {

        final CompleteExerciseBuilder complBuilder = new CompleteExerciseBuilder();
        final MultiExerciseBuilder multiBuilder = new MultiExerciseBuilder();
        final TrueFalseExerciseBuilder trufalBuilder = new TrueFalseExerciseBuilder();
        final AudioExerciseBuilder audBuilder = new AudioExerciseBuilder();
        final List<Exercise<?>> listEs = new ArrayList<>();

        this.exerciseSequence.clear();
        pars.resetIterator();

        pars.forEachRemaining(exercise -> {

            final ExerciseType ex = exercise.getX();

            this.exerciseSequence.add(ex);
            switch (ex) {
            case AUDIO:
                // RIGUARDA ORA NON ESISTE TIPO AUDIO
                exercise.getY().forEach(pair -> {
                    audBuilder.addQuestion(pair.getX(),
                            pair.getY()
                                    .stream()
                                    .map(answer -> answer.equals("F") ? Optional.of(false) : Optional.of(true))
                                    .collect(Collectors.toList()));
                });
                listEs.add(audBuilder.build());
                break;

            case COMPLETE:

                exercise.getY().forEach(pair -> {
                    complBuilder.addQuestion(pair.getX(), pair.getY());
                });

                listEs.add(complBuilder.build());
                break;

            case MULTI:

                exercise.getY().forEach(pair -> {
                    multiBuilder.addQuestion(pair.getX(), pair.getY());
                });

                listEs.add(multiBuilder.build());
                break;
            case TRUE_FALSE:

                exercise.getY().forEach(pair -> {
                    trufalBuilder.addQuestion(pair.getX(),
                            pair.getY()
                                    .stream()
                                    .map(answer -> answer.equals("F") ? Optional.of(false) : Optional.of(true))
                                    .collect(Collectors.toList()));
                });
                listEs.add(trufalBuilder.build());
                break;
            default:
                LOG.warn("Enter in switch defaul case Possible Error");
                break;
            }

        });
        return new UnitImpl(listEs, this.actualUnit);

    }

    private void initAudio(final int selectedIndex) throws URISyntaxException {
        this.agentAudioExercise.changeTrack(this.getClass()
                .getResource(this.fileManager.getPathAud(Integer.toString(selectedIndex)))
                .toURI()
                .toString());

    }

    private boolean checkAudio() {
        return (this.agentAudioExercise != null) && this.agentAudioExercise.canStart();
    }

    @Override
    public Boolean stopAudioExercise() {
        if (this.checkAudio()) {
            LOG.info("Audio stopped");
            this.agentAudioExercise.stopPlayer();
            return true;
        }
        return false;
    }

    @Override
    public Boolean pauseAudioExercise() {
        if (this.checkAudio()) {
            LOG.info("Audio paused");
            this.agentAudioExercise.pausePlayer();
            return true;
        }
        return false;
    }

    @Override
    public Boolean playAudioExercise() {
        if (this.checkAudio()) {
            LOG.info("Audio played");
            this.agentAudioExercise.startPlayer();
            return true;
        }
        return false;
    }

    @Override
    public List<Integer> getViewModule(final Map<ExerciseType, List<?>> mappaOut) {
        // LOG.debug(mappaOut);

        final List<Integer> answerErrorPos = new ArrayList<>();
        final List<List<?>> listAns = new ArrayList<>();

        try {

            this.pars.exerciseSequence().forEach(exTipe -> {

                switch (exTipe) {
                case AUDIO:
                    listAns.add(mappaOut.get(exTipe)
                            .stream()
                            .map(answ -> Optional.of((Boolean) answ))
                            .collect(Collectors.toList()));
                    break;

                case TRUE_FALSE:
                    listAns.add(
                            mappaOut.get(exTipe)
                                    .stream()
                                    .map(answ -> Optional.of((Boolean) answ))
                                    .collect(Collectors.toList()));
                    break;

                case MULTI:
                    listAns.add(
                            mappaOut.get(exTipe)
                                    .stream()
                                    .map(answ -> answ == null
                                            ? this.unit.getExercisesByType(exTipe).get(0).getNullValue()
                                            : answ)
                                    .collect(Collectors.toList()));
                    break;

                case COMPLETE:

                    final List<String[]> listUserAnsw = mappaOut.get(exTipe)
                            .stream()
                            .map(answ -> ((String) answ).split(COMPLETE_QUESTION_REGEX))
                            .collect(Collectors.toList());

                    this.checkInputView(exTipe, listUserAnsw, answerErrorPos);

                    this.pauseTimer();

                    final List<String> lisSplittedAnsw = new ArrayList<>();

                    for (final String[] arrAnsw : listUserAnsw) {
                        for (final String splittedAnsw : arrAnsw) {
                            lisSplittedAnsw.add(splittedAnsw);
                        }

                    }

                    listAns.add(lisSplittedAnsw);

                    break;

                default:
                    LOG.warn("Enter in switch defaul case Possible Error");
                    break;
                }

            });

            this.checker = new UnitCheckerImpl(this.unit, listAns,
                    this.agentTimer.getTimerRemainingTime(),
                    this.controllerLogic.getActualDiff());

            this.controllerLogic.updateStats(this.actualUnit, this.checker);
            this.controllerLogic.saveChanges();
            this.getWrongAnswerPosition();

            Platform.runLater(() -> {
                this.uiExercise.forEach((jfxcontroller) -> {
                    jfxcontroller.resetScreen();
                });
            });

        } catch (final InputMismatchException e) {

            LOG.debug("Wrong input exercice form user");
            this.showPopUp("Complete section error", "Enter the correct number of answers", Duration.LONG,
                    NotificationType.WARNING, null);

        }

        return answerErrorPos;
    }

    private void checkInputView(final ExerciseType exTipe, final List<String[]> listUserAnsw,
            final List<Integer> answerErrorPos) {

        final List<?> listAnsw = this.unit.getExercisesByType(exTipe).get(0).getAnswers();

        for (int i = 0; i < listAnsw.size(); i++) {
            if (((List<?>) listAnsw.get(i)).size() != listUserAnsw.get(i).length) {
                answerErrorPos.add(i);
            }

        }
        if (!answerErrorPos.isEmpty()) {
            throw new InputMismatchException();
        }

    }

    @Override
    public List<List<Integer>> getWrongAnswerPosition() {
        final List<Integer> listAnsw = this.unit.getExercisesByType(ExerciseType.COMPLETE)
                .get(0)
                .getNumAnswersForEachQuestion();

        final List<List<Integer>> listExercisePositionError = new ArrayList<>();

        this.checker.getUnitCheckLogs().forEach(listWrongWord -> {
            listExercisePositionError
                    .add(listWrongWord.getAnswersIDsByResult(com.jlearn.model.checker.Checker.Result.WRONG_ANSWER));

        });

        final List<Integer> lis = new ArrayList<>();
        listExercisePositionError.get(this.exerciseSequence.indexOf(ExerciseType.COMPLETE)).forEach(wrongWord -> {
            int pos = 0;
            int val = 0;
            while (pos < listAnsw.size()) {
                val += listAnsw.get(pos);
                if ((val > wrongWord) && !lis.contains(pos)) {

                    lis.add(pos);
                    break;

                }
                pos++;
            }
        });

        listExercisePositionError.set(this.exerciseSequence.indexOf(ExerciseType.COMPLETE), lis);

        return listExercisePositionError;

    }

    @Override
    public void startTimer() {
        LOG.info("Agent timer created and started");
        this.agentTimer.start();

    }

    @Override
    public void resetTimer() {
        LOG.info("Agent timer reset");
        this.pauseTimer();
        this.agentTimer.resetTimer();
    }

    @Override
    public int getActualUnitId() {
        return this.actualUnit;
    }

    @Override
    public void loadPdf(final int level) {
        Platform.runLater(() -> this.uiTheory
                .forEach(t -> t.showPdf("http://www.adobe.com/devnet/acrobat/pdfs/pdf_open_parameters.pdf")));
    }
}
