package com.myAgeEducation.cbseClass3.maths.fractions;

import com.myAgeEducation.cbsecommon.Question;

public class FractionTrueFalseQuestionGenerator
{
    public static Question generateQuestion()
    {
        // Generate the fraction and statement
        FractionTrueFalseData data =
                FractionTrueFalseGenerator.generate();

        // Create the question text
        String questionText = "In the fraction shown below, " + data.statement + " True or False?";

        // Create the correct answer
        String answer = data.answer ? "TRUE" : "FALSE";

        Question question = new Question();

        question.setQuestion(questionText);

        question.setOption1("TRUE");
        question.setOption2("FALSE");

        question.setAnswer(answer);

        question.setImage(
                createImageCode(
                        data.numerator,
                        data.denominator));

        return question;
    }

    private static String createImageCode(
            int numerator,
            int denominator)
    {
        return "NUMERICFRACTION"
                + "_"
                + numerator
                + "_"
                + denominator;
    }
}