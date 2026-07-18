package com.myAgeEducation.cbseClass3.maths.pattern;

public class WeekdayPatternQuestionData
{
    public WeekdayPatternData patternData;

    public String questionText;
    public String correctAnswer;
    public String[] options;

    public WeekdayPatternQuestionData(
            WeekdayPatternData patternData,
            String questionText,
            String correctAnswer)
    {
        this.patternData = patternData;
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }
}