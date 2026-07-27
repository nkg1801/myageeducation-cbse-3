package com.myAgeEducation.cbseClass3.maths.shapes;

import com.myAgeEducation.cbseClass3.OptionUtils;
import com.myAgeEducation.cbsecommon.Question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class ShapeQuestionGenerator
{
    private static final Random RANDOM = new Random();

    private static final String[][] TRACE_EXAMPLES =
            {
                    {"postcard", "rectangle"},
                    {"coin", "circle"},
                    {"square tile", "square"},
                    {"triangular road sign", "triangle"}
            };

    private static final String[][] SHAPE_CONCEPT_QUESTIONS =
            {
                    {
                            "A flat surface of a solid shape is known as a ____.",
                            "face"
                    },
                    {
                            "Where two faces of a solid shape meet is known as an ____.",
                            "edge"
                    },
                    {
                            "A point where two or more edges meet is known as a ____.",
                            "vertex"
                    }
            };

    private static final String[] SHAPE_CONCEPT_OPTIONS =
            {
                    "face",
                    "edge",
                    "vertex",
                    "side"
            };

    public static Question generateQuestion()
    {
        ShapeQuestionData questionData = generate();
        Question question = new Question();
        question.setQuestion(questionData.questionText);

        /*question.setOption1(questionData.options[0]);
        question.setOption2(questionData.options[1]);
        question.setOption3(questionData.options[2]);
        question.setOption4(questionData.options[3]);*/

        OptionUtils.setQuestionOptions(question, questionData.options);

        question.setAnswer(questionData.correctAnswer);

        if (questionData.imageCode != null)
        {
            question.setImage(questionData.imageCode);
        }

        return question;
    }

    public static ShapeQuestionData generate()
    {
        ShapeData shape =
                ShapeRepository.SHAPES[
                        RANDOM.nextInt(
                                ShapeRepository.SHAPES.length)];

        ShapeQuestionType questionType =
                getRandomValidQuestionType(shape);

        // TRACE_OUTLINE selects its own object and shape
        if (questionType == ShapeQuestionType.TRACE_OUTLINE)
        {
            String[] traceExample =
                    TRACE_EXAMPLES[
                            RANDOM.nextInt(
                                    TRACE_EXAMPLES.length)];

            shape = getShapeByName(traceExample[1]);
        }

        ShapeQuestionData questionData = generateQuestionData(shape,questionType);
        questionData.options = generateOptions(questionData);

        return questionData;
    }

    private static ShapeData getShapeByName(
            String shapeName)
    {
        for (ShapeData shape : ShapeRepository.SHAPES)
        {
            if (shape.name.equalsIgnoreCase(shapeName))
            {
                return shape;
            }
        }

        throw new IllegalArgumentException(
                "Shape not found: " + shapeName);
    }

    private static ShapeData getRandomShapeWithCurvedFace()
    {
        List<ShapeData> shapes = new ArrayList<>();

        for (ShapeData shape : ShapeRepository.SHAPES)
        {
            if (shape.is3D && shape.hasCurvedFace())
            {
                shapes.add(shape);
            }
        }

        return shapes.get(RANDOM.nextInt(shapes.size()));
    }

    private static String[] generateOptions(ShapeQuestionData questionData)
    {
        switch (questionData.questionType)
        {
            // Numerical questions
            case NUMBER_OF_SIDES:
            case NUMBER_OF_CORNERS:
            case NUMBER_OF_EDGES:
            case NUMBER_OF_FACES:
            case NUMBER_OF_CURVED_FACES:
                return generateNumberOptions(Integer.parseInt(questionData.correctAnswer));

            // General shape-name questions
            case REAL_LIFE_EXAMPLE:
            case IDENTIFY_FROM_IMAGE:
            case TRACE_OUTLINE:
                return generateShapeNameOptions(questionData.shapeData,false);

            case IDENTIFY_2D_BY_SIDES:
                return generateOptionsBySides(questionData.shapeData);

            // Special property-based questions
            case HAS_CURVED_FACE:
                return generateCurvedFaceOptions(questionData.shapeData);

            case IDENTIFY_BY_EDGES:
                return generateOptionsByEdges(questionData.shapeData);

            case IDENTIFY_BY_CORNERS:
                return generateOptionsByCorners(questionData.shapeData);

            case IDENTIFY_BY_FACES:
                return generateOptionsByFaces(questionData.shapeData);

            // Add this
            case IDENTIFY_BY_DESCRIPTION:
                return generateOptionsByFaces(questionData.shapeData);

            case MAXIMUM_CORNERS:
                return generateMaximumCornersOptions(questionData);

            case SHAPE_CONCEPT:
            {
                List<String> options = new ArrayList<>();
                Collections.addAll(options,SHAPE_CONCEPT_OPTIONS);
                Collections.shuffle(options);
                return options.toArray(new String[0]);
            }

            default:
                throw new IllegalArgumentException("Unknown question type: " + questionData.questionType);
        }
    }

    private static String[] generateMaximumCornersOptions(ShapeQuestionData questionData)
    {
        List<ShapeData> candidates = new ArrayList<>();

        Collections.addAll(candidates, ShapeRepository.SHAPES);

        Collections.shuffle(candidates);

        // Try different groups until we find
        // four options with a unique maximum
        for (int attempt = 0; attempt < 100; attempt++)
        {
            Collections.shuffle(candidates);
            List<ShapeData> selected = new ArrayList<>(candidates.subList(0, 4));
            int maximumCorners = -1;
            int maximumCount = 0;

            ShapeData correctShape = null;

            for (ShapeData shape : selected)
            {
                if (shape.corners > maximumCorners)
                {
                    maximumCorners = shape.corners;
                    maximumCount = 1;
                    correctShape = shape;
                }
                else if (shape.corners == maximumCorners)
                {
                    maximumCount++;
                }
            }

            // Maximum must belong to exactly one shape
            if (maximumCount == 1)
            {
                List<String> options = new ArrayList<>();

                for (ShapeData shape : selected)
                {
                    options.add(shape.name);
                }

                questionData.correctAnswer = correctShape.name;

                // Keep shapeData consistent
                questionData.shapeData = correctShape;
                Collections.shuffle(options);
                return options.toArray(new String[0]);
            }
        }

        throw new IllegalStateException("Could not generate unique MAXIMUM_CORNERS options.");
    }

    private static String[] generateOptionsBySides(ShapeData correctShape)
    {
        List<ShapeData> candidates = new ArrayList<>();

        for (ShapeData shape : ShapeRepository.SHAPES)
        {
            if (!shape.is3D && !shape.name.equals(correctShape.name) && shape.sides != correctShape.sides)
            {
                candidates.add(shape);
            }
        }

        return buildShapeOptions(correctShape, candidates);
    }

    private static String[] generateOptionsByEdges(ShapeData correctShape)
    {
        List<ShapeData> candidates = new ArrayList<>();

        for (ShapeData shape : ShapeRepository.SHAPES)
        {
            if (shape.is3D && !shape.name.equals(correctShape.name) && shape.edges != correctShape.edges)
            {
                candidates.add(shape);
            }
        }

        return buildShapeOptions(correctShape, candidates);
    }

    private static String[] generateOptionsByFaces(ShapeData correctShape)
    {
        List<ShapeData> candidates = new ArrayList<>();

        for (ShapeData shape : ShapeRepository.SHAPES)
        {
            if (shape.is3D
                    && !shape.name.equals(correctShape.name)
                    && (shape.flatFaces != correctShape.flatFaces
                    || shape.curvedFaces != correctShape.curvedFaces))
            {
                candidates.add(shape);
            }
        }

        return buildShapeOptions(correctShape, candidates);
    }

    private static String[] generateOptionsByCorners(ShapeData correctShape)
    {
        List<ShapeData> candidates =
                new ArrayList<>();

        for (ShapeData shape : ShapeRepository.SHAPES)
        {
            if (shape.is3D
                    && !shape.name.equals(correctShape.name)
                    && shape.corners != correctShape.corners)
            {
                candidates.add(shape);
            }
        }

        return buildShapeOptions(correctShape, candidates);
    }

    private static String[] buildShapeOptions(ShapeData correctShape, List<ShapeData> candidates)
    {
        Collections.shuffle(candidates);

        List<String> options = new ArrayList<>();

        // Correct answer is guaranteed
        options.add(correctShape.name);

        for (ShapeData shape : candidates)
        {
            if (!options.contains(shape.name))
            {
                options.add(shape.name);
            }

            if (options.size() == 4)
            {
                break;
            }
        }

        if (options.size() < 4)
        {
            throw new IllegalStateException(
                    "Not enough valid distractors for shape: "
                            + correctShape.name);
        }

        Collections.shuffle(options);

        return options.toArray(new String[0]);
    }

    private static String[] generateNumberOptions(int correctAnswer)
    {
        Set<Integer> values = new LinkedHashSet<>();
        values.add(correctAnswer);

        int[] offsets =
                {
                        -2,
                        -1,
                        1,
                        2,
                        3
                };

        for (int offset : offsets)
        {
            int value = correctAnswer + offset;

            if (value >= 0)
            {
                values.add(value);
            }

            if (values.size() >= 4)
            {
                break;
            }
        }

        List<Integer> optionList = new ArrayList<>(values);
        Collections.shuffle(optionList);
        String[] options = new String[4];

        for (int i = 0; i < 4; i++)
        {
            options[i] = String.valueOf(optionList.get(i));
        }

        return options;
    }

    private static String[] generateShapeNameOptions(ShapeData correctShape, boolean only3D)
    {
        Set<String> values = new LinkedHashSet<>();
        values.add(correctShape.name);
        List<ShapeData> candidates = new ArrayList<>();

        for (ShapeData shape : ShapeRepository.SHAPES)
        {
            if (!only3D || shape.is3D)
            {
                candidates.add(shape);
            }
        }

        Collections.shuffle(candidates);

        for (ShapeData shape : candidates)
        {
            values.add(shape.name);

            if (values.size() == 4)
            {
                break;
            }
        }

        List<String> options = new ArrayList<>(values);
        Collections.shuffle(options);
        return options.toArray(new String[0]);
    }

    private static String[] generateCurvedFaceOptions(ShapeData correctShape)
    {
        List<String> options = new ArrayList<>();

        // Correct answer: cone, cylinder, or sphere
        options.add(correctShape.name);

        // Only 3D shapes without curved faces
        List<ShapeData> distractors = new ArrayList<>();

        for (ShapeData shape : ShapeRepository.SHAPES)
        {
            if (shape.is3D && !shape.hasCurvedFace())
            {
                distractors.add(shape);
            }
        }

        Collections.shuffle(distractors);

        // Add exactly 3 incorrect answers
        for (int i = 0; i < 3; i++)
        {
            options.add(distractors.get(i).name);
        }

        Collections.shuffle(options);
        return options.toArray(new String[0]);
    }

    private static ShapeQuestionType getRandomValidQuestionType(ShapeData shape)
    {
        List<ShapeQuestionType> validTypes = new ArrayList<>();

        // Valid for all shapes
        /*validTypes.add(
                ShapeQuestionType.REAL_LIFE_EXAMPLE);*/

        if (shape.realLifeExamples != null && shape.realLifeExamples.length > 0)
        {
            validTypes.add(ShapeQuestionType.REAL_LIFE_EXAMPLE);
        }

        validTypes.add(ShapeQuestionType.IDENTIFY_FROM_IMAGE);

        // TRACE_OUTLINE chooses its own object/shape
        /*validTypes.add(
                ShapeQuestionType.TRACE_OUTLINE);*/

        if (hasTraceExample(shape))
        {
            validTypes.add(ShapeQuestionType.TRACE_OUTLINE);
        }

        validTypes.add(ShapeQuestionType.MAXIMUM_CORNERS);
        validTypes.add(ShapeQuestionType.SHAPE_CONCEPT);
        validTypes.add(ShapeQuestionType.MAXIMUM_CORNERS);


        if (shape.is3D)
        {
            validTypes.add(ShapeQuestionType.NUMBER_OF_EDGES);
            validTypes.add(ShapeQuestionType.NUMBER_OF_FACES);
            validTypes.add(ShapeQuestionType.NUMBER_OF_CURVED_FACES);
            validTypes.add(ShapeQuestionType.NUMBER_OF_CORNERS);

            // Only select this if the chosen shape
            // actually has a curved face
            if (shape.hasCurvedFace())
            {
                validTypes.add(ShapeQuestionType.HAS_CURVED_FACE);
            }

            // Property-based identification
            validTypes.add(ShapeQuestionType.IDENTIFY_BY_EDGES);
            validTypes.add(ShapeQuestionType.IDENTIFY_BY_FACES);
            validTypes.add(ShapeQuestionType.IDENTIFY_BY_CORNERS);

            if (hasUniqueFaceCombination(shape))
            {
                validTypes.add(ShapeQuestionType.IDENTIFY_BY_DESCRIPTION);
            }
        }
        else
        {
            validTypes.add(ShapeQuestionType.NUMBER_OF_SIDES);
            validTypes.add(ShapeQuestionType.NUMBER_OF_CORNERS);

            // Circle has 0 sides, so exclude it
            if (shape.sides > 0 && shape.sides != 4)
            {
                validTypes.add(ShapeQuestionType.IDENTIFY_2D_BY_SIDES);
            }
        }

        return validTypes.get(RANDOM.nextInt(validTypes.size()));
    }

    private static boolean hasUniqueFaceCombination(ShapeData targetShape)
    {
        int matches = 0;

        for (ShapeData shape : ShapeRepository.SHAPES)
        {
            if (shape.is3D && shape.flatFaces == targetShape.flatFaces && shape.curvedFaces == targetShape.curvedFaces)
            {
                matches++;
            }
        }

        return matches == 1;
    }

    private static boolean hasTraceExample(ShapeData shape)
    {
        for (String[] traceExample : TRACE_EXAMPLES)
        {
            if (traceExample[1].equalsIgnoreCase(shape.name))
            {
                return true;
            }
        }

        return false;
    }

    private static ShapeQuestionData generateQuestionData(ShapeData shape,ShapeQuestionType type)
    {
        String questionText;
        String correctAnswer;

        switch (type)
        {
            case NUMBER_OF_SIDES:
            {
                questionText = "How many sides does a " + shape.name + " have?";
                correctAnswer = String.valueOf(shape.sides);
                break;
            }

            case NUMBER_OF_CORNERS:
            {
                questionText = "How many corners does a " + shape.name + " have?";
                correctAnswer = String.valueOf(shape.corners);
                break;
            }

            case NUMBER_OF_EDGES:
            {
                questionText = "How many edges does a " + shape.name + " have?";
                correctAnswer = String.valueOf(shape.edges);
                break;
            }

            case NUMBER_OF_FACES:
            {
                questionText = "How many faces does a " + shape.name + " have?";
                correctAnswer = String.valueOf(shape.getTotalFaces());
                break;
            }

            case NUMBER_OF_CURVED_FACES:
            {
                questionText = "How many curved faces does a " + shape.name + " have?";
                correctAnswer = String.valueOf(shape.curvedFaces);
                break;
            }

            case REAL_LIFE_EXAMPLE:
            {
                if (shape.realLifeExamples == null || shape.realLifeExamples.length == 0)
                {
                    throw new IllegalStateException("No real-life examples defined for shape: " + shape.name);
                }

                String example = shape.realLifeExamples[RANDOM.nextInt(shape.realLifeExamples.length)];
                questionText = "A " + example + " is an example of a _____.";
                correctAnswer = shape.name;
                break;
            }

            case IDENTIFY_FROM_IMAGE:
            {
                questionText = "What shape is shown in the picture?";
                correctAnswer = shape.name;
                break;
            }

            case HAS_CURVED_FACE:
            {
                questionText = "Which of the following shapes has a curved face?";
                correctAnswer = shape.name;
                break;
            }

            /*case TRACE_OUTLINE:
            {
                List<String> matchingObjects =
                        new ArrayList<>();

                for (String[] traceExample : TRACE_EXAMPLES)
                {
                    if (traceExample[1].equalsIgnoreCase(
                            shape.name))
                    {
                        matchingObjects.add(
                                traceExample[0]);
                    }
                }

                String objectName =
                        matchingObjects.get(
                                RANDOM.nextInt(
                                        matchingObjects.size()));

                questionText =
                        "What shape will you get if you trace the outline of a "
                                + objectName
                                + "?";

                correctAnswer =
                        shape.name;

                break;
            }*/

            case TRACE_OUTLINE:
            {
                List<String[]> validExamples =
                        new ArrayList<>();

                for (String[] traceExample : TRACE_EXAMPLES)
                {
                    if (traceExample[1].equalsIgnoreCase(shape.name))
                    {
                        validExamples.add(traceExample);
                    }
                }

                if (validExamples.isEmpty())
                {
                    throw new IllegalStateException(
                            "No TRACE_EXAMPLES found for shape: "
                                    + shape.name);
                }

                String[] selectedExample =
                        validExamples.get(
                                RANDOM.nextInt(validExamples.size()));

                String objectName =
                        selectedExample[0];

                questionText =
                        "What shape will you get if you trace the outline of a "
                                + objectName
                                + "?";

                correctAnswer =
                        shape.name;

                break;
            }

            case IDENTIFY_BY_EDGES:
            {
                questionText =
                        "Which of the following shapes has "
                                + shape.edges
                                + " edges?";

                correctAnswer =
                        shape.name;

                break;
            }

            case IDENTIFY_BY_FACES:
            {
                questionText =
                        "Which of the following shapes has "
                                + numberToWord(shape.curvedFaces)
                                + " curved "
                                + faceWord(shape.curvedFaces)
                                + " and "
                                + numberToWord(shape.flatFaces)
                                + " flat "
                                + faceWord(shape.flatFaces)
                                + "?";

                correctAnswer =
                        shape.name;

                break;
            }

            case IDENTIFY_2D_BY_SIDES:
            {
                questionText =
                        "A shape with "
                                + numberToWord(shape.sides)
                                + " sides is known as a _____.";

                correctAnswer =
                        shape.name;

                break;
            }

            case IDENTIFY_BY_CORNERS:
            {
                questionText =
                        "Which of the following shapes has "
                                + numberToWord(shape.corners)
                                + " "
                                + cornerWord(shape.corners)
                                + "?";

                correctAnswer =
                        shape.name;

                break;
            }

            case IDENTIFY_BY_DESCRIPTION:
            {
                questionText =
                        "I have "
                                + numberToWord(shape.curvedFaces)
                                + " curved "
                                + faceWord(shape.curvedFaces)
                                + " and "
                                + numberToWord(shape.flatFaces)
                                + " flat "
                                + faceWord(shape.flatFaces)
                                + ". I am a _____.";

                correctAnswer =
                        shape.name;

                break;
            }

            case MAXIMUM_CORNERS:
            {
                questionText =
                        "Which of the following shapes has the maximum number of corners?";

                correctAnswer =
                        shape.name;

                break;
            }

            case SHAPE_CONCEPT:
            {
                String[] concept =
                        SHAPE_CONCEPT_QUESTIONS[
                                RANDOM.nextInt(
                                        SHAPE_CONCEPT_QUESTIONS.length)];

                questionText =
                        concept[0];

                correctAnswer =
                        concept[1];

                break;
            }

            default:
                throw new IllegalArgumentException("Unknown question type: " + type);
        }

        ShapeQuestionData questionData = new ShapeQuestionData(shape, type, questionText, correctAnswer);

        if (type == ShapeQuestionType.IDENTIFY_FROM_IMAGE)
        {
            questionData.imageCode = "SHAPE_" + shape.name.toUpperCase();
        }

        return questionData;
    }

    /*private static String getRandomRealLifeExample(ShapeData shape)
    {
        return shape.realLifeExamples[RANDOM.nextInt(shape.realLifeExamples.length)];
    }*/

    private static String faceWord(int count)
    {
        return count == 1 ? "face" : "faces";
    }

    private static String cornerWord(int count)
    {
        return count == 1
                ? "corner"
                : "corners";
    }


    private static String numberToWord(
            int number)
    {
        switch (number)
        {
            case 0:
                return "no";

            case 1:
                return "one";

            case 2:
                return "two";

            case 3:
                return "three";

            case 4:
                return "four";

            case 5:
                return "five";

            case 6:
                return "six";

            case 8:
                return "eight";

            case 12:
                return "twelve";

            default:
                return String.valueOf(number);
        }
    }


}