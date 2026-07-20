package com.myAgeEducation.cbseClass3.maths.shapes;

public class ShapePictureData
{
    public ShapeType[] shapes;

    public ShapePictureData(
            ShapeType[] shapes)
    {
        this.shapes = shapes;
    }

    public int getShapeCount()
    {
        return shapes.length;
    }

    public ShapeType getShape(
            int index)
    {
        return shapes[index];
    }

    public int getCount(
            ShapeType shape)
    {
        int count = 0;

        for (ShapeType current : shapes)
        {
            if (current == shape)
            {
                count++;
            }
        }

        return count;
    }
}