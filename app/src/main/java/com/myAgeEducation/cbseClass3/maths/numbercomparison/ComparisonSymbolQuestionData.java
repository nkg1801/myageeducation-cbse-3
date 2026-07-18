package com.myAgeEducation.cbseClass3.maths.numbercomparison;

public class ComparisonSymbolQuestionData
{
    public final int left;

    public final int right;

    public final String correctAnswer;

    public ComparisonSymbolQuestionData(
            int left,
            int right,
            String correctAnswer)
    {
        this.left = left;
        this.right = right;
        this.correctAnswer = correctAnswer;
    }
}