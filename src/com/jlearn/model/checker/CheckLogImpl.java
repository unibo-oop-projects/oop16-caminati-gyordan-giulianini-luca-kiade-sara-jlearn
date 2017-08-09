package com.jlearn.model.checker;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.jlearn.model.checker.Checker.Result;

/**
 *
 * A class made to trace exercises checking information.
 *
 */
public class CheckLogImpl implements CheckLog {
    /**
     *
     */
    private static final long serialVersionUID = 5781585993112827730L;
    private final Map<Integer, Checker.Result> log;

    /**
     * The constructor.
     *
     * @param log
     *            a map having a question ID as key and the related result as value
     */
    public CheckLogImpl(final Map<Integer, Checker.Result> log) {
        this.log = log;

    }

    @Override
    public int getAnswersNumberByResult(final Result result) {
        return this.getAnswersIDsByResult(result).size();
    }

    @Override
    public List<Integer> getAnswersIDsByResult(final Result result) {

        return this.log.entrySet().stream()
                .filter(x -> x.getValue().equals(result))
                .map(x -> x.getKey())
                .collect(Collectors.toList());

    }

}
