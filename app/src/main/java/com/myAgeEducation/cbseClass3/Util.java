package com.myAgeEducation.cbseClass3;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import com.firebase.client.Firebase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.myAgeEducation.cbseClass3.maths.pictograph.PictographScenario;
import com.myAgeEducation.cbsecommon.AdData;
import com.myAgeEducation.cbsecommon.Question;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Util
{
    static Ads AdDetail;
    static String Android_id = "";
	static ArrayList<Question> allQuestions = new ArrayList<>();
	static ArrayList<Question> filteredQuestions = new ArrayList<>();
	static ArrayList<Question> revisionQuestions = new ArrayList<>();
    public static String UserUid = "";
    private static String ClassName = "class-3";
    static String SyllabusAndGrade = "cbse-3";
    static final String SCHOOL_NAME = "CBSE";

    static String forLogD = "";
    static AdData adData;
    static String UserNamePrefix = "cbse3";
    static boolean isFullPageAdDisplayed = false;

    /// Firebase related
	private static final String DefaultDatabaseLocation = "";
    static String FirebaseRoot = "";
    static String Firebase_DatabaseLocationSetting = FirebaseRoot + "settings/database_location";
    static String DatabaseLocation = DefaultDatabaseLocation;
    static String TestReportRoot = "testReport/cbse/" + ClassName;
    static String UserRoot = "users/" + SCHOOL_NAME.toLowerCase() + "/" + ClassName;

    static String SubjectRoot = "schools/" + SCHOOL_NAME.toLowerCase() + "/" + ClassName;
    // v52: includes fraction generator code (in addition to calendar and time generator that was part of v49-v51)
    // v54: code generation for fraction_story_type
    static String QuestionSetRoot = "v55";

    /// Contest related
    static String ContestRoot = DefaultDatabaseLocation + "/contest";
    static String ContestClassRoot = DefaultDatabaseLocation + "/contest/cbse-3";
    static String ContestUserRoot = DefaultDatabaseLocation + "/contest/users";
    static String PrizeListRoot = "contest/cbse-3/";//Jan-2018/prizes";
    static String WinnerListRoot = "contest/cbse-3/winners";
    static int TestTimeOut = 15; // timeout in minute
    public static int AttemptNumber = 0;
    static boolean IsUserSignedIn = false;
    static boolean IsContestTest = false;
    public static PojoTestAttemptDetails pojoTestAttemptDetails;
    public static ArrayList<PojoTestAttemptDetails> pojoTestAttemptDetailsList = new ArrayList<>();
    static String ContestChapters;
    static int QuestionCountForContest = 25;
    static LinkedHashMap SubjectTestAttemptDetailsMaps = new LinkedHashMap();
    static boolean IsMockTest = false;
    static int CurrentDate = 0;
    static Date ServerDate;
    static String ReasonForMockTest;
    static ArrayList<PojoPrizeDetails> Pojo_prizeDetails = new ArrayList<>();
    static String ContestRules;
    static String Faq;
    // contest related data ends here

    public static String AdDataRoot = SubjectRoot + "/extras/ads/activeAd";
    static String paidAppLink = "market://details?id=com.moderneducation.cbseClass3Paid";

    static final String PACKAGE_NAME = "com.myAgeEducation.cbseClass3";

    static final String GRADE = "3";
    public static String Subject = "";
    static boolean isFreeApp = true;
    static boolean isReleaseVersion = true;
    static final String AdMobInterstitialAdUnitId = "ca-app-pub-4837855590190532/7035801403"; //cbse class-3
    static final String AdMobInterstitialAdUnitDummyId = "ca-app-pub-3940256099942544/1033173712";
    static final String ADMOB_APP_ID = "ca-app-pub-4837855590190532~4082335009";

    static final String PlayStoreLink = "https://play.google.com/store/apps/details?id=com.myAgeEducation.cbseClass" + GRADE;
    static final String ShareLinkTitle = "Link for " + SCHOOL_NAME + "-" + GRADE + " app download";
    static Double ServerTime;
    static String ServerTimeInMonth = "";

    public static ArrayList<PictographScenario> DownloadedPictographScenarios = new ArrayList<>();

    public enum BackgroundTheme {
        WHITE,
        LIGHT_BLUE,
        LIGHT_GREEN,
        LIGHT_YELLOW,
        LIGHT_PINK,
        LIGHT_PURPLE,
        LIGHT_ORANGE,
        LIGHT_CYAN,
        CREAM,
        RANDOM
    }

    static final int FIRST_SET = 21;
    static final int LAST_SET = 29;

    static int getRandomQuestionSet() {
        return ThreadLocalRandom.current().nextInt(FIRST_SET, LAST_SET + 1); // this will generate random number 21 to 29
    }

    /*
    public static int getRandomQuestionNumber()
    {
        Random random = new Random();
        int generatedRandomNumber;
        generatedRandomNumber = random.nextInt(Util.questionNumbers.size());
        Log.d("QuestionNumbersSize", String.valueOf(Util.questionNumbers.size()));
        int questionNumber = ((Integer)(Util.questionNumbers.get(generatedRandomNumber))).intValue();
        Util.questionNumbers.remove(generatedRandomNumber);
        return questionNumber;
    }*/

    static String getCurrentDateTime()
    {
        Date date = new Date();
        SimpleDateFormat monthFormat = new SimpleDateFormat("dd-MMM-yyyy hh:mm a");
        return monthFormat.format(date);
    }

    static String getCurrentTime()
    {
        Date date = new Date();
        SimpleDateFormat monthFormat = new SimpleDateFormat("hh:mm a");
        return monthFormat.format(date);
    }

    static String getCurrentDate()
    {
        Date date = new Date();
        SimpleDateFormat monthFormat = new SimpleDateFormat("dd-MM-yyyy");
        return monthFormat.format(date);
    }

    public static void displayAlert(String message, String title, Context context)
    {
        if(!((Activity)context).isFinishing()) {
            AlertDialog.Builder alert = new AlertDialog.Builder(context);
            alert.setMessage(message);
            alert.setTitle(title);
            alert.setPositiveButton("OK", null);
            alert.setCancelable(true);
            alert.create().show();
        }
    }

    static Bitmap LoadBitmapFromBase64Encoding(String imageData)
    {
        imageData = imageData.replace("data:image/png;base64,",""); // introduced in Release 1.19
        imageData = imageData.replace("data:image/jpeg;base64,",""); // introduced in Release 1.19
        byte[] decodedString = Base64.decode(imageData, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
    }

    static void getServerTime()
    {
        Firebase.goOnline();
        Log.d("Server_Time", "Getting Server Time");
        DatabaseReference offsetRef = FirebaseDatabase.getInstance().getReference(".info/serverTimeOffset");
        offsetRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                //Firebase.goOffline();
                double offset = snapshot.getValue(Double.class);
                Double time = System.currentTimeMillis() + offset;


                long temp = (new Double(time)).longValue();
                Date resultDate = new Date(temp);
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(resultDate);
                CurrentDate = calendar.get(Calendar.DATE);

                SimpleDateFormat sdf = new SimpleDateFormat("MMM-yyyy");
                Util.ServerTimeInMonth = sdf.format(resultDate);

                //SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy");
                ServerDate = resultDate;
            }

            @Override
            public void onCancelled(DatabaseError error) {
                //Firebase.goOffline();
            }
        });
    }

    static void getServerTime(final FirebaseCallback firebaseCallback)
    {
        Firebase.goOnline();
        Log.d("Server_Time", "Getting Server Time");
        DatabaseReference offsetRef = FirebaseDatabase.getInstance().getReference(".info/serverTimeOffset");
        offsetRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                //Firebase.goOffline();
                double offset = snapshot.getValue(Double.class);
                double time = System.currentTimeMillis() + offset;

                SimpleDateFormat sdf = new SimpleDateFormat("MMM-yyyy");
                long temp = (Double.valueOf(time)).longValue();
                Date resultDate = new Date(temp);
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(resultDate);
                CurrentDate = calendar.get(Calendar.DATE);
                Util.ServerTimeInMonth = sdf.format(resultDate);
                firebaseCallback.onCallback(Util.ServerTimeInMonth);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                //Firebase.goOffline();
            }
        });
    }

    static ArrayList<Question> filterQuestions(ArrayList<Integer> chapters)
    {
        ArrayList<Question> filteredQuestions = new ArrayList<Question>();

        for(int i = 0; i < Util.allQuestions.size(); i++)
        {
            Question question = Util.allQuestions.get(i);
            int chapter = question.getChapter();

            if(chapters.contains(chapter))
            {
                filteredQuestions.add(question);
            }
        }

        return filteredQuestions;
    }
}

// Todo:

// 1. Display user score for the past months
// 2. Display last month score (at least during the first few days of the month)
// 3. Winner in interstitial type screen
// 4. Display total number of contestants who took the test
// 5. contest name in format NN-YYYY? why?
// 6. Template for email verification

//-------------------------------------
// Before Launch:
// 1. Before launch, clear past winners
// 2. Create test for MONTH-YEAR

//----------------------------------------
// Priority - 2
// 1. Total number of test taken, Total number of people who took test
// 2. Separate test papers for contest (Priority - 2) ???
// 3. feedback form
// 4. FAQ
// 5. Option to Unregister - delete userid and user data
// 6. Put some image on subject book
// 7. display only first 10 winner list
// 8. Photo for winner
// 9. Option to change address
// 10. confirming email address via sending email link
// 11. Option to login with 2 different email on the same phone for the contest, store score details with respect to email in database
// 12. Read Timeout duration from cloud
// 13. Consent for putting winner photo in winner list
// 14. Option to Change PIN
// 15. Display contest name in the form Jan-2018 after converting from 01-2018
// 16. Local database table to save score/total score
// 17. Attaching photo (stored or selfie) during registration
// 18. different colors for the circular progress
// 19. Accept terms and condition button
// 20. Privacy policy
// 21. Some short of animation
// 22. Start test button coming at very bottom
// 23. addBannerAd in all activity where banner ad is present
// 24. More list of prizes
// 25. Feedback/Questions on the contest rule page
// 26. Display BETA (Is it required)

// ----------------------------------------------------------
/// following things are done, this could be used for test cases:
// 1. No test allowed before or after contest dates - done
// 2. Option to reset PIN if forgotten
// 3. Currently hardcoded to set11
// 4. Test for other subjects
// 5. Display total score
// 6. Complete contest rules
// 7. Registration link on the Contest first page
// 8. Fav icon for Knowledge Contest
// 9. Stop timer during ad display
// 10. Validation for update registration fields
// 11. Progress dialog on the page itself and not on separate dialog
// 12. random question set
// 13. Address to be made optional on registration form
// 14. When submitting test, check for contest allowed date
// 15. Mock test (When the Contest is not open, Mock test should be allowed)
