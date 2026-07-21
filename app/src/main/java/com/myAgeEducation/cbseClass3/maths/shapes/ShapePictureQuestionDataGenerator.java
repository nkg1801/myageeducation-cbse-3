package com.myAgeEducation.cbseClass3.maths.shapes;

import android.util.Log;

import com.myAgeEducation.cbseClass3.maths.utils.ImageCodeBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ShapePictureQuestionDataGenerator
{
    private static final Random RANDOM =
            new Random();

    public static ShapePictureQuestionData generate()
    {
        switch(RANDOM.nextInt(4))
        {
            case 0:
                return generateCountQuestion();

            case 1:
                return generateMostQuestion();

            case 2:
                return generateLeastQuestion();

            default:
                return generateSameCountQuestion();
                //return generateCountQuestion();
        }
    }

    private static ShapePictureQuestionData generateCountQuestion()
    {
        ShapePictureTemplate template =
                ShapePictureTemplates.COUNT_SHAPE[
                        RANDOM.nextInt(
                                ShapePictureTemplates.COUNT_SHAPE.length)];

        /*ShapePictureData pictureData = ShapePictureDataGenerator.generate();*/
        //ShapePictureData pictureData;// = ShapePictureDataGenerator.generate();

        //template.type = ShapePictureType.IDENTIFY_LEAST; // todo: for testing only
        ShapePictureData pictureData =
                ShapePictureDataGenerator.generateForCountQuestion();

        ShapeType targetShape =
                ShapeType.values()[
                        RANDOM.nextInt(
                                ShapeType.values().length)];

        int answer =
                pictureData.getCount(targetShape);

        String question =
                String.format(
                        template.questionTemplate,
                        getDisplayName(targetShape));

        String imageCode =
                createImageCode(pictureData);

        return new ShapePictureQuestionData(
                template,
                pictureData,
                question,
                imageCode,
                answer,
                new ShapeType[]
                        {
                                targetShape
                        });
    }

    private static ShapePictureQuestionData generateMostQuestion()
    {
        ShapePictureData pictureData =
                ShapePictureDataGenerator.generateForMostQuestion();

        ShapePictureTemplate template =
                ShapePictureTemplates.IDENTIFY_MOST[
                        RANDOM.nextInt(
                                ShapePictureTemplates.IDENTIFY_MOST.length)];

        ShapeType answerShape =
                getMostFrequentShape(pictureData);

        String question =
                template.questionTemplate;

        String imageCode =
                createImageCode(pictureData);

        return new ShapePictureQuestionData(
                template,
                pictureData,
                question,
                imageCode,
                0,
                new ShapeType[]
                        {
                                answerShape
                        });
    }

    private static ShapeType[] getSameCountShapes(
            ShapePictureData picture)
    {
        for (ShapeType first : ShapeType.values())
        {
            int count1 =
                    picture.getCount(first);

            if (count1 == 0)
            {
                continue;
            }

            for (ShapeType second : ShapeType.values())
            {
                if (first == second)
                {
                    continue;
                }

                int count2 =
                        picture.getCount(second);

                if (count1 == count2)
                {
                    return new ShapeType[]
                            {
                                    first,
                                    second
                            };
                }
            }
        }

        return null;
    }

    private static ShapePictureQuestionData generateSameCountQuestion()
    {
        ShapePictureData picture;

        ShapeType[] pair;

        do
        {
            picture =
                    ShapePictureDataGenerator.generateForSameCountQuestion();

            pair =
                    getSameCountShapes(picture);

        } while (pair == null);

        // Randomly choose one of the pair as the reference
        ShapeType referenceShape =
                pair[RANDOM.nextInt(2)];

        ShapeType answerShape =
                (referenceShape == pair[0])
                        ? pair[1]
                        : pair[0];

        ShapePictureTemplate template =
                ShapePictureTemplates.SAME_COUNT[
                        RANDOM.nextInt(
                                ShapePictureTemplates.SAME_COUNT.length)];

        String question =
                String.format(
                        template.questionTemplate,
                        getDisplayName(referenceShape));

        return new ShapePictureQuestionData(
                template,
                picture,
                question,
                createImageCode(picture),
                0,
                new ShapeType[]
                        {
                                answerShape
                        });
    }


    private static ShapeType getMostFrequentShape(
            ShapePictureData pictureData)
    {
        return getExtremeShape(
                pictureData,
                true);
    }

    private static ShapeType getLeastFrequentShape(ShapePictureData pictureData)
    {
        return getExtremeShape(
                pictureData,
                false);
    }

    private static ShapeType getExtremeShape(ShapePictureData pictureData,boolean most)
    {
        ShapeType answer = null;

        int extreme =
                most ? -1 : Integer.MAX_VALUE;

        for (ShapeType shape : ShapeType.values())
        {
            int count =
                    pictureData.getCount(shape);

            if (count == 0)
            {
                continue;
            }

            if (most)
            {
                if (count > extreme)
                {
                    extreme = count;
                    answer = shape;
                }
            }
            else
            {
                if (count < extreme)
                {
                    extreme = count;
                    answer = shape;
                }
            }
        }

        return answer;
    }

    private static ShapePictureQuestionData generateLeastQuestion()
    {
        ShapePictureData pictureData =
                ShapePictureDataGenerator.generateForLeastQuestion();

        ShapePictureTemplate template =
                ShapePictureTemplates.IDENTIFY_LEAST[
                        RANDOM.nextInt(
                                ShapePictureTemplates.IDENTIFY_LEAST.length)];

        ShapeType answerShape =
                getLeastFrequentShape(pictureData);

        String question =
                template.questionTemplate;

        String imageCode =
                createImageCode(pictureData);

        return new ShapePictureQuestionData(
                template,
                pictureData,
                question,
                imageCode,
                0,
                new ShapeType[]
                        {
                                answerShape
                        });
    }

    private static String getDisplayName(
            ShapeType shape)
    {
        return shape.name()
                .toLowerCase()
                .replace('_', ' ');
    }

    private static String createImageCode(
            ShapePictureData pictureData)
    {
        ImageCodeBuilder builder = new ImageCodeBuilder("SHP");

        for (int i = 0; i < pictureData.getShapeCount(); i++)
        {
            builder.add(
                    "S" + i,
                    pictureData.getShape(i).name());
        }

        return builder.build();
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
}