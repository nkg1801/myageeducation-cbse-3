package com.myAgeEducation.cbseClass3.maths.pattern;

import java.util.Random;

public class NumberPatternGenerator
{
    private static final Random RANDOM =
            new Random();

    // Suitable step values for Class 3
    private static final int[] STEP_VALUES =
            {
                    2,
                    5,
                    10
            };


    public static NumberPatternData generate()
    {
        // Random ADD or SUBTRACT
        NumberPatternType patternType =
                RANDOM.nextBoolean()
                        ? NumberPatternType.ADD
                        : NumberPatternType.SUBTRACT;


        // Random step
        int step =
                STEP_VALUES[
                        RANDOM.nextInt(
                                STEP_VALUES.length)];


        // Sequence length: 5 to 8 numbers
        int length =
                5 + RANDOM.nextInt(4);


        int startNumber;

        if (patternType == NumberPatternType.ADD)
        {
            startNumber =
                    generateStartForAddition(
                            step,
                            length);
        }
        else
        {
            startNumber =
                    generateStartForSubtraction(
                            step,
                            length);
        }


        // Generate complete sequence
        int[] numbers =
                new int[length];

        numbers[0] =
                startNumber;


        for (int i = 1;
             i < length;
             i++)
        {
            if (patternType == NumberPatternType.ADD)
            {
                numbers[i] =
                        numbers[i - 1]
                                + step;
            }
            else
            {
                numbers[i] =
                        numbers[i - 1]
                                - step;
            }
        }


        // Avoid hiding the first or last number initially.
        // This makes the pattern easier to identify.
        int missingIndex =
                1 + RANDOM.nextInt(
                        length - 2);


        return new NumberPatternData(
                patternType,
                startNumber,
                step,
                numbers,
                missingIndex);
    }


    private static int generateStartForAddition(int step, int length)
    {
        /*
         * Keep the final number <= 100.
         */

        int maximumStart = 100 - ((length - 1) * step);

        // Start from at least 1
        return 1 + RANDOM.nextInt(maximumStart);
    }


    private static int generateStartForSubtraction(
            int step,
            int length)
    {
        /*
         * The starting number must be large enough
         * so that the final number remains positive.
         */

        int minimumStart =
                ((length - 1) * step)
                        + 1;

        // Maximum starting value = 100
        return minimumStart
                + RANDOM.nextInt(
                101 - minimumStart);
    }
}
