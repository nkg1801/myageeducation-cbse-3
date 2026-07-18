package com.myAgeEducation.cbseClass3.maths.pictograph;

public class PictographData
{
    public int valuePerIcon;
    public int[] iconCounts;
    public PictographIconType iconType;
    public PictographScenario scenario;
    public String[] labels;

    public PictographData(int valuePerIcon, int[] iconCounts, PictographScenario scenario, PictographIconType iconType, String[] labels)
    {
        this.valuePerIcon = valuePerIcon;
        this.iconCounts = iconCounts;
        this.scenario = scenario;
        this.iconType = iconType;
        this.labels = labels;
    }

    public int getValueForCategory(int categoryIndex)
    {
        return iconCounts[categoryIndex] * valuePerIcon;
    }

    public int getCategoryCount()
    {
        return iconCounts.length;
    }

    /*public String getLabel(int categoryIndex)
    {
        return scenario.labels[categoryIndex];
    }*/

    public String getLabel(int index)
    {
        return labels[index];
    }
}