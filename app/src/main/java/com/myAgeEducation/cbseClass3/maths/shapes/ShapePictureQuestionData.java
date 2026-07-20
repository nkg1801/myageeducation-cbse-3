package com.myAgeEducation.cbseClass3.maths.shapes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ShapePictureQuestionData
{
    public final ShapePictureTemplate template;

    public final ShapePictureData pictureData;

    public final String question;

    public final String imageCode;

    public final int answer;

    //public final ShapeType targetShape;

    public ShapeType[] targetShapes;

    public ShapePictureQuestionData(
            ShapePictureTemplate template,
            ShapePictureData pictureData,
            String question,
            String imageCode,
            int answer,
            ShapeType[] targetShapes)
    {
        this.template = template;
        this.pictureData = pictureData;
        this.question = question;
        this.imageCode = imageCode;
        this.answer = answer;
        this.targetShapes = targetShapes;
    }

    public String getCorrectAnswer()
    {
        switch (template.type)
        {
            case COUNT_SHAPE:
                return String.valueOf(answer);

            case IDENTIFY_MOST:
            case IDENTIFY_LEAST:
            case SAME_COUNT:
                return targetShapes[0]
                        .name()
                        .toLowerCase()
                        .replace('_', ' ');

            default:
                throw new IllegalArgumentException(
                        "Unsupported type: " + template.type);
        }
    }
}