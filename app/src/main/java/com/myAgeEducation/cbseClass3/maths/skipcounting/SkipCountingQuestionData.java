package com.myAgeEducation.cbseClass3.maths.skipcounting;

public class SkipCountingQuestionData
{
    public final int interval;
    public final int startNumber;

    public final String questionText;
    public final String correctAnswer;

    public String[] options;


    public SkipCountingQuestionData(
            int interval,
            int startNumber,
            String questionText,
            String correctAnswer)
    {
        this.interval = interval;
        this.startNumber = startNumber;
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }
}
