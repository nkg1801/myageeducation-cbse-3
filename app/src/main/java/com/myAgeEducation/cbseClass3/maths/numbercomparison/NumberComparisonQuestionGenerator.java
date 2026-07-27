package com.myAgeEducation.cbseClass3.maths.numbercomparison;

import com.myAgeEducation.cbseClass3.OptionUtils;
import com.myAgeEducation.cbsecommon.Question;

public class NumberComparisonQuestionGenerator
{
    private NumberComparisonQuestionGenerator()
    {
        // Prevent object creation
    }


    private static String buildQuestionText(
            NumberComparisonQuestionData data)
    {
        if (data.questionType ==
                ComparisonQuestionType.WHICH_IS_TRUE)
        {
            return "Which is true?";
        }

        return "Which is false?";
    }


    public static Question generateQuestion()
    {
        NumberComparisonQuestionData data = NumberComparisonDataGenerator.generate();

        Question question = new Question();

        question.setQuestion(buildQuestionText(data));

        /*question.setOption1(
                data.statements[0]);

        question.setOption2(
                data.statements[1]);

        question.setOption3(
                data.statements[2]);

        question.setOption4(
                data.statements[3]);*/

        OptionUtils.setQuestionOptions(question, data.statements);

        question.setAnswer(data.correctAnswer);

        return question;
    }
}
