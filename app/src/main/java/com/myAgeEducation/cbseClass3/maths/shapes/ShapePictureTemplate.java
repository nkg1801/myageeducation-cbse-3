package com.myAgeEducation.cbseClass3.maths.shapes;

public class ShapePictureTemplate
{
    public ShapePictureType type;

    public final String questionTemplate;

    public ShapePictureTemplate(
            ShapePictureType type,
            String questionTemplate)
    {
        this.type = type;
        this.questionTemplate = questionTemplate;
    }
}