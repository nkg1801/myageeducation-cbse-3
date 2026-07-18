package com.myAgeEducation.cbseClass3.maths.numbercomparison;

import com.myAgeEducation.cbseClass3.maths.utils.QuestionTextUtil;
import com.myAgeEducation.cbsecommon.Question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ComparisonSymbolQuestionGenerator
{
    private ComparisonSymbolQuestionGenerator()
    {
        // Prevent object creation
    }

    public static Question generateQuestion()
    {
        ComparisonSymbolQuestionData data =
                ComparisonSymbolDataGenerator.generate();

        String[] options =
                generateOptions();

        Question question =
                new Question();

        question.setQuestion(
                buildQuestionText(data));

        question.setOption1(options[0]);
        question.setOption2(options[1]);
        question.setOption3(options[2]);
        question.setOption4(options[3]);

        question.setAnswer(
                data.correctAnswer);

        return question;
    }

    private static String buildQuestionText(ComparisonSymbolQuestionData data)
    {
        String comparison = data.left + " ___ " + data.right;

        return QuestionTextUtil.random(
                "Choose the correct sign.\n\n" + comparison,
                "Fill in the correct sign.\n\n" + comparison,
                "Which symbol makes the statement correct?\n\n" + comparison,
                "Select the correct comparison sign.\n\n" + comparison,
                "Complete the comparison using the correct sign.\n\n" + comparison
        );
    }


    private static String[] generateOptions()
    {
        List<String> options =
                new ArrayList<>();

        options.add("<");
        options.add(">");
        options.add("=");
        options.add("≠");

        Collections.shuffle(options);

        return options.toArray(
                new String[0]);
    }
}
