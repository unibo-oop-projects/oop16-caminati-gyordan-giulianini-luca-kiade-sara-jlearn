package com.jlearn.model.checker;

/**
 * CheckLogBuilder implementation.
 */
public class CheckLogBuilderImpl implements CheckLogBuilder {

    private int rightAnswers;
    private int wrongAnswers;
    private int nullAnswers;
    private boolean built;

    /**
     * The constructor.
     */
    public CheckLogBuilderImpl() {
        this.rightAnswers = 0;
        this.wrongAnswers = 0;
        this.nullAnswers = 0;
        this.built = false;
    }

    @Override
    public void addRightAns() {
        this.checkEndCorrection();
        this.rightAnswers++;

    }

    @Override
    public void addWrongAns() {
        this.checkEndCorrection();
        this.wrongAnswers++;
    }

    @Override
    public void addNullAns() {
        this.checkEndCorrection();
        this.nullAnswers++;

    }

    private void checkEndCorrection() {
        if (!this.built) {
            throw new IllegalStateException("correction in progress, final results aren't available yet");
        }
    }

    @Override
    public CheckLog build() {
        if (this.built) {
            throw new IllegalStateException("Can only build once");
        }

        this.built = true;
        return new CheckLog(this.rightAnswers, this.wrongAnswers, this.nullAnswers);
    }

}
