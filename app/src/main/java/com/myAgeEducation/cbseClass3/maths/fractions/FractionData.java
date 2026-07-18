package com.myAgeEducation.cbseClass3.maths.fractions;

public class FractionData {

    public final int numerator;       // Coloured parts
    public final int denominator;     // Total parts

    public final FractionGenerator.FractionShape shape;
    public final FractionGenerator.FractionTheme theme;
    public final int variation;

    public FractionData(int numerator, int denominator, FractionGenerator.FractionShape shape, FractionGenerator.FractionTheme theme, int variation)
    {

        this.numerator = numerator;
        this.denominator = denominator;
        this.shape = shape;
        this.theme = theme;
        this.variation = variation;
    }

    public int getUncolouredParts() {
        return denominator - numerator;
    }

    public String getImageCode() {

        return "use_fraction_generator_code;"
                + denominator + "_"
                + numerator + "_"
                + shape.name() + "_"
                + theme.name() + "_"
                + variation;
    }
}
