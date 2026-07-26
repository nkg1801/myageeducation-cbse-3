package com.myAgeEducation.cbseClass3.maths.shapes;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Path;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.myAgeEducation.cbseClass3.maths.utils.ImageCodeParser;


public class ShapePictureImageGenerator
{
    private static final int WIDTH = 1000;
    private static final int HEIGHT = 1000;

    private static final int SHAPE_SIZE = 80;
    private static final int GAP = 40;

    public static Bitmap generate(String imageCode)
    {
        Bitmap bitmap = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(Color.WHITE);

        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4);
        paint.setColor(Color.BLACK);

        Map<String, String> values = ImageCodeParser.parse(imageCode);

        List<ShapeType> shapes = new ArrayList<>();

        int index = 0;

        while (values.containsKey("S" + index))
        {
            shapes.add(ShapeType.valueOf(values.get("S" + index)));
            index++;
        }

        Log.d("NKG-SHAPE-COUNT", shapes.size() + "");

        int x = 60;
        int y = 80;

        for (ShapeType shape : shapes)
        {
            drawShape(canvas, paint, shape, x, y);
            x += SHAPE_SIZE + GAP;
            if (x > WIDTH - SHAPE_SIZE)
            {
                x = 60;
                y += SHAPE_SIZE + GAP;
            }
        }

        return bitmap;
    }

    private static void drawShape(Canvas canvas, Paint paint, ShapeType shape, int x, int y)
    {
        switch (shape)
        {
            case CIRCLE:
                float r1 = SHAPE_SIZE / 2f - paint.getStrokeWidth() / 2f;

                canvas.drawCircle(
                        x + SHAPE_SIZE / 2f,
                        y + SHAPE_SIZE / 2f,
                        r1,
                        paint);
                //canvas.drawCircle(x + SHAPE_SIZE / 2f, y + SHAPE_SIZE / 2f, SHAPE_SIZE / 2f, paint);
                break;

            case SQUARE:
                float inset = paint.getStrokeWidth() / 2f;

                canvas.drawRect(
                        x + inset,
                        y + inset,
                        x + SHAPE_SIZE - inset,
                        y + SHAPE_SIZE - inset,
                        paint);
                //canvas.drawRect(x, y, x + SHAPE_SIZE, y + SHAPE_SIZE, paint);
                break;

            case RECTANGLE:
                canvas.drawRect(x, y + 15, x + SHAPE_SIZE,
                        y + SHAPE_SIZE - 15,
                        paint);
                break;

            case TRIANGLE:
            {
                Path path = new Path();

                path.moveTo(
                        x + SHAPE_SIZE / 2f,
                        y);

                path.lineTo(
                        x,
                        y + SHAPE_SIZE);

                path.lineTo(
                        x + SHAPE_SIZE,
                        y + SHAPE_SIZE);

                path.close();      // closes the last side automatically

                canvas.drawPath(path, paint);

                break;
            }

            case CYLINDER:

                canvas.drawOval(
                        new RectF(
                                x,
                                y,
                                x + SHAPE_SIZE,
                                y + 20),
                        paint);

                canvas.drawLine(
                        x,
                        y + 10,
                        x,
                        y + SHAPE_SIZE - 10,
                        paint);

                canvas.drawLine(
                        x + SHAPE_SIZE,
                        y + 10,
                        x + SHAPE_SIZE,
                        y + SHAPE_SIZE - 10,
                        paint);

                canvas.drawOval(
                        new RectF(
                                x,
                                y + SHAPE_SIZE - 20,
                                x + SHAPE_SIZE,
                                y + SHAPE_SIZE),
                        paint);

                break;

            case CONE:

                canvas.drawLine(
                        x + SHAPE_SIZE / 2f,
                        y,
                        x,
                        y + SHAPE_SIZE,
                        paint);

                canvas.drawLine(
                        x + SHAPE_SIZE / 2f,
                        y,
                        x + SHAPE_SIZE,
                        y + SHAPE_SIZE,
                        paint);

                canvas.drawOval(
                        new RectF(
                                x,
                                y + SHAPE_SIZE - 15,
                                x + SHAPE_SIZE,
                                y + SHAPE_SIZE + 5),
                        paint);

                break;

            case CUBE:
            {
                int offset = 18;

                // Front square
                canvas.drawRect(x,y + offset,x + SHAPE_SIZE - offset,y + SHAPE_SIZE,paint);

                // Back square
                canvas.drawRect(x + offset,y,x + SHAPE_SIZE,y + SHAPE_SIZE - offset,paint);

                // Connecting lines
                canvas.drawLine(x,y + offset,x + offset,y,paint);
                canvas.drawLine(x + SHAPE_SIZE - offset,y + offset,x + SHAPE_SIZE,y,paint);
                canvas.drawLine(x,y + SHAPE_SIZE,x + offset,y + SHAPE_SIZE - offset,paint);
                canvas.drawLine(x + SHAPE_SIZE - offset,y + SHAPE_SIZE,x + SHAPE_SIZE,y + SHAPE_SIZE - offset,paint);
                break;
            }

            case HEXAGON:
            {
                Path path = new Path();
                float r = SHAPE_SIZE / 2f;
                float cx = x + r;
                float cy = y + r;

                for (int i = 0; i < 6; i++)
                {
                    double angle = Math.toRadians(60 * i - 30);
                    float px = (float)(cx + r * Math.cos(angle));
                    float py = (float)(cy + r * Math.sin(angle));

                    if (i == 0)
                        path.moveTo(px, py);
                    else
                        path.lineTo(px, py);
                }

                path.close();

                canvas.drawPath(path, paint);

                break;
            }

            case PENTAGON:
            {
                Path path = new Path();

                float r = SHAPE_SIZE / 2f;
                float cx = x + r;
                float cy = y + r;

                for (int i = 0; i < 5; i++)
                {
                    double angle = Math.toRadians(72 * i - 90);
                    float px = (float)(cx + r * Math.cos(angle));
                    float py = (float)(cy + r * Math.sin(angle));

                    if (i == 0)
                        path.moveTo(px, py);
                    else
                        path.lineTo(px, py);
                }

                path.close();
                canvas.drawPath(path, paint);
                break;
            }

            default:
                throw new IllegalArgumentException("Unsupported shape : " + shape);
        }
    }
}