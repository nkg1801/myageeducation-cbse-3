package com.myAgeEducation.cbseClass3.maths.greatestsmallest;

import com.myAgeEducation.cbseClass3.OptionUtil;
import com.myAgeEducation.cbseClass3.OptionUtils;
import com.myAgeEducation.cbsecommon.Question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GreatestSmallestQuestionGenerator
{
    private GreatestSmallestQuestionGenerator()
    {
        // Prevent object creation
    }

    public static Question generateQuestion()
    {
        GreatestSmallestQuestionData data =
                GreatestSmallestDataGenerator.generate();

        String questionText =
                buildQuestionText(data);

        String correctAnswer =
                String.valueOf(
                        getCorrectAnswer(data));

        String[] options = generateOptions(data);

        Question question = new Question();

        question.setQuestion(questionText);

        /*question.setOption1(options[0]);
        question.setOption2(options[1]);
        question.setOption3(options[2]);
        question.setOption4(options[3]);*/

        OptionUtils.setQuestionOptions(question, options);
        question.setAnswer(correctAnswer);
        return question;
    }

    private static String buildQuestionText(
            GreatestSmallestQuestionData data)
    {
        if (data.type ==
                GreatestSmallestQuestionType.GREATEST)
        {
            return "Select the greatest number";
        }
        else
        {
            return "Select the smallest number";
        }
    }

    private static String[] generateOptions(
            GreatestSmallestQuestionData data)
    {
        List<String> options =
                new ArrayList<>();

        for (int number : data.numbers)
        {
            options.add(
                    String.valueOf(number));
        }

        Collections.shuffle(options);

        return options.toArray(
                new String[0]);
    }


    private static int getCorrectAnswer(
            GreatestSmallestQuestionData data)
    {
        int answer =
                data.numbers[0];

        for (int i = 1;
             i < data.numbers.length;
             i++)
        {
            if (data.type ==
                    GreatestSmallestQuestionType.GREATEST)
            {
                if (data.numbers[i] > answer)
                {
                    answer =
                            data.numbers[i];
                }
            }
            else
            {
                if (data.numbers[i] < answer)
                {
                    answer =
                            data.numbers[i];
                }
            }
        }

        return answer;
    }
}