package com.myAgeEducation.cbseClass3.maths.shapes;

public class ShapePictureTemplates
{
    public static final ShapePictureTemplate[] COUNT_SHAPE =
            {
                    new ShapePictureTemplate(
                            ShapePictureType.COUNT_SHAPE,
                            "How many %ss are there in the picture?"),

                    new ShapePictureTemplate(
                            ShapePictureType.COUNT_SHAPE,
                            "Count the number of %ss."),

                    new ShapePictureTemplate(
                            ShapePictureType.COUNT_SHAPE,
                            "How many %s can you see?")
            };

    public static final ShapePictureTemplate[] IDENTIFY_MOST =
            {
                    new ShapePictureTemplate(
                            ShapePictureType.IDENTIFY_MOST,
                            "Which shape appears the most?"),

                    new ShapePictureTemplate(
                            ShapePictureType.IDENTIFY_MOST,
                            "Which shape is seen the maximum number of times?")
            };

    public static final ShapePictureTemplate[] IDENTIFY_LEAST =
            {
                    new ShapePictureTemplate(
                            ShapePictureType.IDENTIFY_LEAST,
                            "Which shape appears the least?"),

                    new ShapePictureTemplate(
                            ShapePictureType.IDENTIFY_LEAST,
                            "Which shape is seen the minimum number of times?")
            };

    public static final ShapePictureTemplate[] SAME_COUNT =
            {
                    new ShapePictureTemplate(
                            ShapePictureType.SAME_COUNT,
                            "Find the shape that appears the same number of times as the %s."),

                    /*new ShapePictureTemplate(
                            ShapePictureType.SAME_COUNT,
                            "Find the two shapes having the same count.")*/
            };
}