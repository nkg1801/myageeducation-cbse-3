package com.myAgeEducation.cbseClass3.maths.shapes;

public class ShapeRepository
{
    public static final ShapeData[] SHAPES =
            {
                    // =============================
                    // 2D SHAPES
                    // =============================

                    new ShapeData(
                            "circle",
                            false,
                            0,
                            0,
                            0,
                            0,
                            0,
                            "coin",
                            "clock",
                            "wheel"),

                    new ShapeData(
                            "triangle",
                            false,
                            3,
                            3,
                            0,
                            0,
                            0,
                            "triangular road sign"),

                    new ShapeData(
                            "square",
                            false,
                            4,
                            4,
                            0,
                            0,
                            0,
                            "square tile",
                            "chessboard"),

                    new ShapeData(
                            "rectangle",
                            false,
                            4,
                            4,
                            0,
                            0,
                            0,
                            "postcard",
                            "door",
                            "blackboard"),

                    new ShapeData(
                            "pentagon",
                            false,
                            5,
                            5,
                            0,
                            0,
                            0),

                    new ShapeData(
                            "hexagon",
                            false,
                            6,
                            6,
                            0,
                            0,
                            0),

                    new ShapeData(
                            "octagon",
                            false,
                            8,
                            8,
                            0,
                            0,
                            0),


                    // =============================
                    // 3D SHAPES
                    // =============================

                    new ShapeData(
                            "cube",
                            true,
                            0,
                            8,
                            12,
                            6,
                            0,
                            "dice",
                            "ice cube"),

                    new ShapeData(
                            "cuboid",
                            true,
                            0,
                            8,
                            12,
                            6,
                            0,
                            "brick",
                            "matchbox",
                            "shoe box"),

                    new ShapeData(
                            "sphere",
                            true,
                            0,
                            0,
                            0,
                            0,
                            1,
                            "ball",
                            "globe"),

                    new ShapeData(
                            "cylinder",
                            true,
                            0,
                            0,
                            2,
                            2,
                            1,
                            "tin can",
                            "drum"),

                    new ShapeData(
                            "cone",
                            true,
                            0,
                            1,
                            1,
                            1,
                            1,
                            "birthday cap",
                            "ice-cream cone",
                            "traffic cone"),

                    // Square pyramid
                    new ShapeData(
                            "pyramid",
                            true,
                            0,
                            5,
                            8,
                            5,
                            0,
                            "pyramid")
            };


    private ShapeRepository()
    {
    }
}
