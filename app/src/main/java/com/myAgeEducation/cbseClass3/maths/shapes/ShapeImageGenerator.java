package com.myAgeEducation.cbseClass3.maths.shapes;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

import com.myAgeEducation.cbseClass3.maths.utils.ColorUtils;

import java.util.Random;

public class ShapeImageGenerator {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 650;

    private static final Random RANDOM = new Random();

    private static final float MIN_SCALE = 1.6f;
    private static final float MAX_SCALE = 2.2f;

    public static Bitmap generate(String imageCode) {
        String[] parts = imageCode.split("_");

        if (parts.length != 2 || !parts[0].equals("SHAPE")) {
            throw new IllegalArgumentException("Invalid shape image code: " + imageCode);
        }

        String shapeCode = parts[1];
        Bitmap bitmap = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(Color.WHITE);
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        int color = ColorUtils.getRandomColorForWhiteBackground();
        //paint.setColor(Color.rgb(110, 75, 180));
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL);

        float centerX = WIDTH / 2f;
        float centerY = HEIGHT / 2f;

        //float scaleFactor = 2.0f;

        float scaleFactor = MIN_SCALE + RANDOM.nextFloat() * (MAX_SCALE - MIN_SCALE);

        canvas.save();
        canvas.scale(scaleFactor, scaleFactor, centerX, centerY);

        switch (shapeCode)
        {
            case "CIRCLE":
                drawCircle(canvas, centerX, centerY, paint);
                break;

            case "TRIANGLE":
                drawTriangle(canvas, centerX, centerY, paint);
                break;

            case "SQUARE":
                drawSquare(canvas, centerX, centerY, paint);
                break;

            case "RECTANGLE":
                drawRectangle(canvas, centerX, centerY, paint);
                break;

            case "CUBE":
                drawCube(canvas, centerX, centerY, paint);
                break;

            case "CUBOID":
                drawCuboid(canvas, centerX, centerY, paint);
                break;

            case "SPHERE":
                drawSphere(canvas, centerX, centerY, paint);
                break;

            case "CYLINDER":
                drawCylinder(canvas, centerX, centerY, paint);
                break;

            case "CONE":
                drawCone(canvas, centerX, centerY, paint);
                break;

            case "PYRAMID":
                drawPyramid(canvas, centerX, centerY, paint);
                break;

            case "PENTAGON":
                drawRegularPolygon(canvas, centerX, centerY, 5, 100, paint);
                break;

            case "HEXAGON":
                drawRegularPolygon(canvas, centerX, centerY, 6, 100, paint);
                break;

            case "OCTAGON":
                drawRegularPolygon(canvas, centerX, centerY, 8, 100, paint);
                break;

            default:
                throw new IllegalArgumentException("Unknown shape: " + shapeCode);
        }

        canvas.restore();

        return bitmap;
    }

    private static void drawCircle(Canvas canvas, float x, float y, Paint paint)
    {
        canvas.drawCircle(x, y, 100, paint);
    }

    private static void drawSquare(Canvas canvas, float x, float y, Paint paint)
    {
        float size = 190;
        canvas.drawRect(x - size / 2, y - size / 2, x + size / 2, y + size / 2, paint);
    }

    private static void drawRectangle(Canvas canvas, float x, float y, Paint paint)
    {
        canvas.drawRect(x - 130, y - 80, x + 130, y + 80, paint);
    }

    private static void drawTriangle(Canvas canvas, float x, float y, Paint paint)
    {
        Path path = new Path();
        path.moveTo(x,y - 110);
        path.lineTo(x - 120,y + 100);
        path.lineTo(x + 120,y + 100);
        path.close();
        canvas.drawPath(path,paint);
    }

    private static Paint createOutlinePaint()
    {
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        int outlineColor = ColorUtils.getRandomColorForWhiteBackground();
        //paint.setColor(Color.rgb(90, 60, 160));
        paint.setColor(outlineColor);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(8);
        paint.setStrokeJoin(Paint.Join.ROUND);
        return paint;
    }

    private static void drawCube(Canvas canvas, float x, float y, Paint unusedPaint)
    {
        Paint paint = createOutlinePaint();

        float size = 150;
        float offset = 55;

        RectF front = new RectF(x - size / 2, y - size / 2, x + size / 2, y + size / 2);
        RectF back = new RectF(front.left + offset, front.top - offset, front.right + offset, front.bottom - offset);

        canvas.drawRect(front, paint);
        canvas.drawRect(back, paint);

        canvas.drawLine(front.left, front.top, back.left, back.top, paint);
        canvas.drawLine(front.right, front.top, back.right, back.top, paint);
        canvas.drawLine(front.left, front.bottom, back.left, back.bottom, paint);
        canvas.drawLine(front.right, front.bottom, back.right, back.bottom, paint);
    }

    private static void drawCuboid(Canvas canvas, float x, float y, Paint unusedPaint)
    {
        Paint paint = createOutlinePaint();

        float width = 230;
        float height = 130;
        float offset = 55;

        RectF front = new RectF(x - width / 2, y - height / 2, x + width / 2, y + height / 2);
        RectF back = new RectF(front.left + offset, front.top - offset, front.right + offset,front.bottom - offset);
        canvas.drawRect(front, paint);
        canvas.drawRect(back, paint);
        canvas.drawLine(front.left, front.top, back.left, back.top, paint);
        canvas.drawLine(front.right, front.top, back.right, back.top, paint);
        canvas.drawLine(front.left, front.bottom, back.left, back.bottom, paint);
        canvas.drawLine(front.right, front.bottom, back.right, back.bottom, paint);
    }

    private static void drawSphere(Canvas canvas, float x, float y, Paint unusedPaint)
    {
        Paint paint = createOutlinePaint();
        canvas.drawCircle(x, y, 110, paint);
        RectF oval = new RectF(x - 110,y - 40, x + 110, y + 40);
        canvas.drawOval(oval,paint);
    }

    private static void drawCylinder(Canvas canvas, float x, float y, Paint unusedPaint)
    {
        Paint paint = createOutlinePaint();
        float width = 190;
        float height = 220;
        float ovalHeight = 55;

        RectF top = new RectF(x - width / 2, y - height / 2, x + width / 2, y - height / 2 + ovalHeight);

        RectF bottom = new RectF(x - width / 2,
                        y + height / 2 - ovalHeight,
                        x + width / 2,
                        y + height / 2);

        canvas.drawOval(top, paint);
        canvas.drawOval(bottom, paint);
        canvas.drawLine(x - width / 2, top.centerY(), x - width / 2, bottom.centerY(), paint);
        canvas.drawLine(x + width / 2, top.centerY(), x + width / 2, bottom.centerY(), paint);
    }

    private static void drawCone(Canvas canvas, float x, float y, Paint unusedPaint)
    {
        Paint paint = createOutlinePaint();
        float topY = y - 120;
        float bottomY = y + 100;
        float radius = 105;

        canvas.drawLine(x, topY, x - radius, bottomY, paint);
        canvas.drawLine(x, topY, x + radius, bottomY, paint);
        RectF base = new RectF(x - radius, bottomY - 30, x + radius, bottomY + 30);
        canvas.drawOval(base, paint);
    }

    private static void drawPyramid(Canvas canvas, float x, float y, Paint unusedPaint)
    {
        Paint paint = createOutlinePaint();

        // Top point
        float apexX = x;
        float apexY = y - 130;

        // Diamond-shaped base
        float leftX = x - 120;
        float leftY = y + 70;

        float frontX = x;
        float frontY = y + 125;

        float rightX = x + 120;
        float rightY = y + 70;

        float backX = x;
        float backY = y + 25;

        // Base
        canvas.drawLine(leftX, leftY, frontX, frontY, paint);
        canvas.drawLine(frontX, frontY, rightX, rightY, paint);
        canvas.drawLine(rightX, rightY,backX, backY, paint);
        canvas.drawLine(backX, backY, leftX, leftY, paint);

        // Apex to base corners
        canvas.drawLine(apexX, apexY, leftX, leftY, paint);
        canvas.drawLine(apexX, apexY, frontX, frontY, paint);
        canvas.drawLine(apexX, apexY, rightX, rightY, paint);
        canvas.drawLine(apexX, apexY, backX, backY, paint);
    }

    private static void drawRegularPolygon(Canvas canvas, float centerX, float centerY, int numberOfSides, float radius, Paint paint)
    {
        Path path = new Path();

        // Start from the top
        double startAngle = -Math.PI / 2;

        for (int i = 0; i < numberOfSides; i++)
        {
            double angle = startAngle + (2 * Math.PI * i / numberOfSides);
            float x = centerX + (float) (radius * Math.cos(angle));
            float y = centerY + (float) ( radius * Math.sin(angle));

            if (i == 0)
            {
                path.moveTo(x, y);
            }
            else
            {
                path.lineTo(x, y);
            }
        }

        path.close();

        canvas.drawPath(path,paint);
    }
}
