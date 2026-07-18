package com.myAgeEducation.cbseClass3.maths.additions;

import com.myAgeEducation.cbseClass3.OptionUtil;
import com.myAgeEducation.cbsecommon.Question;

import java.util.LinkedHashSet;
import java.util.Set;

public class AdditionStoryQuestionGenerator
{
    private AdditionStoryQuestionGenerator()
    {
    }

    public static Question generateQuestion()
    {
        AdditionStoryQuestionData data =
                AdditionStoryDataGenerator.generate();

        String correctAnswer =
                String.valueOf(data.answer);

        String[] options =
                generateOptions(data.answer);

        Question question =
                new Question();

        question.setQuestion(data.question);

        question.setOption1(options[0]);
        question.setOption2(options[1]);
        question.setOption3(options[2]);
        question.setOption4(options[3]);

        question.setAnswer(correctAnswer);

        return question;
    }

    private static String[] generateOptions(
            int correctAnswer)
    {
        Set<String> distractors =
                new LinkedHashSet<>();

        distractors.add(
                String.valueOf(correctAnswer + 1));

        distractors.add(
                String.valueOf(correctAnswer - 1));

        distractors.add(
                String.valueOf(correctAnswer + 10));

        distractors.add(
                String.valueOf(correctAnswer - 10));

        distractors.add(
                String.valueOf(correctAnswer + 2));

        distractors.add(
                String.valueOf(correctAnswer - 2));

        return OptionUtil.createOptions(
                String.valueOf(correctAnswer),
                distractors, 4);
    }
}