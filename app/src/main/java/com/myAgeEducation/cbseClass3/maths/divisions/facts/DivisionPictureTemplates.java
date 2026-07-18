package com.myAgeEducation.cbseClass3.maths.divisions;

import com.myAgeEducation.cbseClass3.maths.divisions.facts.DivisionFactTemplate;
import com.myAgeEducation.cbseClass3.maths.divisions.facts.DivisionFactType;

public class DivisionPictureTemplates
{
    public static final DivisionFactTemplate[] IDENTIFY_DIVIDEND =
            {
                    new DivisionFactTemplate(
                            DivisionFactType.PICTURE_IDENTIFY_DIVIDEND,
                            "What is the Dividend in the given picture?")
            };

    public static final DivisionFactTemplate[] IDENTIFY_DIVISOR =
            {
                    new DivisionFactTemplate(
                            DivisionFactType.PICTURE_IDENTIFY_DIVISOR,
                            "What is the Divisor in the given picture?")
            };

    public static final DivisionFactTemplate[] IDENTIFY_QUOTIENT =
            {
                    new DivisionFactTemplate(
                            DivisionFactType.PICTURE_IDENTIFY_QUOTIENT,
                            "What is the Quotient in the given picture?")
            };

    public static final DivisionFactTemplate[] MISSING_DIVIDEND =
            {
                    new DivisionFactTemplate(
                            DivisionFactType.PICTURE_MISSING_DIVIDEND,
                            "Fill the missing Dividend.")
            };

    public static final DivisionFactTemplate[] MISSING_DIVISOR =
            {
                    new DivisionFactTemplate(
                            DivisionFactType.PICTURE_MISSING_DIVISOR,
                            "Fill the missing Divisor.")
            };

    public static final DivisionFactTemplate[] MISSING_QUOTIENT =
            {
                    new DivisionFactTemplate(
                            DivisionFactType.PICTURE_MISSING_QUOTIENT,
                            "Fill the missing Quotient.")
            };

    public static final DivisionFactTemplate[] MATCH_EQUATION =
            {
                    new DivisionFactTemplate(
                            DivisionFactType.PICTURE_MATCH_EQUATION,
                            "Which division sentence matches the picture?")
            };

    public static final DivisionFactTemplate[] FIND_MISTAKE =
            {
                    new DivisionFactTemplate(
                            DivisionFactType.PICTURE_FIND_MISTAKE,
                            "One number in the picture is incorrect. Which one?")
            };

    public static final DivisionFactTemplate[] COMPLETE_LONG_DIVISION =
            {
                    new DivisionFactTemplate(
                            DivisionFactType.PICTURE_COMPLETE_LONG_DIVISION,
                            "Complete the long division.")
            };
}