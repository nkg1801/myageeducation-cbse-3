package com.myAgeEducation.cbseClass3.maths.shapes;

public class ShapeQuestionData
{
    public ShapeData shapeData;
    public ShapeQuestionType questionType;
    public String questionText;
    public String correctAnswer;
    public String[] options;
    public String imageCode;


    public ShapeQuestionData(ShapeData shapeData, ShapeQuestionType questionType, String questionText, String correctAnswer)
    {
        this.shapeData = shapeData;
        this.questionType = questionType;
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }


}
