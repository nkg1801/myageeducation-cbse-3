package com.myAgeEducation.cbseClass3.maths.money;

public class MoneyQuestionData
{
    public final MoneyQuestionType type;

    public final String questionText;
    public final String correctAnswer;

    public String[] options;


    public MoneyQuestionData(
            MoneyQuestionType type,
            String questionText,
            String correctAnswer)
    {
        this.type = type;
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }
}