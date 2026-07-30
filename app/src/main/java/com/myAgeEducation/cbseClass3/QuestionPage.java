package com.myAgeEducation.cbseClass3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Size;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TableLayout;
import android.widget.TextView;
import android.graphics.Color;
import com.firebase.client.Firebase;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import androidx.annotation.NonNull;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.myAgeEducation.cbseClass3.maths.additions.AdditionStoryQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.arrangedigits.ArrangeDigitsQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.arrangenumbers.ArrangeNumbersQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.charts.BarChartImageGenerator;
import com.myAgeEducation.cbseClass3.maths.charts.BarChartQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.charts.tabularquestions.TableImageGenerator;
import com.myAgeEducation.cbseClass3.maths.charts.tabularquestions.TableQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.datetimecalendar.CalendarImageGenerator;
import com.myAgeEducation.cbseClass3.maths.datetimecalendar.CalendarQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.datetimecalendar.ClockImageGenerator;
import com.myAgeEducation.cbseClass3.maths.datetimecalendar.ClockQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.datetimecalendar.ClockTime;
import com.myAgeEducation.cbseClass3.maths.datetimecalendar.QuestionTemplate;
import com.myAgeEducation.cbseClass3.maths.datetimecalendar.TimeGenerator;
import com.myAgeEducation.cbseClass3.maths.divisions.facts.DivisionFactQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.divisions.facts.DivisionPictureImageGenerator;
import com.myAgeEducation.cbseClass3.maths.divisions.facts.DivisionPictureQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.divisions.story.DivisionStoryQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionAgeQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionChoiceGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionConceptQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionData;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionOfMeasurementQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionOfNumberQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionSeriesQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionStoryQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionTimeStoryQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionTrueFalseQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.FractionTypes;
import com.myAgeEducation.cbseClass3.maths.fractions.NumericFractionImageGenerator;
import com.myAgeEducation.cbseClass3.maths.fractions.PatternTypes;
import com.myAgeEducation.cbseClass3.maths.greatestsmallest.GreatestSmallestQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.measurement.MeasurementQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.missingvalue.MissingPlaceValueQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.money.MoneyQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.multiplication.MultiplicationStoryQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.numbercomparison.ComparisonSymbolQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.numbercomparison.NumberComparisonQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.numberorder.NumberOrderQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.numberword.NumberWordsQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.pattern.MonthPatternQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.pattern.NumberOrderingQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.pattern.NumberPatternQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.pictograph.PictographConceptQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.pictograph.PictographImageGenerator;
import com.myAgeEducation.cbseClass3.maths.pictograph.PictographQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.pattern.WeekdayPatternQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.placevalue.DigitPlaceValueQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.shapes.ShapePictureImageGenerator;
import com.myAgeEducation.cbseClass3.maths.shapes.ShapePictureQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.skipcounting.SkipCountingQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.standardform.StandardFormQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.subtractions.SubtractionFactQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.subtractions.SubtractionStoryQuestionGenerator;
import com.myAgeEducation.cbseClass3.maths.utils.ImageCodeParser;
import com.myAgeEducation.cbseClass3.maths.utils.ImageCodeType;
import com.myAgeEducation.cbsecommon.Question;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.ArrayList;
import java.util.Random;
import java.util.UUID;

import com.myAgeEducation.cbseClass3.maths.shapes.ShapeImageGenerator;
import com.myAgeEducation.cbseClass3.maths.shapes.ShapeQuestionGenerator;

public class QuestionPage extends Activity
{
	private RadioButton radioSelectedButton;
  	private Button buttonNext;
    private TableLayout tableLayout1;
  	private int _currentQuestionNumber;
	private Question _question;
	public static ArrayList<Question> QuestionList;
	private ArrayList<Question> revisionQuestions;
  	private String answer;
  	private int correctAnswerCount;
  	private int questionCount;
  	public int seconds = 0;
  	public int totalSeconds = 0;
  	public int minutes = 0;
  	public int hours = 0;
  	private String isRevision;
  	private final ArrayList<Integer> _usedNumbers = new ArrayList<Integer>();
	public ArrayList _questionNumbers = new ArrayList();
  	private SharedPreferences sharedPrefs;
  	private String reward = "";
  	private boolean _automaticallyMoveToNextQuestion = false;
	private boolean _isRandomQuestions = false;
  	private String rewardPoints = "";
	private InterstitialAd mInterstitialAd;
	private boolean _isRecoverMode;
	private String isExit;
	private Bundle _bundle;
    private int _questionIndex;
	private String _linkText;
	private TextView textViewCounter;
	private int counter;
	boolean _serverTimeRetrieved = false;
	String _lastAttemptTime;
	String _monthYear;
	int _scoreSavedIntermediately = 0;
	private final FractionQuestionGenerator fractionQuestionGenerator = new FractionQuestionGenerator();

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

	@Override
  	public void onCreate(Bundle savedInstanceState)
  	{
		super.onCreate(savedInstanceState);
		setContentView(R.layout.questionpage);
		_bundle = getIntent().getExtras();
		readBundle();
		if(!storeQuestionNumbers())
		{
			finish();
			return;
		}

		addInterstitialAd();
		addBannerAd();

		setTextViewProperties();
	
		sharedPrefs = PreferenceManager.getDefaultSharedPreferences(this);

    	_currentQuestionNumber = 1;
		correctAnswerCount = 0;
		counter = 61;

		revisionQuestions = new ArrayList<>();

		displayInitialScore();

		if(isExit.equalsIgnoreCase("true"))
		{
			finish();
		}
	
		displayScore();

		buttonNext = findViewById(R.id.buttonNext);
        tableLayout1 = findViewById(R.id.tableLayout1);
		textViewCounter = findViewById(R.id.textViewCounter);

    	setQuestionTextColor();

		buttonNext.setEnabled(false);
		HideButtonNext();

		if(sharedPrefs.getBoolean("random_questions", true))
		{
			_isRandomQuestions = true;
		}

		if(isRevision.equals("true"))
		{
			_isRandomQuestions = false;
			QuestionList = (ArrayList<Question>)Util.revisionQuestions.clone();
		}

		if(_isRandomQuestions)
		{
			try {
				_questionIndex = getRandomQuestionNumber();
				_usedNumbers.add(_questionIndex);
			}
			catch(Exception e)
			{
                Util.displayAlert("Questions could not be retrieved, please try again", "Error", QuestionPage.this);
				finish();
			}
		}
		else
		{
			_questionIndex = 0;
		}

		_question = QuestionList.get(_questionIndex); // getting the first question
		setControlTexts(_question);
    
    	if(questionCount == 1)
    	{
            buttonNext.setText(R.string.submit);
    	}

		addTimer();

      	if(sharedPrefs.getBoolean("move_to_next_question", false))
		{
			_automaticallyMoveToNextQuestion = true;
			tableLayout1.setVisibility(View.INVISIBLE);
		}

		setActivityTitle();
		addButtonListener();
		addRadioButtonListener();
		setRandomBackgroundForOptions();
  	}

	private boolean storeQuestionNumbers()
	{
		Util.forLogD = "";
		_questionNumbers.clear();
		if(QuestionList == null)
		{
			return false;
		}
		for(int i = 0; i < QuestionList.size(); i++)
		{
			_questionNumbers.add(i);
		}
		return true;
	}

	private void displayScore()
	{
		TextView tvScore = findViewById(R.id.textViewScore);
		if(!sharedPrefs.getBoolean("score_with_every_question", true))
		{
			tvScore.setVisibility(View.GONE);
		}
	}

	private void setTextViewProperties()
	{
		TextView tv = findViewById(R.id.textViewQuestionNumber);
		tv.setTextColor(Color.WHITE);
		tv.setBackgroundColor(Color.DKGRAY);

		tv = findViewById(R.id.textViewTimer);
		tv.setTextColor(Color.WHITE);
		tv.setBackgroundColor(Color.DKGRAY);

		TextView tvScore = findViewById(R.id.textViewScore);
		tvScore.setTextColor(Color.WHITE);
		tvScore.setBackgroundColor(Color.DKGRAY);

		tv = findViewById(R.id.textViewSubject);
		tv.setTextColor(Color.WHITE);
		tv.setBackgroundColor(Color.DKGRAY);
	}

	private void setQuestionTextColor()
	{
		TextView textView = findViewById(R.id.textViewQuestion);

		if(isRevision.equals("true"))
		{
			textView.setTextColor(Color.RED);
		}
		else
		{
			textView.setTextColor(Color.BLUE);
		}
	}

	private void setActivityTitle()
	{
		String title = getTitle().toString();
		setTitle(title + " - " + Util.Subject);

		if(isRevision.equals("true"))
		{
			title = getTitle().toString();
			setTitle(title + " (Revision)");
		}

		String subject;
		if(Util.Subject.equalsIgnoreCase("cs"))
		{
			subject = "Computers";
		}
		else if(Util.Subject.equalsIgnoreCase("evs"))
		{
			subject = "Science";
		}
		else
		{
			subject = Util.Subject;
		}

		((TextView) findViewById(R.id.textViewSubject)).setText("Subject: " + subject);

		/*if(Util.Android_id.equalsIgnoreCase("6d692d322d2df2fb") || Util.Android_id.equalsIgnoreCase("e64b49e28d3e849c")) {
			displayQuestionSetAndQuestionNumber();
		}
		else
		{
			((TextView) findViewById(R.id.textViewSubject)).setText("Subject: " + subject);
		}*/
	}

	private void displayInitialScore()
	{
		TextView tvScore = findViewById(R.id.textViewScore);
		if(_isRecoverMode)
		{
			int lastScore = _bundle.getInt("last_score");
			//tvScore.setText("Score: " + String.valueOf(lastScore) + "/" + String.valueOf(questionCount));
			tvScore.setText(getString(R.string.score_format, lastScore, questionCount));
		}
		else
		{
			//tvScore.setText("Score: 0/" + questionCount);
			tvScore.setText(getString(R.string.score_format, 0, questionCount));

		}
	}

	private void readBundle()
	{
		Bundle bundle = getIntent().getExtras();
        assert bundle != null;
        questionCount = bundle.getInt("questionCount");
		isRevision = bundle.getString("isRevision");
		isExit = bundle.getString("isExit");
		reward = bundle.getString("reward");
		rewardPoints = bundle.getString("points");
		_isRecoverMode = bundle.getBoolean("recover_mode");
        //String _questionSet = bundle.getString("question_set");
	}

	private void addBannerAd()
	{
		AdView mAdView = findViewById(R.id.adView);
		AdRequest adRequest = new AdRequest.Builder()
				.build();
		mAdView.loadAd(adRequest);
	}

	private void addInterstitialAd()
	{
		AdRequest adRequest = new AdRequest.Builder().build();

		String adUnitId;
		if(Util.isReleaseVersion)
		{
			adUnitId = Util.AdMobInterstitialAdUnitId;
		}
		else
		{
			adUnitId = Util.AdMobInterstitialAdUnitDummyId;
		}

		InterstitialAd.load(this, adUnitId, adRequest,
				new InterstitialAdLoadCallback() {
					@Override
					public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
						mInterstitialAd = interstitialAd;
						mInterstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
							@Override
							public void onAdDismissedFullScreenContent() {
								mInterstitialAd = null;
								Util.isFullPageAdDisplayed = false;
							}

							@Override
							public void onAdShowedFullScreenContent() {
								Util.isFullPageAdDisplayed = true;
							}
						});
					}

					@Override
					public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
						mInterstitialAd = null;
					}
				});
	}

	private void showInterstitialAdAd()
	{
		if (mInterstitialAd != null)
		{
			mInterstitialAd.show(this);
		}
	}

  public void displayAlertBox(String message)
	{
		if(!QuestionPage.this.isFinishing()) {
			Util.displayAlert(message, "Error - Question Page", QuestionPage.this);
		}
	}

    public void displayAlertWithOkCancel(String message, String title, Context context) {
        AlertDialog.Builder alert = new AlertDialog.Builder(context);
        alert.setMessage(message);
        alert.setTitle(title);
        alert.setPositiveButton("Yes", null);
        alert.setCancelable(true);

        alert.setPositiveButton("Yes", (dialog, which) -> {

            clearState(); // Test is completed. so remove the saved state
            openTestReportActivity();
            finish();
            showInterstitialAdAd();
        });

        alert.setNegativeButton("No",null);
        alert.create().show();
    }

    private void DisplayTime(int seconds)
	{
		int minutes = seconds / 60;
		int second = seconds % 60;
		int hours = minutes / 60;
		minutes = minutes %60;

		String elapsedTime;
		TextView textView = findViewById(R.id.textViewTimer);
		elapsedTime = String.format("%02d", hours) + ":" + String.format("%02d", minutes) + ":" + String.format("%02d", second) + " ";
		textView.setText(elapsedTime);
	}
  
  public void addTimer()
  {
	  final Timer timer = new Timer();
	  timer.schedule(new TimerTask() {
		  @Override
		  public void run() {
			  runOnUiThread(() -> {
                  DisplayTime(seconds);

                  if(!Util.isFullPageAdDisplayed) {
                      seconds += 1;
                  }

                  if(Util.IsContestTest)
                  {
                      if(Util.TestTimeOut * 60 - seconds <= 60)
                      {
                          if(counter > 0) {
                              counter = counter - 1;
                          }
                          textViewCounter.setVisibility(View.VISIBLE);
                          textViewCounter.setText(String.valueOf(counter));
                      }
                      //time is up, display timeout message and auto submit
                      if(seconds >= Util.TestTimeOut * 60) {
                          //time out has happened for the test
                          timer.cancel();
                          EnableAnswers(false);
                          textViewCounter.setVisibility(View.GONE);

                          showTimeOutMessage();
                          findViewById(R.id.imageView1).setVisibility(View.INVISIBLE);
                          ShowSubmitButton();
                          submitTest(); //auto submit test
                      }
                  }
              });
		  }
	  }, 0, 1000);
  }

  private void showTimeOutMessage()
  {
	  findViewById(R.id.textViewTimeOut).setVisibility(View.VISIBLE);
  }

	private Bitmap loadBitmapFromBase64Encoding(String imageData)
	{
		imageData = imageData.replace("data:image/png;base64,",""); // introduced in Release 1.19
		byte[] decodedString = Base64.decode(imageData, Base64.DEFAULT);
		return BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
	}

	private void showAllOptions()
	{
		findViewById(R.id.radio_option1).setVisibility(View.VISIBLE);
		findViewById(R.id.radio_option2).setVisibility(View.VISIBLE);
		findViewById(R.id.radio_option3).setVisibility(View.VISIBLE);
		findViewById(R.id.radio_option4).setVisibility(View.VISIBLE);
	}

	private void setRandomBackgroundForOptions()
	{
		int[] backgrounds = {
				R.drawable.bg_gradient_blue_purple_pill,
				R.drawable.bg_gradient_gold_orange_pill,
				R.drawable.bg_gradient_red_pill,
				R.drawable.bg_gradient_teal_pill,
		};

		int index = new Random().nextInt(backgrounds.length);
		findViewById(R.id.radio_option1).setBackgroundResource(backgrounds[index]);
		findViewById(R.id.radio_option2).setBackgroundResource(backgrounds[index]);
		findViewById(R.id.radio_option3).setBackgroundResource(backgrounds[index]);
		findViewById(R.id.radio_option4).setBackgroundResource(backgrounds[index]);
	}

	private void setImageForQuestion(String imageData)
	{
		int IMAGE_WIDTH = 600;
		ImageView img = findViewById(R.id.imageView1);
		img.setVisibility(View.INVISIBLE);

		if(imageData == null)
		{
			imageData = "";
		}

		Map<String, String> values = ImageCodeParser.parse(imageData);

        if (Objects.equals(values.get("TYPE"), ImageCodeType.DIVISION)) {
			Bitmap bitmap = DivisionPictureImageGenerator.generate(imageData);
			img.setImageBitmap(bitmap);
			img.setVisibility(View.VISIBLE);
			setImageViewWidth(img,bitmap.getWidth());
        }

		else if(imageData.contains("SHP_"))
		{
			Bitmap bitmap = ShapePictureImageGenerator.generate(imageData);
			setImageViewWidth(img, bitmap.getWidth());
			img.setImageBitmap(bitmap);

			img.post(() -> {
				Log.d("NKG", "Bitmap = "
						+ bitmap.getWidth() + " x "
						+ bitmap.getHeight());

				Log.d("NKG_IMAGE", "ImageView = "
						+ img.getWidth() + " x "
						+ img.getHeight());
			});

			img.setVisibility(View.VISIBLE);
		}

		else if(imageData.contains("BARCHART_"))
		{
			Bitmap bitmap = BarChartImageGenerator.generate(imageData);
			img.setImageBitmap(bitmap);
			img.setVisibility(View.VISIBLE);
			setImageViewWidth(img,bitmap.getWidth());
		}
		else if(imageData.contains("TABLE_"))
		{
			Bitmap bitmap = TableImageGenerator.generate(imageData);
			img.setImageBitmap(bitmap);
			img.setVisibility(View.VISIBLE);
			setImageViewWidth(img,bitmap.getWidth());
		}
		else if(imageData.contains("PICTOGRAPH_"))
		{
			Bitmap bitmap = PictographImageGenerator.generate(this, imageData);
			img.setImageBitmap(bitmap);
			img.setVisibility(View.VISIBLE);
			setImageViewWidth(img,bitmap.getWidth());
		}

		else if(imageData.contains("SHAPE_"))
		{
			Bitmap bitmap = ShapeImageGenerator.generate(imageData);
			img.setImageBitmap(bitmap);
			img.setVisibility(View.VISIBLE);
			setImageViewWidth(img,bitmap.getWidth());
		}

		else if(imageData.contains("use_fraction_generator_code"))
		{
			String[] parts = imageData.split(";");
			int denominator = Integer.parseInt(parts[1].split("_")[0]);
			int numerator = Integer.parseInt(parts[1].split("_")[1]);
			FractionGenerator.FractionShape fractionShape = FractionGenerator.FractionShape.valueOf(parts[1].split("_")[2]);
			FractionGenerator.FractionTheme fractionTheme = FractionGenerator.FractionTheme.valueOf(parts[1].split("_")[3]);
			int variation = Integer.parseInt(parts[1].split("_")[4]);
			FractionData fraction = new FractionData(numerator, denominator, fractionShape, fractionTheme, variation);

			img.setImageDrawable(null);
			Bitmap bitmap = FractionGenerator.generateFraction(600,600, fraction);
			img.setImageBitmap(bitmap);
			img.setVisibility(View.VISIBLE);
			setImageViewWidth(img,bitmap.getWidth());
		}
		else if(imageData.contains("NUMERICFRACTION_"))
		{
			Bitmap bitmap  = NumericFractionImageGenerator.generate(imageData);
			img.setImageDrawable(null);
			img.setImageBitmap(bitmap);
			img.setVisibility(View.VISIBLE);
			setImageViewWidth(img,bitmap.getWidth());
		}

		else if(imageData.contains("use_clock_generator_code"))
		{
			//if the question JSON contains something like this: use_clock_generator_code;2_40
			String[] parts = imageData.split(";");
			int hours = Integer.parseInt(parts[1].split("_")[0]);
			int minute = Integer.parseInt(parts[1].split("_")[1]);
			img.setImageDrawable(null);
			img.setImageBitmap(ClockImageGenerator.generateClock(hours, minute, IMAGE_WIDTH, Util.BackgroundTheme.RANDOM));
			img.setVisibility(View.VISIBLE);
			setImageViewWidth(img,IMAGE_WIDTH);
		}

		else if(imageData.contains("use_calendar_generator_code"))
		{
			String[] parts = imageData.split(";");
			int month = Integer.parseInt(parts[1].split("_")[0]);
			int year = Integer.parseInt(parts[1].split("_")[1]);
			img.setImageDrawable(null);

			Bitmap bitmap = CalendarImageGenerator.generateCalendar(year,month - 1, 900);
			img.setImageBitmap(bitmap);
			img.setVisibility(View.VISIBLE);
			setImageViewWidth(img,bitmap.getWidth());
		}

		else if(imageData.contains("use_fraction_choice_generator_code"))
		{
			FractionData[] fractions = FractionChoiceGenerator.parseImageCode(imageData);

			Bitmap bitmap = FractionChoiceGenerator.generateCompositeBitmap(900,900,fractions);

			img.setImageDrawable(null);
			img.setImageBitmap(bitmap);
			img.setVisibility(View.VISIBLE);

			ViewGroup.LayoutParams params = img.getLayoutParams();
			params.width = 900;
			params.height = 900;
			img.setLayoutParams(params);
		}

		else if(imageData.length() < 40) {
			//if there is file in the app asset
			String[] imageParameters = imageData.split(";");
			String resourceName = imageParameters[0];
			Size size;
			if(imageParameters.length > 2 )
			{
				try {
					int width = Integer.parseInt(imageParameters[1]);
					setImageViewWidth(img,width);
				}
				catch(NumberFormatException ignored)
				{

				}
			}
			else {
				if(Util.Subject.equalsIgnoreCase("maths"))
				{
					resourceName = MATH_IMAGES[RANDOM.nextInt(IMAGES.length)];
					//setImageViewWidth(img, 100);
				}
				else
				{
					resourceName = IMAGES[RANDOM.nextInt(IMAGES.length)];
					//setImageViewWidth(img, 300);
				}
			}
			int resourceIdentifier = getResources().getIdentifier(resourceName, "drawable", getPackageName());

			if(resourceIdentifier != 0)
			{
				size = getDrawableSize(this, resourceName);
				img.setImageResource(resourceIdentifier);
   		        img.setVisibility(View.VISIBLE);

				float factor = (float) IMAGE_WIDTH / size.getWidth();
				int width = (int) (size.getWidth() * factor);
				int height = (int)(size.getHeight() * factor);
				setImageViewWidthHeight(img, width/2, height/2, 20);
			}
		}
		else {
			// if the JSON contains base64 code
			Bitmap bitmap = loadBitmapFromBase64Encoding(imageData);
			img.setImageBitmap(bitmap);
			img.setVisibility(View.VISIBLE);
			setImageViewWidth(img,bitmap.getWidth());
		}
	}

    private void setImageViewWidthHeight(ImageView img, int width, int height, int top)
	{
		ViewGroup.LayoutParams params = img.getLayoutParams();
		params.width = width;
		params.height = height;
		img.setLayoutParams(params);
		img.setTop(top);
	}

	private void setImageViewWidth(ImageView img, int bitmapWidth)
	{
		//int availableWidth = getResources().getDisplayMetrics().widthPixels - 30;
		int availableWidth =
				getResources().getDisplayMetrics().widthPixels
						- (int)(16 * getResources().getDisplayMetrics().density);
		ViewGroup.LayoutParams params = img.getLayoutParams();
		params.width = Math.min(bitmapWidth, availableWidth);
		params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
		img.setLayoutParams(params);
	}

	public Size getDrawableSize(Context context, String drawableName) {
		int resId = context.getResources().getIdentifier(drawableName,"drawable",context.getPackageName());
		BitmapFactory.Options options = new BitmapFactory.Options();
		options.inJustDecodeBounds = true;
		BitmapFactory.decodeResource(context.getResources(),resId,options);
		return new Size(options.outWidth, options.outHeight);
	}

	private static final Random RANDOM = new Random();

	private void setSupportiveText(String supportiveText)
	{
		findViewById(R.id.textViewSupportiveText).setVisibility(View.INVISIBLE);

		if(supportiveText == null)
		{
			return;
		}
		((TextView)findViewById(R.id.textViewSupportiveText)).setText(supportiveText);
		findViewById(R.id.textViewSupportiveText).setVisibility(View.VISIBLE);
	}

	private void setOptions(Question question)
	{
		String option1 = question.getOption1();
		String option2 = question.getOption2();
		String option3 = question.getOption3();
		String option4 = question.getOption4();

		// if 3rd and 4th option is empty, we do not shuffle the options, so setting the first option as first
		if(option3 == null && option4 == null)
		{
			((RadioButton)findViewById(R.id.radio_option1)).setText(option1);
			((RadioButton)findViewById(R.id.radio_option2)).setText(option2);

			findViewById(R.id.radio_option3).setVisibility(View.GONE);
			findViewById(R.id.radio_option4).setVisibility(View.GONE);
		}
		else if(option4 == null)
		{
			((RadioButton)findViewById(R.id.radio_option1)).setText(option1);
			((RadioButton)findViewById(R.id.radio_option2)).setText(option2);
			((RadioButton)findViewById(R.id.radio_option3)).setText(option3);
			findViewById(R.id.radio_option4).setVisibility(View.GONE);
		}
		else
		{
			Random r = new Random();
			int random = r.nextInt(4) + 1; //Generate a random no. from 1 to 4 to shuffle the options

			switch(random)
			{
				case 1:
					((RadioButton)findViewById(R.id.radio_option1)).setText(option1);
					((RadioButton)findViewById(R.id.radio_option2)).setText(option2);
					((RadioButton)findViewById(R.id.radio_option3)).setText(option3);
					((RadioButton)findViewById(R.id.radio_option4)).setText(option4);
					break;

				case 2:
					((RadioButton)findViewById(R.id.radio_option1)).setText(option2);
					((RadioButton)findViewById(R.id.radio_option2)).setText(option3);
					((RadioButton)findViewById(R.id.radio_option3)).setText(option4);
					((RadioButton)findViewById(R.id.radio_option4)).setText(option1);
					break;

				case 3:
					((RadioButton)findViewById(R.id.radio_option1)).setText(option3);
					((RadioButton)findViewById(R.id.radio_option2)).setText(option4);
					((RadioButton)findViewById(R.id.radio_option3)).setText(option1);
					((RadioButton)findViewById(R.id.radio_option4)).setText(option2);
					break;

				case 4:
					((RadioButton)findViewById(R.id.radio_option1)).setText(option4);
					((RadioButton)findViewById(R.id.radio_option2)).setText(option1);
					((RadioButton)findViewById(R.id.radio_option3)).setText(option2);
					((RadioButton)findViewById(R.id.radio_option4)).setText(option3);
					break;

				default:
					break;
			}
		}
	}

	private void setQuestionForChapterOne(Question question)
	{
		int randomType = RANDOM.nextInt(11);
		switch(randomType)
		{
			case 0:
				question.setQuestion("skip_counting_type");
				break;

			case 1:
				question.setQuestion("number_word_type");
				break;

			case 2:
				question.setQuestion("number_order_type");
				break;

			case 3:
				question.setQuestion("number_ordering_type");
				break;

			case 4:
				question.setQuestion("arrange_digits_type");
				break;

			case 5:
				question.setQuestion("place_value_type");
				break;

			case 6:
				question.setQuestion("number_in_standard_form_type");
				break;

			case 7:
				question.setQuestion("smallest_greatest_type");
				break;

			case 8:
				question.setQuestion("missing_place_value_type");
				break;

			case 9:
				question.setQuestion("number_comparison_type");
				break;

			case 10:
				question.setQuestion("arrange_number_type");
				break;
		}
	}

	private void setQuestionForChapterSix(Question question)
	{
		int randomNumber;
		randomNumber = RANDOM.nextInt(100);
		if(randomNumber < 15)
		{
			question.setQuestion("division_picture_type");
		}
		else {
			question.setQuestion("division_type");
		}
	}

	private void setQuestionTypeByChapter(Question question)
	{
		int randomNumber;
		int chapterNumber = question.getChapter();
		switch (chapterNumber)
		{
			case 1:
				setQuestionForChapterOne(question);
				break;

			case 2:
				question.setQuestion("addition_story_type");
				break;

			case 3:
				question.setQuestion("subtraction_type");
				break;

			case 4:
				question.setQuestion("multiplication_type");
				break;

			case 5:
			case 6:
				setQuestionForChapterSix(question);
				break;

			case 7:
				question.setQuestion("fraction_type");
				break;

			case 8:
				randomNumber = RANDOM.nextInt(100);
				if(randomNumber < 15) //15%
				{
					question.setQuestion("pattern_type");

				}
				else if(randomNumber < 80) //65%
				{
					question.setQuestion("shape_type");
				}
				else //rest 20%
				{
					question.setQuestion("shape_count_type");
				}
				break;

			case 9:
				question.setQuestion("measurement_type");
				break;

			case 10:
				if(RANDOM.nextBoolean()) {
					question.setQuestion("generate_this_question_calendar_type");
				}
				else {
					question.setQuestion("clock_type");
				}
				break;

			case 11:
				question.setQuestion("money_type");
				break;

			case 12:
				question.setQuestion("data_handling_type");
				break;
		}

	}

	private static Question setQuestionForSubtractionType()
	{
		if(RANDOM.nextBoolean()) {
			return SubtractionStoryQuestionGenerator.generateQuestion();
		}
		else {
			return SubtractionFactQuestionGenerator.generateQuestion();
		}
	}

	private static Question setQuestionForDivisionType()
	{
		int number = RANDOM.nextInt(100);
		if(number < 10)
		{
			return DivisionPictureQuestionGenerator.generateQuestion();
		}
		else if(number < 30)
		{
			return DivisionFactQuestionGenerator.generateQuestion();
		}
		else {
			return DivisionStoryQuestionGenerator.generateQuestion();
		}
	}

	private static Question setQuestionForPatternType()
	{
		PatternTypes[] types = PatternTypes.values();
		PatternTypes type = types[RANDOM.nextInt(types.length)];
		switch(type)
		{
			case NUMBER_PATTERN:
				return NumberPatternQuestionGenerator.generateQuestion();

			case WEEKDAY_PATTERN:
				return WeekdayPatternQuestionGenerator.generateQuestion();

            default:
				return MonthPatternQuestionGenerator.generateQuestion();
		}
	}

	private static Question setQuestionForFractionType()
	{
		FractionTypes[] types = FractionTypes.values();
		FractionTypes type = types[RANDOM.nextInt(types.length)];

		switch(type)
		{
			case FRACTION_SERIES:
				return FractionSeriesQuestionGenerator.generateQuestion();

			case STORY_TYPE:
				return FractionStoryQuestionGenerator.generateRemainingQuestion();

			case FRACTION_WITH_AGE:
				return FractionAgeQuestionGenerator.generateQuestion();

			case FRACTION_OF_NUMBER:
				return FractionOfNumberQuestionGenerator.generateQuestion();

			case FRACTION_OF_MEASUREMENT_DATA:
				return FractionOfMeasurementQuestionGenerator.generateQuestion();

			case FRACTION_TIME_STORY:
				return FractionTimeStoryQuestionGenerator.generateQuestion();

			case FRACTION_TRUE_FALSE:
				return FractionTrueFalseQuestionGenerator.generateQuestion();

			case FRACTION_CONCEPTS:
				return FractionConceptQuestionGenerator.generateQuestion();

			default:
				return FractionQuestionGenerator.generateQuestion();
		}
	}

	private Question setQuestionForDataHandlingType()
	{
		int number = RANDOM.nextInt(100);
		if (number < 5) // 5% of concept questions and rest of them are pictograph questions
		{
			return PictographConceptQuestionGenerator.generateQuestion();
		}
		else if(number < 20) //20% table type
		{
			return TableQuestionGenerator.generateQuestion();
		}
		else if(number < 40) // 20% bar chart type
		{
			return BarChartQuestionGenerator.generateQuestion();
		}
		else //60% pictograph questions
		{
			return PictographQuestionGenerator.generateQuestion();
		}
	}

  public void setControlTexts(Question question)
  {
	  showAllOptions();
	  _linkText = "";

	  if(Util.Subject.equals("maths"))
	  {
          setQuestionTypeByChapter(question);
      }

	  if(question.getQuestion().contains("barchart_type"))
	  {
		  question = BarChartQuestionGenerator.generateQuestion();
	  }
	  else if(question.getQuestion().contains("shape_count_type"))
	  {
		  question = ShapePictureQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("division_picture_type"))
	  {
		  question = DivisionPictureQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("subtraction_type"))
	  {
		  question = setQuestionForSubtractionType();
	  }

	  else if(question.getQuestion().contains("division_type"))
	  {
		  question = setQuestionForDivisionType();
	  }

	  else if(question.getQuestion().contains("addition_story_type"))
	  {
		  question = AdditionStoryQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("multiplication_type"))
	  {
		  question = MultiplicationStoryQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("arrange_number_type"))
	  {
		  question = ArrangeNumbersQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("clock_type"))
	  {
		  question = ClockQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("missing_place_value_type"))
	  {
		  question = MissingPlaceValueQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("number_comparison_type"))
	  {
		  if (RANDOM.nextBoolean())
		  {
			  question = NumberComparisonQuestionGenerator.generateQuestion();
		  }
		 else {
			  question = ComparisonSymbolQuestionGenerator.generateQuestion();
		  }
	  }

	  else if(question.getQuestion().contains("smallest_greatest_type"))
	  {
		  question = GreatestSmallestQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("place_value_type"))
	  {
		  question = DigitPlaceValueQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("number_in_standard_form_type"))
	  {
		  question = StandardFormQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("number_ordering_type"))
	  {
		  question = NumberOrderingQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("money_type"))
	  {
		  question = MoneyQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("number_order_type"))
	  {
		  question = NumberOrderQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("arrange_digits_type"))
	  {
		  question = ArrangeDigitsQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("number_word_type"))
	  {
		  question = NumberWordsQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("skip_counting_type"))
	  {
		  question = SkipCountingQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("table_type"))
	  {
		  question = TableQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("pattern_type"))
	  {
		  question = setQuestionForPatternType();
	  }

	  else if(question.getQuestion().contains("measurement_type"))
	  {
		  question = MeasurementQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("shape_type"))
	  {
		  question = ShapeQuestionGenerator.generateQuestion();
	  }

	  else if(question.getQuestion().contains("fraction_type")) {
		  question = setQuestionForFractionType();
	  }

	  else if(question.getQuestion().contains("pictograph_type") || question.getQuestion().contains("data_handling_type"))
	  {
		 question = setQuestionForDataHandlingType();
	  }

	  else if(question.getQuestion().contains("calendar_type"))
	  {
		  question = CalendarQuestionGenerator.generateQuestion();
	  }

	  else if(question.getImage() != null) {
		  if (question.getImage().contains("use_clock_generator_code")) {
			  question = ClockQuestionGenerator.generateQuestion();
		  }
	  }

	  _question = question;

	  String questionImage = question.getImage();
	  String supportiveText = question.getSupportiveText();

	  if (question.getSupportiveText() != null && !question.getSupportiveText().isEmpty()) {
		  setSupportiveText(supportiveText);
		  findViewById(R.id.imageView1).setVisibility(View.INVISIBLE);
	  } else {
		  setImageForQuestion(questionImage);
		  findViewById(R.id.textViewSupportiveText).setVisibility(View.INVISIBLE);
	  }

	  if(TextUtils.isEmpty(questionImage) && TextUtils.isEmpty(supportiveText) && _currentQuestionNumber < 5)
	  {
			displayAdImage();
	  }

	  TextView textViewQNum;

	  textViewQNum = findViewById(R.id.textViewQuestionNumber);
	  String myString = " Question " + _currentQuestionNumber + " of " + questionCount;
	  textViewQNum.setText(myString);
	    
	    // Set the Question
	  TextView textView;
	  textView = findViewById(R.id.textViewQuestion);
	  String questionText = question.getQuestion();

	  textView.setText(questionText);
	  setOptions(question);
	    
	    answer = question.getAnswer();
  }

	private void displayAdImage()
	{
		if(Util.adData == null)
		{
			return;
		}

		if(Util.adData.getImage() == null)
		{
			return;
		}

		ImageView img = findViewById(R.id.imageView1);
		if (!Util.adData.getImage().isEmpty()) {
			img.setImageBitmap(loadBitmapFromBase64Encoding(Util.adData.getImage()));
			img.setVisibility(View.VISIBLE);
			_linkText = Util.adData.getLinkText();
		}
	}

  public void SetAnswerFeedback()
  {
	  boolean isAnsCorrect = radioSelectedButton.getText().equals(answer);
	  
	  if(isAnsCorrect)
	  {
		  correctAnswerCount++;
		  if(Util.IsContestTest)
		  {
		  		// save only if the correctAnswerCount has increased since the last save
			    // to avoid unnecessary trip to the database
		  		if(_scoreSavedIntermediately < correctAnswerCount) {
					_scoreSavedIntermediately = correctAnswerCount;
		  			intermediateSave();
				}
		  }
		  findViewById(R.id.imageViewRight).setVisibility(View.VISIBLE);
	  }
	  else
	  {
		  revisionQuestions.add(_question);
		  findViewById(R.id.imageViewWrong).setVisibility(View.VISIBLE);
	  }

      TextView tv = findViewById(R.id.textViewScore);
	  tv.setText(getString(R.string.score_format, correctAnswerCount, questionCount));
  }
  
  public void EnableAnswers(boolean val)
  {
	  RadioButton button = findViewById(R.id.radio_option1);
      button.setEnabled(val);

      button = findViewById(R.id.radio_option2);
      button.setEnabled(val);

      button = findViewById(R.id.radio_option3);
      button.setEnabled(val);

      button = findViewById(R.id.radio_option4);
      button.setEnabled(val);

	  findViewById(R.id.imageViewRight).setVisibility(View.INVISIBLE);
	  findViewById(R.id.imageViewWrong).setVisibility(View.INVISIBLE);
  }

    private void ShowSubmitButton()
    {
		tableLayout1.setVisibility(View.VISIBLE);
		Button buttonSubmit = findViewById(R.id.buttonNext);
		buttonSubmit.setText(R.string.submit);

		Button exitButton = findViewById(R.id.buttonExitTest);
		exitButton.setEnabled(false);
		exitButton.setBackgroundColor(Color.DKGRAY);
    }

  private void WhenAnswerSelected()
  {
      try {
          EnableAnswers(false);
          SetAnswerFeedback();
          buttonNext.setEnabled(true);
		  buttonNext.setVisibility(View.VISIBLE);
		  tableLayout1.setVisibility(View.VISIBLE);

          if (_currentQuestionNumber == questionCount)
		  {
              ShowSubmitButton();
          }
		  else
		  {
              if (_automaticallyMoveToNextQuestion)
			  {
                  moveToNextQuestion();
                  EnableAnswers(true);
              }
          }
      }
      catch(Exception e)
      {
          displayAlertBox("ERROR-5319: " + e.getMessage());
      }
  }

  /*public void addRadioButtonListener(){
	  RadioButton b = findViewById(R.id.radio_option1);
	  b.setOnClickListener(v -> {
          RadioButton b1 = findViewById(R.id.radio_option1);
          if(b1.isChecked())
          {
			radioSelectedButton = findViewById(R.id.radio_option1);
			WhenAnswerSelected();
          }
      });
	  
	  b = findViewById(R.id.radio_option2);
	  b.setOnClickListener(v -> {

          RadioButton b2 = findViewById(R.id.radio_option2);
          if(b2.isChecked())
          {
              radioSelectedButton = findViewById(R.id.radio_option2);
              WhenAnswerSelected();
          }
      });
	  
	  b = findViewById(R.id.radio_option3);
	  b.setOnClickListener(v -> {
          RadioButton b3 = findViewById(R.id.radio_option3);
          if(b3.isChecked())
          {
              radioSelectedButton = findViewById(R.id.radio_option3);
			  WhenAnswerSelected();
          }
      });
	  
	  b = findViewById(R.id.radio_option4);
	  b.setOnClickListener(v -> {
          RadioButton b4 = findViewById(R.id.radio_option4);
          if (b4.isChecked()) {
              radioSelectedButton = findViewById(R.id.radio_option4);
              WhenAnswerSelected();
          }
      });
  }*/

	public void addRadioButtonListener() {
		View.OnClickListener listener = v -> {
			RadioButton button = (RadioButton) v;

			if (button.isChecked()) {
				radioSelectedButton = button;
				WhenAnswerSelected();
			}
		};

		findViewById(R.id.radio_option1).setOnClickListener(listener);
		findViewById(R.id.radio_option2).setOnClickListener(listener);
		findViewById(R.id.radio_option3).setOnClickListener(listener);
		findViewById(R.id.radio_option4).setOnClickListener(listener);
	}

    private void HideButtonNext()
	{
        tableLayout1.setVisibility(View.GONE);
	}

  public void moveToNextQuestion()
  {
	  HideButtonNext();

	  try
	  {
          if (_currentQuestionNumber <= questionCount)
		  {
              if (_isRandomQuestions)
			  {
				  try {
					  _questionIndex = getRandomQuestionNumber();
					  _usedNumbers.add(_questionIndex);
				  }
				  catch(Exception e)
				  {
                      Util.displayAlert("Questions could not be retrieved, please try again","Error", QuestionPage.this);
					  finish();
				  }
              }
			  else
			  {
				  _questionIndex = _currentQuestionNumber;
              }

			  _question = QuestionList.get(_questionIndex);
              _currentQuestionNumber++;
			  setControlTexts(_question);

              EnableAnswers(true);

              RadioButton b = findViewById(R.id.radio_option1);
              b.setChecked(false);

              b = findViewById(R.id.radio_option2);
              b.setChecked(false);

              b = findViewById(R.id.radio_option3);
              b.setChecked(false);

              b = findViewById(R.id.radio_option4);
              b.setChecked(false);
              buttonNext.setEnabled(false);
		  }
      }
      catch (Exception e)
      {
          displayAlertBox("ERROR-5320: " + e.getMessage());
      }
  }

	private void submitTest()
	{
		clearState(); // Test is completed. so remove the saved state
		openTestReportActivity();
		finish();
		showInterstitialAdAd();
	}

	private void writeSingleStringValueToCloud(String nodePath, String nodeChild, String nodeValue)
	{
		Firebase.goOnline();
		Firebase ref = new Firebase(nodePath);
		Firebase childRef = ref.child(nodeChild);
		childRef.setValue(nodeValue);
	}

	private void writeSingleIntegerValueToCloud(String nodePath, String nodeChild, int nodeValue)
	{
		Firebase.goOnline();
		Firebase ref = new Firebase(nodePath);
		Firebase childRef = ref.child(nodeChild);
		childRef.setValue(nodeValue);
	}

	private void intermediateSave()
	{
		Firebase.goOnline();

		if(_serverTimeRetrieved)
		{
			String nodePath = Util.ContestClassRoot + "/" + _monthYear + "/contest_details_users/" + Util.UserUid + "/" + Util.Subject;
			writeSingleIntegerValueToCloud(nodePath, "lastAttemptScore", correctAnswerCount);
			writeSingleStringValueToCloud(nodePath, "lastAttemptTime", _lastAttemptTime);
			int attemptNumber = ((PojoTestAttemptDetails) Util.SubjectTestAttemptDetailsMaps.get(Util.Subject)).getAttempts() + 1;
			writeSingleIntegerValueToCloud(nodePath, "attempts", attemptNumber);
			String attemptCountScore = "attempt" + String.valueOf(attemptNumber) + "Score";
			writeSingleIntegerValueToCloud(nodePath, attemptCountScore, correctAnswerCount);
		}
		else {

			Log.d("Server_Time", "Getting Server Time");
			DatabaseReference offsetRef = FirebaseDatabase.getInstance().getReference(".info/serverTimeOffset");
			offsetRef.addValueEventListener(new ValueEventListener() {
				@Override
				public void onDataChange(@NonNull DataSnapshot snapshot) {
					Firebase.goOffline();
					_serverTimeRetrieved = true;
					double offset = snapshot.getValue(Double.class);
					Util.ServerTime = System.currentTimeMillis() + offset;

					SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy HH:mm");
					SimpleDateFormat monthYear = new SimpleDateFormat("MMM-yyyy");
					long temp = (Util.ServerTime).longValue();
					Date resultdate = new Date(temp);
					Log.d("Server_Time", sdf.format(resultdate));
					_lastAttemptTime = sdf.format(resultdate);
					_monthYear = monthYear.format(resultdate);
					String nodePath = Util.ContestClassRoot + "/" + _monthYear + "/contest_details_users/" + Util.UserUid + "/" + Util.Subject;
					writeSingleIntegerValueToCloud(nodePath, "lastAttemptScore", correctAnswerCount);
					writeSingleStringValueToCloud(nodePath, "lastAttemptTime", _lastAttemptTime);
					int attemptNumber = ((PojoTestAttemptDetails) Util.SubjectTestAttemptDetailsMaps.get(Util.Subject)).getAttempts() + 1;
					writeSingleIntegerValueToCloud(nodePath, "attempts", attemptNumber);
					String attemptCountScore = "attempt" + attemptNumber + "Score";
					writeSingleIntegerValueToCloud(nodePath, attemptCountScore, correctAnswerCount);

					PojoTestAttemptDetails pojoTestAttemptDetails = (PojoTestAttemptDetails) Util.SubjectTestAttemptDetailsMaps.get(Util.Subject);

					if (pojoTestAttemptDetails != null) {
						pojoTestAttemptDetails.setLastAttemptScore(correctAnswerCount);
					}
				}

				@Override
				public void onCancelled(@NonNull DatabaseError error) {
					Firebase.goOffline();
				}
			});
		}
	}

	private void SaveLastAttemptScore()
	{
		Firebase.goOnline();
		Log.d("Server_Time", "Getting Server Time");
		DatabaseReference offsetRef = FirebaseDatabase.getInstance().getReference(".info/serverTimeOffset");
		offsetRef.addValueEventListener(new ValueEventListener() {
			@Override
			public void onDataChange(@NonNull DataSnapshot snapshot) {
				Firebase.goOffline();
				double offset = snapshot.getValue(Double.class);
				Util.ServerTime = System.currentTimeMillis() + offset;

				SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy HH:mm");
				SimpleDateFormat monthYear = new SimpleDateFormat("MMM-yyyy");
				long temp = (new Double(Util.ServerTime)).longValue();
				Date resultDate = new Date(temp);
				Calendar calendar = Calendar.getInstance();
				calendar.setTime(resultDate);
				int date = calendar.get(Calendar.DATE);

				// Contest was started probably during midnight and was completed on the 1st of the month
				if(date < 10)
				{
					TextView textView = findViewById(R.id.textViewTimeOut);
					textView.setText(getString(R.string.contest_closed));
					Button button = findViewById(R.id.buttonNext);
					button.setText(getString(R.string.close));
					return;
				}

				Log.d("Server_Time", sdf.format(resultDate));
				String nodePath = Util.ContestClassRoot + "/" + monthYear.format(resultDate) + "/contest_details_users/" + Util.UserUid + "/" + Util.Subject;
				//String nodePath = Util.ContestUserRoot + "/" + monthYear.format(resultdate) + "/" + Util.UserUid + "/" + Util.Subject;
				writeSingleIntegerValueToCloud(nodePath,"lastAttemptScore", correctAnswerCount);
				writeSingleStringValueToCloud(nodePath, "lastAttemptTime", sdf.format(resultDate));
				//int attemptNumber = Util.testAttemptDetails.getAttempts() + 1;
				int attemptNumber = ((PojoTestAttemptDetails)Util.SubjectTestAttemptDetailsMaps.get(Util.Subject)).getAttempts() + 1;
				writeSingleIntegerValueToCloud(nodePath,"attempts", attemptNumber);
				String attemptCountScore = "attempt" + attemptNumber + "Score";
				writeSingleIntegerValueToCloud(nodePath, attemptCountScore, correctAnswerCount);

				PojoTestAttemptDetails pojoTestAttemptDetails = (PojoTestAttemptDetails)Util.SubjectTestAttemptDetailsMaps.get(Util.Subject);

				if(pojoTestAttemptDetails != null) {
					pojoTestAttemptDetails.setLastAttemptScore(correctAnswerCount);
				}

				openTestReportActivity();
				finish();
			}

			@Override
			public void onCancelled(@NonNull DatabaseError error) {
				Firebase.goOffline();
				//System.err.println("Listener was cancelled");
			}
		});
	}

  public void addButtonListener() {

	  buttonNext.setOnClickListener(new OnClickListener() {

		  @Override
		  public void onClick(View v) {
			  //saveStateOfTest();
			  if(buttonNext.getText().toString().compareToIgnoreCase("submit") == 0)
              {
                  submitTest();
			  }
			  if(buttonNext.getText().toString().compareToIgnoreCase(getString(R.string.close)) == 0)
			  {
			  	   finish();
			  }
			  else
			  {
                  moveToNextQuestion();
			  }
		  }
	  });

      Button buttonExitTest = findViewById(R.id.buttonExitTest);
      buttonExitTest.setOnClickListener(new OnClickListener() {
          @Override
          public void onClick(View v) {
              if(!QuestionPage.this.isFinishing()) {
                  displayAlertWithOkCancel("Are you sure to exit the test", "Exit?", QuestionPage.this);
              }
          }
      });
  }

	private void openTestReportActivity()
	{
		Intent testReport = new Intent();
		testReport.setClassName(Util.PACKAGE_NAME, Util.PACKAGE_NAME + ".TestReport");
		testReport.putExtra("correct_ans_count", String.valueOf(correctAnswerCount));
		testReport.putExtra("questionCount", String.valueOf(questionCount));
		testReport.putExtra("isRevision", isRevision);
		testReport.putExtra("reward", reward);
		testReport.putExtra("points", rewardPoints);
		Util.revisionQuestions = (ArrayList<Question>)revisionQuestions.clone();
		startActivity(testReport);
	}
  
  public void clearState()
  {
	  String fileName = Util.SCHOOL_NAME + "_" + Util.GRADE + "_" + Util.Subject + "_state.txt";

	  try
	  {
		  FileOutputStream fileOutputStream = getApplicationContext().openFileOutput(fileName, Context.MODE_PRIVATE);
		  OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream);
		  BufferedWriter bufferedWriter = new BufferedWriter(outputStreamWriter);
          bufferedWriter.write("");
          bufferedWriter.close();
		  outputStreamWriter.close();
		  fileOutputStream.close();
	  }
	  catch(IOException e)
	  {
		  displayAlertBox("ERROR-404:" + e.getMessage());
	  }
  }

public void onClickAdImage(View view)
{
	showInterstitialAdAd();
	if(_linkText == null)
	{
		return;
	}

	if(_linkText.isEmpty())
	{
		return;
	}

	try {
		saveIfAdClicked();
		Intent intent = new Intent(Intent.ACTION_VIEW);
		intent.setData(Uri.parse(_linkText));
		startActivity(intent);
	}
	catch(Exception e)
	{
		Log.d("ADIMAGEERROR", Objects.requireNonNull(e.getMessage()));
	}
}

	private void saveIfAdClicked() {
		Firebase.goOnline();
		String AdClickedReportRoot = "https://schooltests.firebaseio.com/adimageclicked";
		Firebase ref = new Firebase(AdClickedReportRoot);
		Firebase childRef = ref.child("000_lastAdClicked");
		childRef.setValue(Util.getCurrentDateTime() + "/" + Util.UserUid);
		childRef = ref.child(UUID.randomUUID().toString());
		childRef.setValue(Util.getCurrentDateTime() + "/" + Util.UserUid);
	}

	public int getRandomQuestionNumber()
	{
		Random random = new Random();
		int generatedRandomNumber;
		generatedRandomNumber = random.nextInt(_questionNumbers.size());
		Log.d("QuestionNumbersSize", String.valueOf(_questionNumbers.size()));
		int questionNumber = ((Integer)(_questionNumbers.get(generatedRandomNumber))).intValue();
		_questionNumbers.remove(generatedRandomNumber);
		return questionNumber;
	}
}
