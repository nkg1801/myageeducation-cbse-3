package com.myAgeEducation.cbseClass3.maths.additions;
import com.myAgeEducation.cbseClass3.maths.utils.NumberPair;
import com.myAgeEducation.cbseClass3.maths.utils.NumberPairUtil;
import com.myAgeEducation.cbseClass3.maths.utils.PersonNameUtil;
import com.myAgeEducation.cbseClass3.maths.utils.StoryCharacter;
import com.myAgeEducation.cbseClass3.maths.utils.StoryCharacterUtil;

import java.util.Random;

public class AdditionStoryDataGenerator
{
    private static final Random RANDOM =
            new Random();

    private AdditionStoryDataGenerator()
    {
    }

    public static AdditionStoryQuestionData generate()
    {
        AdditionStoryTemplate template =
                AdditionStoryTemplates.TEMPLATES[
                        RANDOM.nextInt(
                                AdditionStoryTemplates.TEMPLATES.length)];

        switch (template.type)
        {
            case HAS_MORE:
                return generateHasMore(template);

            case TWO_PEOPLE:
                return generateTwoPeople(template);

            case GROUP_GROWS:
                return generateGroupGrows(template);

            case TWO_PARTS:
                return generateTwoParts(template);

            case UNKNOWN_START:
                return generateUnknownStart(template);

            default:
                throw new IllegalArgumentException(
                        "Unknown story type");
        }
    }

    private static AdditionStoryQuestionData generateHasMore(
            AdditionStoryTemplate template)
    {
        StoryCharacter character =
                StoryCharacterUtil.getRandomCharacter();

        String secondPerson =
                StoryCharacterUtil.getAnotherPersonName(
                        character);

        NumberPair numbers =
                NumberPairUtil.randomPair(
                        10,
                        50,
                        2,
                        9);

        return new AdditionStoryQuestionData(
                template,
                formatQuestion(
                        template,
                        character,
                        secondPerson,
                        numbers.getFirst(),
                        numbers.getSecond()),
                numbers.getFirst()
                        + numbers.getSecond());
    }

    private static AdditionStoryQuestionData generateTwoPeople(
            AdditionStoryTemplate template)
    {
        StoryCharacter character =
                StoryCharacterUtil.getRandomCharacter();

        String secondPerson =
                StoryCharacterUtil.getAnotherPersonName(
                        character);

        NumberPair numbers =
                NumberPairUtil.randomPair(
                        10,
                        50,
                        2,
                        9);

        return new AdditionStoryQuestionData(
                template,
                formatQuestion(
                        template,
                        character,
                        secondPerson,
                        numbers.getFirst(),
                        numbers.getSecond()),
                numbers.getFirst()
                        + numbers.getSecond());
    }

    private static AdditionStoryQuestionData generateGroupGrows(
            AdditionStoryTemplate template)
    {
        NumberPair numbers =
                NumberPairUtil.randomPair(
                        10,
                        50,
                        2,
                        9);

        return new AdditionStoryQuestionData(
                template,
                formatQuestion(
                        template,
                        null,
                        null,
                        numbers.getFirst(),
                        numbers.getSecond()),
                numbers.getFirst()
                        + numbers.getSecond());
    }

    private static AdditionStoryQuestionData generateTwoParts(
            AdditionStoryTemplate template)
    {
        StoryCharacter character =
                StoryCharacterUtil.getRandomCharacter();

        NumberPair numbers =
                NumberPairUtil.randomPair(
                        10,
                        25,
                        2,
                        9);

        return new AdditionStoryQuestionData(
                template,
                formatQuestion(
                        template,
                        character,
                        null,
                        numbers.getFirst(),
                        numbers.getSecond()),
                numbers.getFirst() + numbers.getSecond());
    }

    private static AdditionStoryQuestionData generateUnknownStart(AdditionStoryTemplate template)
    {
        StoryCharacter character = StoryCharacterUtil.getRandomCharacter();

        NumberPair numbers = NumberPairUtil.randomPair(5, 20, 5, 25);

        return new AdditionStoryQuestionData(
                template,
                formatQuestion(
                        template,
                        character,
                        null,
                        numbers.getFirst(),
                        numbers.getSecond()),
                numbers.getFirst() + numbers.getSecond());
    }

    private static String formatQuestion(AdditionStoryTemplate template, StoryCharacter character, String secondPerson, int firstNumber, int secondNumber)
    {
        return String.format(template.questionTemplate,
                character != null ? character.getName() : "",
                firstNumber,
                secondPerson != null ? secondPerson : "",
                secondNumber,
                character != null ? character.getPossessivePronoun() : "",
                character != null ? character.getObjectPronoun() : "");
    }
}