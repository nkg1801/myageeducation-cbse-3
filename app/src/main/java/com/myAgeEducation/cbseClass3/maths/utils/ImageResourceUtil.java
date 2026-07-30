package com.myAgeEducation.cbseClass3.maths.utils;

import java.util.Random;

public class ImageResourceUtil {
    private static final Random RANDOM = new Random();
    private static final String[] IMAGES = {
            "thinking_owl",
            "blue_bird",
            "kitten",
            "panda",
            "tortoise",
            "puppy",
            "ant_thinking",
            "book_thinking",
            "boy_thinking",
            "bulb_thinking",
            "earthworm_thinking",
            "earth_thinking",
            "girl_thinking",
            "grass_hooper_thinking",
            "honey_bee_thinking",
            "monkey_thinking",
            "notepad_thinking",
            "pencil_thinking",
            "pencil_thinking_2",
            "pie_thinking",
            "plus_thinking",
            "school_bag_thinking",
            "slate_thinking",
            "snail_thinking"
    };

    private static final String[] MATH_IMAGES = {
            "thinking_owl",
            "blue_bird",
            "kitten",
            "panda",
            "tortoise",
            "puppy",
            "ant_thinking",
            "book_thinking",
            "boy_thinking",
            "bulb_thinking",
            "calculator_thinking",
            "calculator_thinking_2",
            "divide_thinking",
            "earthworm_thinking",
            "girl_thinking",
            "grass_hooper_thinking",
            "honey_bee_thinking",
            "minus_thinking",
            "monkey_thinking",
            "multiplication_thinking",
            "notepad_thinking",
            "pencil_thinking",
            "pencil_thinking_2",
            "pie_thinking",
            "plus_thinking",
            "protector_thinking",
            "school_bag_thinking",
            "slate_thinking",
            "snail_thinking"
    };

    public static String getRandomMathImage() {
        return MATH_IMAGES[RANDOM.nextInt(MATH_IMAGES.length)];
    }

    public static String getRandomImage() {
        return IMAGES[RANDOM.nextInt(IMAGES.length)];
    }
}
