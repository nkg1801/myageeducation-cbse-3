package com.myAgeEducation.cbseClass3.maths.pictograph;

import static com.myAgeEducation.cbseClass3.maths.pictograph.PictographImageGenerator.getIconType;
import static com.myAgeEducation.cbseClass3.maths.utils.PersonNameUtil.getDifferentNames;

import com.myAgeEducation.cbseClass3.Util;
import com.myAgeEducation.cbseClass3.maths.utils.ColorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class PictographGenerator
{
    private static final Random RANDOM = new Random();
    private static final int[] VALUE_PER_ICON = {2, 5, 10, 20, 50, 100 };
    private static final int MIN_ICONS = 2;
    private static final int MAX_ICONS = 8;

    private static final PictographScenario[] SCENARIOS =
            {
                    new PictographScenario(
                            "BOOKSREAD",
                            "The pictograph shows the number of books read in a month by a group of students.",
                            new String[] { "Riya", "Maya", "Piya", "Priya" },
                            "book",
                            "books",
                            "Who read the most books?",
                            "Who read the fewest books?",
                            "How many books did %s read?",
                            "How many more books did %s read than %s?",
                            "How many books were read by %s and %s altogether?",
                            "Which two students read the same number of books?",
                            "How many books were read by all four students together?",
                            new PictographIconType[] {
                                    PictographIconType.BOOK,
                                    PictographIconType.COLOR_BOOK,
                                    PictographIconType.PNG_BOOK,
                                    PictographIconType.SQUARE,
                                    PictographIconType.STAR,
                                    PictographIconType.CIRCLE,
                                    PictographIconType.DIAMOND
                            }
                    ),

                    new PictographScenario(
                            "FAVORITEFRUITS",
                            "The pictograph shows the favourite fruits of a group of students.",
                            new String[] { "Apple", "Orange", "Mango", "Banana" },
                            "fruit",
                            "fruits",
                            "Which fruit is liked by the most students?",
                            "Which fruit is liked by the fewest students?",
                            "How many students like %s?",
                            "How many more students like %s than %s?",
                            "How many students like %s and %s altogether?",
                            "Which two fruits are liked by the same number of students?",
                            "What is the total number of students represented in the pictograph?",
                            new PictographIconType[] {
                                    PictographIconType.FRUIT,
                                    PictographIconType.COLOR_APPLE,
                                    PictographIconType.CIRCLE,
                                    PictographIconType.STAR,
                                    PictographIconType.DIAMOND,
                                    PictographIconType.HEART,
                                    PictographIconType.TRIANGLE,
                                    PictographIconType.PNG_FRUIT
                            }
                    ),
                    new PictographScenario(
                            "TRANSPORT",
                            "The pictograph shows how students travel to school.",

                            new String[] { "Bus", "Bicycle", "Car", "Walking" },

                            "student",
                            "students",

                            // MOST
                            "Which mode of transport is used by the most students?",

                            // FEWEST
                            "Which mode of transport is used by the fewest students?",

                            // TOTAL_IN_CATEGORY
                            "How many students travel to school by %s?",

                            // MORE_THAN
                            "How many more students travel by %s than by %s?",

                            // TOTAL_TWO_CATEGORIES
                            "How many students travel by %s and %s altogether?",

                            // SAME_VALUE
                            "Which two modes of transport are used by the same number of students?",

                            // TOTAL_ALL
                            "How many students are represented in total?",

                            new PictographIconType[]
                                    {
                                            PictographIconType.PNG_VEHICLE,
                                            PictographIconType.CIRCLE,
                                            PictographIconType.STAR,
                                            PictographIconType.DIAMOND,
                                            PictographIconType.TRIANGLE
                                    }
                    ),
                    new PictographScenario(
                            "LIBRARYBOOKS",

                            "The pictograph shows the number of different types of story books in a library.",

                            new String[]
                                    {
                                            "Fairy Tales",
                                            "Adventure",
                                            "Animal Stories",
                                            "Mystery"
                                    },

                            "book",
                            "books",

                            // MOST
                            "Which type has the most books?",

                            // FEWEST
                            "Which type has the fewest books?",

                            // TOTAL_IN_CATEGORY
                            "How many %s books are there?",

                            // MORE_THAN
                            "How many more %s books are there than %s books?",

                            // TOTAL_TWO_CATEGORIES
                            "How many %s and %s books are there altogether?",

                            // SAME_VALUE
                            "Which two types have the same number of books?",

                            // TOTAL_ALL
                            "How many books are there altogether?",

                            new PictographIconType[]
                                    {
                                            PictographIconType.BOOK,
                                            PictographIconType.COLOR_BOOK,
                                            PictographIconType.PNG_BOOK,
                                            PictographIconType.SQUARE,
                                            PictographIconType.STAR,
                                            PictographIconType.CIRCLE,
                                            PictographIconType.DIAMOND
                                    }
                    ),
                    new PictographScenario(
                            "BIRDS",
                            "The pictograph shows the number of different birds seen in a park.",
                            /*new String[]
                                    {
                                            "Sparrows",
                                            "Parrots",
                                            "Crows",
                                            "Pigeons"
                                    },*/
                            //getBirdNames(4),
                            null,
                            "bird",
                            "birds",
                            // MOST
                            "Which bird was seen the most?",

                            // FEWEST
                            "Which bird was seen the least?",

                            // TOTAL_IN_CATEGORY
                            "How many %s were seen?",

                            // MORE_THAN
                            "How many more %s were seen than %s?",

                            // TOTAL_TWO_CATEGORIES
                            "How many %s and %s were seen altogether?",

                            // SAME_VALUE
                            "Which two types of birds were seen in equal numbers?",

                            // TOTAL_ALL
                            "What is the total number of birds seen?",

                            new PictographIconType[]
                                    {
                                            PictographIconType.PNG_BIRD,
                                            PictographIconType.CIRCLE,
                                            PictographIconType.STAR,
                                            PictographIconType.DIAMOND,
                                            PictographIconType.TRIANGLE
                                    }
                    ),

                    new PictographScenario(
                            "BAGS",
                            "The pictograph shows the number of students having different coloured school bags.",
                            null,
                            "student",
                            "students",
                            // MOST
                            "Which bag colour is the most popular?",
                            // FEWEST
                            "Which bag colour is the least popular?",
                            // TOTAL_IN_CATEGORY
                            "How many students have %s bags?",
                            // MORE_THAN
                            "How many more students have %s bags than %s bags?",
                            // TOTAL_TWO_CATEGORIES
                            "How many students have %s and %s bags altogether?",
                            // SAME_VALUE
                            "Which two bag colours are equally popular?",
                            // TOTAL_ALL
                            "How many students are shown in total?",

                            new PictographIconType[]
                                    {
                                            PictographIconType.PNG_BAG,
                                            PictographIconType.SQUARE,
                                            PictographIconType.CIRCLE,
                                            PictographIconType.TRIANGLE
                                    }
                    ),

                    new PictographScenario(
                            "TREES",
                            "The pictograph shows the number of trees planted by four classes.",
                            null,
                            "tree",
                            "trees",
                            "Which class planted the most trees?",
                            "Which class planted the fewest trees?",
                            "How many trees did %s plant?",
                            "How many more trees did %s plant than %s?",
                            "How many trees did %s and %s plant altogether?",
                            "Which two classes planted the same number of trees?",
                            "What is the total number of trees planted?",

                            new PictographIconType[]
                                    {
                                            PictographIconType.TREE,
                                            PictographIconType.TRIANGLE
                                    }
                    ),

                    new PictographScenario(
                            "PETS",
                            "The pictograph shows the number of different pets.",
                            null,
                            "pet",
                            "pets",

                            // MOST
                            "Which pet is the most common?",

                            // FEWEST
                            "Which pet is the least common?",

                            // TOTAL_IN_CATEGORY
                            "How many %s are there?",

                            // MORE_THAN
                            "How many more %s are there than %s?",

                            // TOTAL_TWO_CATEGORIES
                            "How many %s and %s are there altogether?",

                            // SAME_VALUE
                            "Which two types of pets are equal in number?",

                            // TOTAL_ALL
                            "What is the total number of pets?",

                            new PictographIconType[]
                                    {
                                            PictographIconType.CIRCLE,
                                            PictographIconType.DIAMOND,
                                            PictographIconType.TRIANGLE,
                                            PictographIconType.PNG_PETS
                                    }
                    ),

                    new PictographScenario(
                            "ICECREAM",
                            "The pictograph shows the number of ice-creams sold during a recent fair at your school.",

                            new String[]
                                    {
                                            "Vanilla",
                                            "Chocolate",
                                            "Strawberry",
                                            "Mango"
                                    },

                            "ice-cream",
                            "ice-creams",

                            // MOST
                            "Which flavour of ice-cream was sold the most?",
                            // FEWEST
                            "Which flavour of ice-cream was sold the least?",
                            // TOTAL_IN_CATEGORY
                            "How many %s ice-creams were sold?",
                            // MORE_THAN
                            "How many more %s ice-creams were sold than %s ice-creams?",
                            // TOTAL_TWO_CATEGORIES
                            "How many %s and %s ice-creams were sold altogether?",
                            // SAME_VALUE
                            "Which two flavours of ice-cream were sold in equal numbers?",
                            // TOTAL_ALL
                            "What is the total number of ice-creams sold?",

                            // ICE-CREAM
                            new PictographIconType[]
                                    {
                                            PictographIconType.ICE_CREAM,
                                            PictographIconType.CIRCLE,
                                            PictographIconType.STAR,
                                            PictographIconType.DIAMOND,
                                            PictographIconType.HEART,
                                            PictographIconType.TRIANGLE,
                                            PictographIconType.PNG_ICE_CREAM
                                    }
                    ),

                    new PictographScenario(
                            "BOOKS",
                            "The pictograph shows the number of books read by four students.",
                            null,
                            "book",
                            "books",
                            // MOST
                            "Who read the most books?",
                            // FEWEST
                            "Who read the fewest books?",
                            // TOTAL_IN_CATEGORY
                            "How many books did %s read?",
                            // MORE_THAN
                            "How many more books did %s read than %s?",
                            // TOTAL_TWO_CATEGORIES
                            "How many books did %s and %s read altogether?",
                            // SAME_VALUE
                            "Which two students read the same number of books?",
                            // TOTAL_ALL
                            "What is the total number of books read by all four students?",

                            // BOOKS
                            new PictographIconType[]
                                    {
                                            PictographIconType.BOOK,
                                            PictographIconType.COLOR_BOOK,
                                            PictographIconType.SQUARE,
                                            PictographIconType.STAR,
                                            PictographIconType.CIRCLE,
                                            PictographIconType.DIAMOND,
                                            PictographIconType.HEART,
                                            PictographIconType.TRIANGLE,
                                            PictographIconType.PNG_BOOK
                                    }
                    ),

                    new PictographScenario(
                            "CLASSES",
                            "The pictograph shows the number of students in four classes.",
                            null,

                            "student",
                            "students",
                            // MOST
                            "Which class has the most students?",
                            // FEWEST
                            "Which class has the fewest students?",
                            // TOTAL_IN_CATEGORY
                            "How many students are there in %s?",
                            // MORE_THAN
                            "How many more students are there in %s than in %s?",
                            // TOTAL_TWO_CATEGORIES
                            "How many students are there in %s and %s altogether?",
                            // SAME_VALUE
                            "Which two classes have the same number of students?",
                            // TOTAL_ALL
                            "What is the total number of students in all four classes?",

                            // CLASSES / STUDENTS
                            new PictographIconType[]
                                    {
                                            PictographIconType.FILLED_PERSON,
                                            PictographIconType.STICK_PERSON,
                                            PictographIconType.PNG_PERSON,
                                            PictographIconType.CIRCLE,
                                            PictographIconType.STAR,
                                            PictographIconType.DIAMOND,
                                            PictographIconType.HEART,
                                            PictographIconType.TRIANGLE
                                    }
                    ),

                    new PictographScenario(
                            "FRUITS",
                            "The pictograph shows the number of fruits sold at a fruit shop.",
                            null,

                            "fruit",
                            "fruits",
                            // MOST
                            "Which fruit was sold the most?",
                            // FEWEST
                            "Which fruit was sold the least?",
                            // TOTAL_IN_CATEGORY
                            "How many %s were sold?",
                            // MORE_THAN
                            "How many more %s were sold than %s?",
                            // TOTAL_TWO_CATEGORIES
                            "How many %s and %s were sold altogether?",
                            // SAME_VALUE
                            "Which two fruits were sold in equal numbers?",
                            // TOTAL_ALL
                            "What is the total number of fruits sold?",

                            // FRUITS
                            new PictographIconType[]
                                    {
                                            PictographIconType.FRUIT,
                                            PictographIconType.COLOR_APPLE,
                                            PictographIconType.CIRCLE,
                                            PictographIconType.STAR,
                                            PictographIconType.DIAMOND,
                                            PictographIconType.HEART,
                                            PictographIconType.TRIANGLE,
                                            PictographIconType.PNG_FRUIT
                                    }
                    ),

                    new PictographScenario(
                            "SPORTS",
                            "The pictograph shows the favourite sports of a group of students.",
                            null,
                            "student",
                            "students",
                            // MOST
                            "Which sport is liked by the most students?",
                            // FEWEST
                            "Which sport is liked by the fewest students?",
                            // TOTAL_IN_CATEGORY
                            "How many students like %s?",
                            // MORE_THAN
                            "How many more students like %s than %s?",
                            // TOTAL_TWO_CATEGORIES
                            "How many students like %s and %s altogether?",
                            // SAME_VALUE
                            "Which two sports are liked by the same number of students?",
                            // TOTAL_ALL
                            "What is the total number of students represented in the pictograph?",
                            // SPORTS
                            new PictographIconType[]
                                    {
                                            PictographIconType.BALL,
                                            PictographIconType.PNG_BALL,
                                            PictographIconType.CIRCLE,
                                            PictographIconType.STAR,
                                            PictographIconType.DIAMOND,
                                            PictographIconType.HEART,
                                            PictographIconType.TRIANGLE
                                    }
                    )
            };

    private static final String[] SPORTS = { "Cricket", "Football", "Tennis", "Badminton", "Hockey", "Basketball", "Volleyball", "Pickleball" };
    private static final String[] CLASS_NAMES = {"Class-1", "Class-2", "Class-3", "Class-4", "Class-5", "Class-6", "Class-7", "Class-8", "Class-9", "Class-10"};
    private static final String[] BIRD_NAMES_IN_PARK = { "Sparrows", "Parrots", "Crows", "Pigeons", "Parakeet", "Myna", "Peacock"};
    private static final String[] FRUIT_NAMES = { "Apples", "Oranges", "Mangoes", "Bananas", "Guavas", "Watermelons", "Papayas", "Pineapples", "Kiwis", "Pomegranates", "Peaches"};
    private static final String[] PET_NAMES = {"Dog", "Cat", "Fish", "Rabbit", "Parrot"};

    private static String[] getPetNames(int count)
    {
        String[] all_names = new String[PET_NAMES.length];
        System.arraycopy(PET_NAMES, 0, all_names, 0, PET_NAMES.length);
        List<String> list = Arrays.asList(all_names);
        Collections.shuffle(list);
        return list.subList(0, count).toArray(new String[count]);
    }

    private static String[] getFruitNames(int count)
    {
        String[] all_names = new String[FRUIT_NAMES.length];
        System.arraycopy(FRUIT_NAMES, 0, all_names, 0, FRUIT_NAMES.length);
        List<String> list = Arrays.asList(all_names);
        Collections.shuffle(list);
        return list.subList(0, count).toArray(new String[count]);
    }

    private static String[] getSportsNames(int count)
    {
        String[] all_names = new String[SPORTS.length];
        System.arraycopy(SPORTS, 0, all_names, 0, SPORTS.length);
        List<String> list = Arrays.asList(all_names);
        Collections.shuffle(list);
        return list.subList(0, count).toArray(new String[count]);
    }

    private static String[] getBirdNames(int count)
    {
        String[] all_names = new String[BIRD_NAMES_IN_PARK.length];
        System.arraycopy(BIRD_NAMES_IN_PARK, 0, all_names, 0, BIRD_NAMES_IN_PARK.length);
        List<String> list = Arrays.asList(all_names);
        Collections.shuffle(list);
        return list.subList(0, count).toArray(new String[count]);
    }

    private static String[] getClassNames(int count)
    {
        String[] all_names = new String[CLASS_NAMES.length];
        System.arraycopy(CLASS_NAMES, 0, all_names, 0, CLASS_NAMES.length);
        List<String> list = Arrays.asList(all_names);
        Collections.shuffle(list);
        List<String> selectedClasses = list.subList(0, count);
        selectedClasses.sort(Comparator.comparingInt(s -> Integer.parseInt(s.substring(s.indexOf('-') + 1))));
        return selectedClasses.toArray(new String[count]);
    }

    private static String[] getAnyFourLabels(String commaSeparatedLabels)
    {
        String[] labels = commaSeparatedLabels.split(",");
        List<String> list = Arrays.asList(labels);
        Collections.shuffle(list);
        return list.subList(0, 4).toArray(new String[4]);
    }

   /*rivate static PictographScenario addScenario()
    {
        String tempLabels = "Apple,Orange,Mango,Banana,Dragon Fruit,Guava,Pomegranate";
        String code = "FAVORITEFRUITS";
        String introduction = "The pictograph shows the favourite fruits of a group of students.";

        // we need only four items from the list so randomly selecting four from the list
        String[] labels = getAnyFourLabels(tempLabels);

        String singular = "fruit";
        String plural = "fruits";
        String most = "Which fruit is liked by the most students?";
        String fewest = "Which fruit is liked by the fewest students?";
        String totalInCategory = "How many students like %s?";
        String moreThan = "How many more students like %s than %s?";
        String totalTwoCategories = "How many students like %s and %s altogether?";
        String sameValue = "Which two fruits are liked by the same number of students?";
        String totalAll = "What is the total number of students represented in the pictograph?";

        String iconNames = "FILLED, STICK, STAR, DIAMOND, HEART, TRIANGLE";
        String[] iconTypes = iconNames.split(",");

        PictographIconType[] pictographIconTypes = new PictographIconType[iconTypes.length];
        for (int i = 0; i < iconTypes.length; i++)
        {
            pictographIconTypes[i] = getIconType(iconTypes[i].trim());
        }

        return new PictographScenario(code, introduction, labels, singular, plural, most, fewest, totalInCategory,
                moreThan, totalTwoCategories, sameValue, totalAll, pictographIconTypes);
    }*/

    private static ArrayList<PictographScenario> getAllScenarios()
    {
        ArrayList<PictographScenario> scenarios = new ArrayList<>();
        Collections.addAll(scenarios, SCENARIOS);
        //Collections.addAll(scenarios, Util.DownloadedPictographScenarios);

        /*for(PictographScenario scenario : Util.DownloadedPictographScenarios)
        {
            if(scenario.allowedIconTypes.length == 0)
            {
                scenario.allowedIconTypes = new PictographIconType[]
                        {
                                PictographIconType.CIRCLE,
                                PictographIconType.STAR,
                                PictographIconType.DIAMOND,
                                PictographIconType.TRIANGLE
                        };
            }
            scenarios.add(scenario);
        }*/

        //scenarios.addAll(Util.DownloadedPictographScenarios);
        //adding downloaded scenarios here
        //scenarios.add(addScenario());
        return scenarios;
    }

    public static PictographData generate()
    {
        //PictographScenario scenario = SCENARIOS[RANDOM.nextInt(SCENARIOS.length)];
        PictographScenario scenario = getAllScenarios().get(RANDOM.nextInt(getAllScenarios().size()));

        int valuePerIcon = VALUE_PER_ICON[RANDOM.nextInt(VALUE_PER_ICON.length)];

        PictographIconType[] allowedTypes = scenario.allowedIconTypes;

        PictographIconType iconType = allowedTypes[RANDOM.nextInt(allowedTypes.length)];

        // replace existing labels with random labels
        String[] labels = generateLabels(scenario.scenarioCode);

        /*switch (scenario.scenarioCode)
        {
            case "BIRDS":
                labels = getBirdNames(4);
                break;

            case "BOOKS":
            case "BOOKSREAD":
                labels = getDifferentNames(4);
                break;

            case "SPORTS":
                labels = getSportsNames(4);
                break;

            case "FRUITS":
            case "FAVORITEFRUITS":
                labels = getFruitNames(4);
                break;

            case "CLASSES":
            case "TREES":
                labels = getClassNames(4);
                break;

            case "PETS":
                labels = getPetNames(4);
                break;

            case "BAGS":
                labels = ColorUtils.getColorNames(4);
                break;
        }*/

        int categoryCount = labels.length;
        int[] iconCounts = new int[categoryCount];

        boolean generateMatchingPair = RANDOM.nextBoolean();

        List<Integer> availableCounts = new ArrayList<>();

        for (int i = MIN_ICONS; i <= MAX_ICONS; i++)
        {
            availableCounts.add(i);
        }

        Collections.shuffle(availableCounts);

        if (generateMatchingPair && categoryCount >= 2)
        {
            // Choose two different categories
            int firstIndex = RANDOM.nextInt(categoryCount);

            int secondIndex;

            do
            {
                secondIndex = RANDOM.nextInt(categoryCount);
            }
            while (secondIndex == firstIndex);

            // Give all categories unique values first
            for (int i = 0; i < categoryCount; i++)
            {
                iconCounts[i] = availableCounts.get(i);
            }

            // Make exactly two categories equal
            iconCounts[secondIndex] = iconCounts[firstIndex];
        }
        else
        {
            // All categories have different values
            for (int i = 0; i < categoryCount; i++)
            {
                iconCounts[i] =
                        availableCounts.get(i);
            }
        }

        return new PictographData(valuePerIcon, iconCounts, scenario, iconType, labels);
    }

    static String[] generateLabels(String scenarioCode)
    {
        switch (scenarioCode)
        {
            case "BIRDS":
                return getBirdNames(4);

            case "BOOKS":
            case "BOOKSREAD":
                return getDifferentNames(4);

            case "SPORTS":
                return getSportsNames(4);

            case "FRUITS":
            case "FAVORITEFRUITS":
                return getFruitNames(4);

            case "CLASSES":
            case "TREES":
                return getClassNames(4);

            case "PETS":
                return getPetNames(4);

            case "BAGS":
                return ColorUtils.getColorNames(4);

            default:
                return getBirdNames(4);
        }
    }
}