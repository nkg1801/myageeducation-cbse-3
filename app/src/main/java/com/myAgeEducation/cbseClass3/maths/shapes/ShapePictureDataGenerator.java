package com.myAgeEducation.cbseClass3.maths.shapes;

import android.util.Log;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ShapePictureDataGenerator
{
    private static final Random RANDOM = new Random();
    private static final int MIN_SHAPES = 8;
    private static final int MAX_SHAPES = 15;

    public static ShapePictureData generate()
    {
        int totalShapes = RANDOM.nextInt(MAX_SHAPES - MIN_SHAPES + 1) + MIN_SHAPES;

        ShapeType[] values = ShapeType.values();

        ShapeType[] shapes = new ShapeType[totalShapes];

        for (int i = 0; i < totalShapes; i++)
        {
            shapes[i] = values[RANDOM.nextInt(values.length)];
        }

        return new ShapePictureData(shapes);
    }

    public static ShapePictureData generateWithOneMatchingPair()
    {
        ShapeType[] allShapes = ShapeType.values();

        List<ShapeType> shapeList =
                new ArrayList<>(Arrays.asList(allShapes));

        Collections.shuffle(shapeList);

        int pairCount = RANDOM.nextInt(3) + 2;   // 2 to 4

        List<ShapeType> result =
                new ArrayList<>();

        // First two shapes have identical count
        ShapeType first = shapeList.remove(0);
        ShapeType second = shapeList.remove(0);

        for (int i = 0; i < pairCount; i++)
        {
            result.add(first);
            result.add(second);
        }

        // Remaining shapes get unique counts
        int nextCount = 1;

        while (!shapeList.isEmpty())
        {
            while (nextCount == pairCount)
            {
                nextCount++;
            }

            ShapeType shape =
                    shapeList.remove(0);

            for (int i = 0; i < nextCount; i++)
            {
                result.add(shape);
            }

            nextCount++;
        }

        Collections.shuffle(result);

        return new ShapePictureData(
                result.toArray(new ShapeType[0]));
    }

   /* private static ShapePictureData createPicture(
            int[] counts)
    {
        List<ShapeType> availableShapes =
                new ArrayList<>(
                        Arrays.asList(
                                ShapeType.values()));

        Collections.shuffle(availableShapes);

        ShapeType[] shapes =
                new ShapeType[Arrays.stream(counts).sum()];

        int index = 0;

        for (int i = 0; i < counts.length; i++)
        {
            for (int j = 0; j < counts[i]; j++)
            {
                shapes[index++] =
                        availableShapes.get(i);
            }
        }

        List<ShapeType> list =
                Arrays.asList(shapes);

        Collections.shuffle(list);

        return new ShapePictureData(
                list.toArray(new ShapeType[0]));
    }*/

    private static ShapePictureData createPicture(int[] counts)
    {
        List<ShapeType> availableShapes =
                new ArrayList<>(Arrays.asList(ShapeType.values()));

        Collections.shuffle(availableShapes);

        List<ShapeType> pictureShapes =
                new ArrayList<>();

        // Randomly pair each count with a random shape
        for (int i = 0; i < counts.length; i++)
        {
            ShapeType shape = availableShapes.get(i);

            for (int j = 0; j < counts[i]; j++)
            {
                pictureShapes.add(shape);
            }
        }

        // Randomize the order in which shapes appear
        Collections.shuffle(pictureShapes);

        return new ShapePictureData(
                pictureShapes.toArray(new ShapeType[0]));
    }

    private static void shuffle(int[] array)
    {
        for (int i = array.length - 1; i > 0; i--)
        {
            int j = RANDOM.nextInt(i + 1);

            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    public static ShapePictureData generateForMostQuestion()
    {
        int shapeCount = RANDOM.nextBoolean() ? 3 : 4;

        int[] counts =
                generateSmallUniqueCounts(shapeCount);

        shuffle(counts);

        return createPicture(counts);
    }

    private static int[] generateSmallUniqueCounts(int shapeCount)
    {
        switch (shapeCount)
        {
            case 3:
                return new int[] { 5, 3, 2 };      // Total = 10

            case 4:
                return new int[] { 4, 3, 2, 1 };   // Total = 10

            default:
                throw new IllegalArgumentException(
                        "Unsupported shape count: " + shapeCount);
        }
    }

    public static ShapePictureData generateForLeastQuestion()
    {
        int shapeCount = RANDOM.nextBoolean() ? 3 : 4;
        int[] counts = generateSmallUniqueCounts(shapeCount);
        shuffle(counts);
        return createPicture(counts);
    }

    private static int[] generateCountQuestionCounts(int shapeCount)
    {
        int[] counts = new int[shapeCount];
        int remaining = 10;

        for (int i = 0; i < shapeCount; i++)
        {
            int shapesLeft = shapeCount - i;
            int max = remaining - (shapesLeft - 1);
            counts[i] = 1 + RANDOM.nextInt(max);
            remaining -= counts[i];
        }

        shuffle(counts);
        return counts;
    }

   /* public static ShapePictureData generateForSameCountQuestion()
    {
        int shapeCount = RANDOM.nextInt(4) + 5;

        int[] counts = generateUniqueCounts(shapeCount);

        int first = RANDOM.nextInt(shapeCount);

        int second;

        do
        {
            second = RANDOM.nextInt(shapeCount);
        }
        while (second == first);

        // Create exactly one matching pair
        counts[second] = counts[first];

        return createPicture(counts);
    }*/

    public static ShapePictureData generateForSameCountQuestion()
    {
        // 4 different shapes
        int[] counts = {4, 3, 2, 1};

        shuffle(counts);

        int first = RANDOM.nextInt(4);

        int second;

        do
        {
            second = RANDOM.nextInt(4);
        }
        while (second == first);

        counts[second] = counts[first];

        return createPicture(counts);
    }

    public static ShapePictureData generateForCountQuestion()
    {
        // Use 4 or 5 different shape types
        int shapeCount =
                RANDOM.nextBoolean() ? 4 : 5;

        int[] counts =
                generateCountQuestionCounts(shapeCount);

        return createPicture(counts);
    }

    /*private static int[] generateUniqueCounts(int shapeCount)
    {
        int[] counts = new int[shapeCount];

        int value = shapeCount + 2;

        for (int i = 0; i < shapeCount; i++)
        {
            counts[i] = value--;
        }

        return counts;
    }*/
}