package com.myAgeEducation.cbseClass3.maths.pattern;

import com.myAgeEducation.cbseClass3.OptionUtils;
import com.myAgeEducation.cbsecommon.Question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class NumberPatternQuestionGenerator
{
    private static final String[] QUESTION_TEXTS =
            {
                    "Which number is missing from this sequence?",
                    "What comes in the blank?",
                    "Find the missing number.",
                    "Which number should come in the blank?"
            };

    private static final Random RANDOM = new Random();

    public static Question generateQuestion()
    {
        NumberPatternQuestionData questionData = generate();
        Question question = new Question();
        question.setQuestion(questionData.questionText);
        /*question.setOption1(questionData.options[0]);
        question.setOption2(questionData.options[1]);
        question.setOption3(questionData.options[2]);
        question.setOption4(questionData.options[3]);*/

        OptionUtils.setQuestionOptions(question, questionData.options);
        question.setAnswer(questionData.correctAnswer);
        return question;
    }

    private static NumberPatternQuestionData generate()
    {
        // Generate the number pattern
        NumberPatternData data = NumberPatternGenerator.generate();

        // Create question text
        String questionText = QUESTION_TEXTS[RANDOM.nextInt(QUESTION_TEXTS.length)] + "\n" + data.getSequenceText();

        // Correct answer
        String correctAnswer = String.valueOf(data.getMissingNumber());

        // Create question data
        NumberPatternQuestionData questionData = new NumberPatternQuestionData(data, questionText, correctAnswer);

        // Generate four options
        questionData.options = generateOptions( questionData);
        return questionData;
    }

    private static String[] generateOptions(
            NumberPatternQuestionData questionData)
    {
        int correctAnswer =
                Integer.parseInt(
                        questionData.correctAnswer);

        int step =
                questionData.patternData.step;

        Set<Integer> distractors =
                new LinkedHashSet<>();

        int[] candidates =
                {
                        correctAnswer - step,
                        correctAnswer + step,
                        correctAnswer - (2 * step),
                        correctAnswer + (2 * step),
                        correctAnswer - 1,
                        correctAnswer + 1
                };

        for (int value : candidates)
        {
            if (value > 0
                    && value != correctAnswer)
            {
                distractors.add(value);
            }

            if (distractors.size() == 3)
            {
                break;
            }
        }

        // Safety fallback
        int extraValue = correctAnswer + 2;

        while (distractors.size() < 3)
        {
            if (extraValue > 0
                    && extraValue != correctAnswer)
            {
                distractors.add(extraValue);
            }

            extraValue++;
        }

        // Now there are exactly 4 options
        List<Integer> options =
                new ArrayList<>();

        options.add(correctAnswer);
        options.addAll(distractors);

        Collections.shuffle(options);

        String[] result =
                new String[4];

        for (int i = 0; i < 4; i++)
        {
            result[i] =
                    String.valueOf(
                            options.get(i));
        }

        return result;
    }
}
