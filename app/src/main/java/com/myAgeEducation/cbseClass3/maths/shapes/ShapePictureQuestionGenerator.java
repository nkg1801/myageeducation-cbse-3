package com.myAgeEducation.cbseClass3.maths.shapes;

import android.util.Log;

import com.myAgeEducation.cbseClass3.maths.utils.OptionUtil;
import com.myAgeEducation.cbsecommon.Question;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class ShapePictureQuestionGenerator
{
    private static final Random RANDOM = new Random();
    private ShapePictureQuestionGenerator()
    {
    }

    public static Question generateQuestion()
    {

        ShapePictureQuestionData data = ShapePictureQuestionDataGenerator.generate();
        String[] options = generateOptions(data);
        Question question = new Question();
        question.setQuestion(data.question);
        question.setImage(data.imageCode);
        question.setOption1(options[0]);
        question.setOption2(options[1]);
        if(options.length > 2) {
            question.setOption3(options[2]);
        }
        if(options.length > 3) {
            question.setOption4(options[3]);
        }

        question.setAnswer(data.getCorrectAnswer());
        Log.d("NKG", "Question: " + question.getQuestion());
        Log.d("NKG", "Question Answer = " + question.getAnswer());

        Log.d("NKG:", "Answer = " + data.targetShapes[0]);

        for (ShapeType shape : ShapeType.values())
        {
            Log.d("NKG:", shape + " = " + data.pictureData.getCount(shape));
        }

        return question;
    }

    private static String[] generateOptions(
            ShapePictureQuestionData data)
    {
        switch (data.template.type)
        {
            case COUNT_SHAPE:
                return OptionUtil.createNearbyOptions(data.answer);

            case IDENTIFY_MOST:
            case IDENTIFY_LEAST:
            case SAME_COUNT:
                return createShapeOptions(data);

            default:
                throw new IllegalArgumentException();
        }
    }

    private static String[] createShapeOptions(
            ShapePictureQuestionData data)
    {
        Set<String> options = new LinkedHashSet<>();

        // Correct answer
        options.add(getDisplayName(data.targetShapes[0]));

        List<ShapeType> shapes = new ArrayList<>();

        // Only include shapes visible in the picture
        for (ShapeType shape : ShapeType.values())
        {
            if (shape != data.targetShapes[0]
                    && data.pictureData.getCount(shape) > 0)
            {
                shapes.add(shape);
            }
        }

        Collections.shuffle(shapes);

        for (ShapeType shape : shapes)
        {
            options.add(getDisplayName(shape));

            if (options.size() == 4)
            {
                break;
            }
        }

        List<String> list = new ArrayList<>(options);
        Collections.shuffle(list);

        return list.toArray(new String[0]);
    }

    private static String getDisplayName(
            ShapeType shape)
    {
        return shape.name()
                .toLowerCase()
                .replace('_', ' ');
    }
}