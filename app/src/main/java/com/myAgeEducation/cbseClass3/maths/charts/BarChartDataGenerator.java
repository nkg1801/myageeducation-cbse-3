package com.myAgeEducation.cbseClass3.maths.charts;

import com.myAgeEducation.cbseClass3.maths.charts.tabularquestions.IplTeam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class BarChartDataGenerator
{
    private static final Random RANDOM =
            new Random();

    private static final int MIN_VALUE = 50;
    private static final int MAX_VALUE = 400;
    private static final int VALUE_STEP = 50;


    private static final BarChartScenario[] SCENARIOS =
            {
                    new BarChartScenario(
                            "IPL",

                            "The chart shows the number of IPL team followers in your school.",

                            // Full labels used in questions/options
                            new String[]
                                    {
                                            "Chennai Super Kings",
                                            "Kolkata Knight Riders",
                                            "Mumbai Indians",
                                            "Delhi Capitals"
                                    },

                            // Short labels displayed on chart
                            new String[]
                                    {
                                            "CSK",
                                            "KKR",
                                            "MI",
                                            "DC"
                                    },

                            "follower",
                            "followers",

                            "Which team is the most popular in your school?",
                            "Which team is the least popular in your school?",
                            "Which team is the second most popular in your school?",
                            "Which team is the second least popular in your school?",

                            "How many followers does %s have?",
                            "How many more followers does %s have than %s?",
                            "How many fewer followers does %s have than %s?",
                            "How many followers do %s and %s have altogether?",
                            "What is the total number of followers?"
                    )
            };


    public static BarChartData generate()
    {
        // Select a random scenario
        BarChartScenario scenario =
                SCENARIOS[
                        RANDOM.nextInt(
                                SCENARIOS.length)];

        int categoryCount =
                scenario.labels.length;

        // Create possible values:
        // 100, 200, 300 ... 800
        List<Integer> availableValues =
                new ArrayList<>();

        for (int value = MIN_VALUE;
             value <= MAX_VALUE;
             value += VALUE_STEP)
        {
            availableValues.add(value);
        }

        // Shuffle so every category gets
        // a different random value
        Collections.shuffle(availableValues);

        int[] values =
                new int[categoryCount];

        for (int i = 0; i < categoryCount;
             i++)
        {
            values[i] =
                    availableValues.get(i);
        }

        IplTeam[] teams =
                getRandomIplTeams(4);

        String[] labels =
                new String[teams.length];

        String[] displayLabels =
                new String[teams.length];

        for (int i = 0; i < teams.length; i++)
        {
            labels[i] =
                    teams[i].name;

            displayLabels[i] =
                    teams[i].shortName;
        }

        /*return new BarChartData(
                scenario,
                scenario.labels,
                scenario.displayLabels,
                values);*/
        return new BarChartData(
                scenario,
                labels,
                displayLabels,
                values);
    }


    private static IplTeam[] getRandomIplTeams(int count)
    {
        if (count > IPL_TEAMS.length)
        {
            throw new IllegalArgumentException(
                    "Requested team count exceeds available teams");
        }

        List<IplTeam> teams =
                new ArrayList<>(
                        Arrays.asList(IPL_TEAMS));

        Collections.shuffle(teams);

        return teams.subList(0, count)
                .toArray(new IplTeam[0]);
    }

    private static final IplTeam[] IPL_TEAMS =
            {
                    new IplTeam("Chennai Super Kings", "CSK"),
                    new IplTeam("Kolkata Knight Riders", "KKR"),
                    new IplTeam("Mumbai Indians", "MI"),
                    new IplTeam("Delhi Capitals", "DC"),
                    new IplTeam("Rajasthan Royals", "RR"),
                    new IplTeam("Royal Challengers Bangalore", "RCB"),
                    new IplTeam("Kings XI Punjab", "KXIP"),
                    new IplTeam("Sunrisers Hyderabad", "SRH")
            };

}
