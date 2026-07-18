package com.myAgeEducation.cbseClass3.maths.pictograph;

public class PictographScenario
{
    public String scenarioCode;
    public String introduction;
    public String[] labels;
    public String itemName;
    public String pluralItemName;
    public String mostQuestion;
    public String fewestQuestion;

    public String totalInCategoryTemplate;
    public String moreThanTemplate;
    public String totalTwoCategoriesTemplate;
    public String sameValueTemplate;
    public String totalAllQuestion;

    public PictographIconType[] allowedIconTypes;

    public PictographScenario()
    {

    }

    public PictographScenario(
            String scenarioCode,
            String introduction,
            String[] labels,
            String itemName,
            String pluralItemName,
            String mostQuestion,
            String fewestQuestion,
            String totalInCategoryTemplate,
            String moreThanTemplate,
            String totalTwoCategoriesTemplate,
            String sameValueTemplate,
            String totalAllQuestion,
            PictographIconType[] allowedIconTypes)
    {
        this.scenarioCode = scenarioCode;
        this.introduction = introduction;
        this.labels = labels;
        this.itemName = itemName;
        this.pluralItemName = pluralItemName;
        this.mostQuestion = mostQuestion;
        this.fewestQuestion = fewestQuestion;

        this.totalInCategoryTemplate = totalInCategoryTemplate;
        this.moreThanTemplate = moreThanTemplate;
        this.totalTwoCategoriesTemplate = totalTwoCategoriesTemplate;
        this.sameValueTemplate = sameValueTemplate;
        this.totalAllQuestion = totalAllQuestion;

        this.allowedIconTypes = allowedIconTypes;
    }
}