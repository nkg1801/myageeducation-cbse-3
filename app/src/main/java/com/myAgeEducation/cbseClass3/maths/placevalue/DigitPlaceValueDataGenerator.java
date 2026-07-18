package com.myAgeEducation.cbseClass3.maths.placevalue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DigitPlaceValueDataGenerator
{
    private static final Random RANDOM =
            new Random();

    private static final int MIN_VALUE = 10000;
    private static final int MAX_VALUE = 99999;


    private DigitPlaceValueDataGenerator()
    {
        // Prevent object creation
    }


    public static DigitPlaceValueQuestionData generate()
    {
        int number =
                MIN_VALUE
                        + RANDOM.nextInt(
                        MAX_VALUE - MIN_VALUE + 1);

        List<Integer> validPositions =
                new ArrayList<>();

        // Find positions containing non-zero digits
        for (int position = 0;
             position <= 4;
             position++)
        {
            int digit =
                    getDigitAtPosition(
                            number,
                            position);

            if (digit != 0)
            {
                validPositions.add(position);
            }
        }

        int position =
                validPositions.get(
                        RANDOM.nextInt(
                                validPositions.size()));

        int digit =
                getDigitAtPosition(
                        number,
                        position);

        String correctAnswer =
                getPlaceValueText(
                        digit,
                        position);

        return new DigitPlaceValueQuestionData(
                number,
                digit,
                position,
                correctAnswer);
    }


    private static int getDigitAtPosition(
            int number,
            int position)
    {
        int divisor =
                (int) Math.pow(
                        10,
                        position);

        return (number / divisor) % 10;
    }


    public static String getPlaceValueText(
            int digit,
            int position)
    {
        switch (position)
        {
            case 0:
                return digit + " ones";

            case 1:
                return digit + " tens";

            case 2:
                return digit + " hundred";

            case 3:
                return digit + " thousand";

            case 4:
                return digit + " ten thousand";

            default:
                throw new IllegalArgumentException(
                        "Invalid position: "
                                + position);
        }
    }
}