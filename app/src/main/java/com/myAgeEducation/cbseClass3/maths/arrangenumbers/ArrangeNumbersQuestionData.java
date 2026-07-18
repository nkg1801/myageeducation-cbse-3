package com.myAgeEducation.cbseClass3.maths.arrangenumbers;

public class ArrangeNumbersQuestionData
{
    public final int[] originalNumbers;
    public final int[] arrangedNumbers;
    public final boolean ascending;

    public ArrangeNumbersQuestionData(
            int[] originalNumbers,
            int[] arrangedNumbers,
            boolean ascending)
    {
        this.originalNumbers = originalNumbers;
        this.arrangedNumbers = arrangedNumbers;
        this.ascending = ascending;
    }
}