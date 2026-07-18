package com.myAgeEducation.cbseClass3.maths.divisions.facts;


public class DivisionPictureTemplate
{
    public final DivisionFactType type;

    public final String questionTemplate;

    public DivisionPictureTemplate(
            DivisionFactType type,
            String questionTemplate)
    {
        this.type = type;
        this.questionTemplate = questionTemplate;
    }
}