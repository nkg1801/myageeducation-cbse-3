package com.myAgeEducation.cbseClass3.maths.money;

import com.myAgeEducation.cbseClass3.OptionUtils;
import com.myAgeEducation.cbseClass3.maths.utils.OptionUtil;
import com.myAgeEducation.cbseClass3.maths.utils.PersonNameUtil;
import com.myAgeEducation.cbsecommon.Question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class MoneyQuestionGenerator
{
    private static final Random RANDOM =
            new Random();

    public static Question generateQuestion()
    {
        // Generate question data
        MoneyQuestionData questionData =
                generateQuestionData();

        // Generate four options
        String[] options = generateOptions(questionData);

        // Store options if needed elsewhere
        questionData.options = options;

        // Create Question
        Question question = new Question();

        question.setQuestion(questionData.questionText);

        /*question.setOption1(options[0]);

        question.setOption2(options[1]);

        if(options.length > 2) {
            question.setOption3(options[2]);
        }
        if(options.length > 3) {
            question.setOption4(options[3]);
        }*/

        OptionUtils.setQuestionOptions(question, questionData.options);

        question.setAnswer(questionData.correctAnswer);

        return question;
    }

    private MoneyQuestionGenerator()
    {
        // Prevent object creation
    }


    private static MoneyQuestionData generateQuestionData()
    {
        MoneyQuestionType[] types = MoneyQuestionType.values();

        MoneyQuestionType type = types[RANDOM.nextInt(types.length)];

        switch (type)
        {
            case PAISE_IN_RUPEE:
                return generatePaiseInRupeeQuestion();

            case COINS_25P_IN_RUPEE:
                return generate25PaiseCoinsQuestion();

            case COINS_50P_IN_RUPEE:
                return generate50PaiseCoinsQuestion();

            case MONEY_LEFT_AFTER_SPENDING:
                return generateMoneyLeftQuestion();

            case NUMBER_OF_ITEMS_CAN_BUY:
                return generateNumberOfItemsQuestion();

            case MONEY_RECEIVED:
                return generateMoneyReceivedQuestion();

            case FIND_ITEM_COST_FROM_CHANGE:
                return generateItemCostQuestion();

            default:
                throw new IllegalArgumentException("Unknown money question type: " + type);
        }
    }

    private static MoneyQuestionData generatePaiseInRupeeQuestion()
    {
        return new MoneyQuestionData(
                MoneyQuestionType.PAISE_IN_RUPEE,
                "_____ paise make one rupee.",
                "100"
        );
    }

    private static MoneyQuestionData generate25PaiseCoinsQuestion()
    {
        return new MoneyQuestionData(
                MoneyQuestionType.COINS_25P_IN_RUPEE,
                "_____ 25 p coins make 1 rupee.",
                "4"
        );
    }

    private static MoneyQuestionData generate50PaiseCoinsQuestion()
    {
        return new MoneyQuestionData(
                MoneyQuestionType.COINS_50P_IN_RUPEE,
                "_____ 50 p coins make 1 rupee.",
                "2"
        );
    }

    private static MoneyQuestionData generateMoneyLeftQuestion()
    {
        // Rs 20.00 to Rs 100.00,
        // always in multiples of 10 paise
        int totalMoneyPaise =
                (200 + RANDOM.nextInt(801)) * 10;

        // Generate spending amount in multiples of 10 paise
        int maxUnits =
                (totalMoneyPaise - 100) / 10;

        int spentMoneyPaise =
                (10 + RANDOM.nextInt(maxUnits - 9)) * 10;

        int moneyLeftPaise =
                totalMoneyPaise - spentMoneyPaise;

        boolean maleOrFemale = RANDOM.nextBoolean();
        String questionText = "";

        if(maleOrFemale) {
            questionText = PersonNameUtil.getMaleName()
                    + " had "
                    + formatMoney(totalMoneyPaise)
                    + " and he spent "
                    + formatMoney(spentMoneyPaise)
                    + " at a fair. "
                    + "How much money is he left with now?";
        }
        else {
            questionText = PersonNameUtil.getFemaleName()
                    + " had "
                    + formatMoney(totalMoneyPaise)
                    + " and he spent "
                    + formatMoney(spentMoneyPaise)
                    + " at a fair. "
                    + "How much money is she left with now?";
        }

        return new MoneyQuestionData(
                MoneyQuestionType.MONEY_LEFT_AFTER_SPENDING,
                questionText,
                formatMoney(moneyLeftPaise)
        );
    }

    private static String formatMoney(int amountInPaise)
    {
        int rupees = amountInPaise / 100;
        int paise = amountInPaise % 100;

        if (paise == 0)
        {
            return "Rs " + rupees;
        }

        return String.format(
                "Rs %d.%02d",
                rupees,
                paise);
    }

    private static MoneyQuestionData generateNumberOfItemsQuestion()
    {
        String[] items =
                {
                        "toy",
                        "book",
                        "ball",
                        "pencil box",
                        "notebook"
                };

        String item =
                items[RANDOM.nextInt(items.length)];

        // Item cost in whole rupees
        int itemCost =
                (RANDOM.nextInt(10) + 1) * 10;

        // Number of items that can be bought
        int quantity =
                RANDOM.nextInt(5) + 2;

        // Available money
        int totalMoney =
                itemCost * quantity;

        String questionText =
                "A "
                        + item
                        + " costs Rs "
                        + itemCost
                        + ". You have Rs "
                        + totalMoney
                        + ". How many "
                        + getPluralItem(item)
                        + " can you buy?";

        return new MoneyQuestionData(
                MoneyQuestionType.NUMBER_OF_ITEMS_CAN_BUY,
                questionText,
                String.valueOf(quantity)
        );
    }

    private static String getPluralItem(
            String item)
    {
        switch (item)
        {
            case "pencil box":
                return "pencil boxes";

            default:
                return item + "s";
        }
    }

    private static MoneyQuestionData generateMoneyReceivedQuestion()
    {
        // Existing money in paise
        // Generate kid-friendly amounts in multiples of 10 paise

        int existingMoneyPaise =
                (RANDOM.nextInt(500) + 1) * 10;

        // Additional money in whole rupees
        int receivedRupees =
                (RANDOM.nextInt(10) + 1) * 50;

        int receivedMoneyPaise =
                receivedRupees * 100;

        int totalMoneyPaise =
                existingMoneyPaise
                        + receivedMoneyPaise;

        String questionText =
                "You had "
                        + formatMoney(existingMoneyPaise)
                        + ". Your father gave you Rs "
                        + receivedRupees
                        + " on your birthday. "
                        + "How much money do you have now?";

        return new MoneyQuestionData(
                MoneyQuestionType.MONEY_RECEIVED,
                questionText,
                formatMoney(totalMoneyPaise)
        );
    }

    private static MoneyQuestionData generateItemCostQuestion()
    {
        String[] names =
                {
                        "Anjana",
                        "Riya",
                        "Mohan",
                        "Aarav",
                        "Meera"
                };

        String[] items =
                {
                        "ice-cream",
                        "toy",
                        "book",
                        "ball",
                        "pencil box"
                };

        int[] noteValues =
                {
                        20,
                        50,
                        100,
                        200,
                        500
                };

        //String name = names[RANDOM.nextInt(names.length)];

        String item = items[RANDOM.nextInt(items.length)];

        int noteValue = noteValues[RANDOM.nextInt(noteValues.length)];

        // Cost is a multiple of Rs 5
        int numberOfSteps =
                (noteValue / 5) - 1;

        int itemCost =
                (RANDOM.nextInt(numberOfSteps) + 1)
                        * 5;

        int change = noteValue - itemCost;

        boolean maleOrFemale = RANDOM.nextBoolean();
        String questionText = "";

        if(maleOrFemale) {
            questionText = PersonNameUtil.getMaleName()
                    + " had a note of Rs "
                    + noteValue
                    + ". "
                    + "He bought a "
                    + item
                    + ". The shopkeeper returned Rs "
                    + change
                    + " as change. How much did the "
                    + item
                    + " cost?";
        }
        else {
            questionText = PersonNameUtil.getFemaleName()
                    + " had a note of Rs "
                    + noteValue
                    + ". "
                    + "She bought a "
                    + item
                    + ". The shopkeeper returned Rs "
                    + change
                    + " as change. How much did the "
                    + item
                    + " cost?";
        }

        /*String questionText =
                name
                        + " had a note of Rs "
                        + noteValue
                        + ". "
                        + name
                        + " bought a "
                        + item
                        + ". The shopkeeper returned Rs "
                        + change
                        + " as change. How much did the "
                        + item
                        + " cost?";*/

        return new MoneyQuestionData(
                MoneyQuestionType.FIND_ITEM_COST_FROM_CHANGE,
                questionText,
                "Rs " + itemCost
        );
    }

    private static String[] generateOptions(
            MoneyQuestionData questionData)
    {
        switch (questionData.type)
        {
            case PAISE_IN_RUPEE:
                return generateFixedOptions(
                        questionData.correctAnswer,
                        new String[]{"10", "50", "100", "200"});

            case COINS_25P_IN_RUPEE:
                return generateFixedOptions(
                        questionData.correctAnswer,
                        new String[]{"2", "3", "4", "5"});

            case COINS_50P_IN_RUPEE:
                return generateFixedOptions(
                        questionData.correctAnswer,
                        new String[]{"1", "2", "3", "4"});

            case NUMBER_OF_ITEMS_CAN_BUY:
                return generateIntegerOptions(
                        Integer.parseInt(
                                questionData.correctAnswer));

            case MONEY_LEFT_AFTER_SPENDING:
            case MONEY_RECEIVED:
            case FIND_ITEM_COST_FROM_CHANGE:
                return generateMoneyOptions(
                        questionData.correctAnswer);

            default:
                throw new IllegalArgumentException(
                        "Unknown money question type: "
                                + questionData.type);
        }
    }

    private static String[] generateFixedOptions(
            String correctAnswer,
            String[] possibleOptions)
    {
        List<String> options =
                new ArrayList<>();

        Collections.addAll(
                options,
                possibleOptions);

        Collections.shuffle(options);

        return options.toArray(
                new String[0]);
    }

    private static String[] generateIntegerOptions(
            int correctValue)
    {
        Set<Integer> values =
                new LinkedHashSet<>();

        values.add(correctValue);

        while (values.size() < 4)
        {
            int offset =
                    RANDOM.nextInt(5) + 1;

            int optionValue =
                    RANDOM.nextBoolean()
                            ? correctValue + offset
                            : correctValue - offset;

            if (optionValue > 0)
            {
                values.add(optionValue);
            }
        }

        List<String> options =
                new ArrayList<>();

        for (int value : values)
        {
            options.add(
                    String.valueOf(value));
        }

        Collections.shuffle(options);

        return options.toArray(
                new String[0]);
    }

    private static String[] generateMoneyOptions(
            String correctAnswer)
    {
        int correctPaise =
                parseMoney(correctAnswer);

        Set<Integer> values =
                new LinkedHashSet<>();

        values.add(correctPaise);

        // Whole rupee answer -> Rs 5 increments
        // Decimal answer -> 10 paise increments
        int step =
                correctPaise % 100 == 0
                        ? 500       // Rs 5
                        : 10;       // 10 paise

        while (values.size() < 4)
        {
            int multiplier =
                    RANDOM.nextInt(5) + 1;

            int difference =
                    multiplier * step;

            int optionValue =
                    RANDOM.nextBoolean()
                            ? correctPaise + difference
                            : correctPaise - difference;

            if (optionValue > 0)
            {
                values.add(optionValue);
            }
        }

        List<String> options =
                new ArrayList<>();

        for (int value : values)
        {
            options.add(
                    formatMoney(value));
        }

        Collections.shuffle(options);

        return options.toArray(
                new String[0]);
    }

    private static int parseMoney(
            String money)
    {
        String value =
                money.replace("Rs", "")
                        .trim();

        if (!value.contains("."))
        {
            return Integer.parseInt(value)
                    * 100;
        }

        String[] parts =
                value.split("\\.");

        int rupees =
                Integer.parseInt(parts[0]);

        int paise =
                Integer.parseInt(parts[1]);

        return rupees * 100 + paise;
    }
}
