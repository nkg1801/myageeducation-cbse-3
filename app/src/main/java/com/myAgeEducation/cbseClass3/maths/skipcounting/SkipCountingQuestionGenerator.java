package com.myAgeEducation.cbseClass3.maths.skipcounting;

import com.myAgeEducation.cbseClass3.OptionUtils;
import com.myAgeEducation.cbsecommon.Question;

import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SkipCountingQuestionGenerator
{
    private static final Random RANDOM = new Random();

    // Skip-counting interval
    private static final int MIN_INTERVAL = 5;
    private static final int MAX_INTERVAL = 50;

    // Starting number
    private static final int MIN_START_NUMBER = 1;
    private static final int MAX_START_NUMBER = 20;


    private SkipCountingQuestionGenerator()
    {
        // Prevent object creation
    }

    public static Question generateQuestion()
    {
        SkipCountingQuestionData data = generate();
        Question question = new Question();
        question.setQuestion(data.questionText);
        /*question.setOption1(data.options[0]);
        question.setOption2(data.options[1]);
        question.setOption3(data.options[2]);
        question.setOption4(data.options[3]);*/

        OptionUtils.setQuestionOptions(question, data.options);

        question.setAnswer(data.correctAnswer);
        return question;
    }

    public static SkipCountingQuestionData generate()
    {
        // Generate question and correct answer
        SkipCountingQuestionData data =
                generateQuestionData();

        // Generate and shuffle 4 options
        data.options =
                generateOptions(data);

        return data;
    }



    private static SkipCountingQuestionData generateQuestionData()
    {
        // Generate interval in multiples of 5:
        // 5, 10, 15, ... 50

        int interval =
                MIN_INTERVAL
                        + RANDOM.nextInt(
                        (MAX_INTERVAL - MIN_INTERVAL) / 5 + 1)
                        * 5;


        // Generate starting number:
        // 1 to 20

        int startNumber =
                MIN_START_NUMBER
                        + RANDOM.nextInt(
                        MAX_START_NUMBER
                                - MIN_START_NUMBER
                                + 1);


        // Generate the five numbers in the sequence

        int first =
                startNumber;

        int second =
                startNumber + interval;

        int third =
                startNumber + (2 * interval);

        int fourth =
                startNumber + (3 * interval);

        int fifth =
                startNumber + (4 * interval);


        // Generate question text

        String questionText =
                "Counting in "
                        + interval
                        + ": "
                        + first
                        + ", "
                        + second
                        + ", _____, _____, _____";


        // Correct answer

        String correctAnswer =
                third
                        + ", "
                        + fourth
                        + ", "
                        + fifth;


        return new SkipCountingQuestionData(
                interval,
                startNumber,
                questionText,
                correctAnswer);
    }

    private static String[] generateOptions(
            SkipCountingQuestionData questionData)
    {
        int interval =
                questionData.interval;

        int start =
                questionData.startNumber;

        int third =
                start + (2 * interval);

        int fourth =
                start + (3 * interval);

        int fifth =
                start + (4 * interval);


        Set<String> options =
                new LinkedHashSet<>();


        // Correct answer

        options.add(
                formatSequence(
                        third,
                        fourth,
                        fifth));


        // Wrong option 1:
        // Each number is 1 less

        options.add(
                formatSequence(
                        third - 1,
                        fourth - 1,
                        fifth - 1));


        // Wrong option 2:
        // Each number is 1 more

        options.add(
                formatSequence(
                        third + 1,
                        fourth + 1,
                        fifth + 1));


        // Wrong option 3:
        // Use a slightly different counting interval

        int wrongInterval =
                interval + 5;

        options.add(
                formatSequence(
                        start + (2 * wrongInterval),
                        start + (3 * wrongInterval),
                        start + (4 * wrongInterval)));


        // Convert to list and shuffle

        List<String> optionList =
                new ArrayList<>(options);

        Collections.shuffle(optionList);


        return optionList.toArray(
                new String[0]);
    }

    private static String formatSequence(
            int first,
            int second,
            int third)
    {
        return first
                + ", "
                + second
                + ", "
                + third;
    }
}