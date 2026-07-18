package com.myAgeEducation.cbseClass3.maths.shapes;

public class ShapeData
{
    public String name;
    public boolean is3D;

    public int sides;
    public int corners;

    public int edges;
    public int flatFaces;
    public int curvedFaces;

    public String[] realLifeExamples;


    public ShapeData(
            String name,
            boolean is3D,
            int sides,
            int corners,
            int edges,
            int flatFaces,
            int curvedFaces,
            String... realLifeExamples)
    {
        this.name = name;
        this.is3D = is3D;
        this.sides = sides;
        this.corners = corners;
        this.edges = edges;
        this.flatFaces = flatFaces;
        this.curvedFaces = curvedFaces;
        this.realLifeExamples = realLifeExamples;
    }


    public int getTotalFaces()
    {
        return flatFaces + curvedFaces;
    }


    public boolean hasCurvedFace()
    {
        return curvedFaces > 0;
    }
}