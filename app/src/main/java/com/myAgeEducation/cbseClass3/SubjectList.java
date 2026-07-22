package com.myAgeEducation.cbseClass3;

import static com.myAgeEducation.cbseClass3.Util.QuestionSetRoot;
import static com.myAgeEducation.cbseClass3.maths.pictograph.PictographImageGenerator.getIconType;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Random;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.app.Activity;
import android.content.Intent;
import android.widget.ListView;

import androidx.annotation.NonNull;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.myAgeEducation.cbseClass3.maths.pictograph.PictographIconType;
import com.myAgeEducation.cbseClass3.maths.pictograph.PictographScenario;
import com.myAgeEducation.cbsecommon.Question;

public class SubjectList extends Activity
{
    int _randomQuestionSet;
    DatabaseHelper _databaseHelper;
    int _cloudVersion = 0;
    private ArrayList<String> _downloadLinks = new ArrayList<>();
    private ArrayList<String> _pendingDownloads = new ArrayList<>();
    private ArrayList<Question> _questionList = new ArrayList<>();

    ListView _listView;
    ProgressDialog ringProgressDialog;
    private SharedPreferences _sharedPreferences;
    private boolean isAddToLocalDatabaseCompleted = true;
    private Runnable runnable;
    private Handler handler = new Handler();
    private boolean runnableStarted = false;

    //final int CONTEST = 0;
	final int SCIENCE = 0;
    final int MATHS = 1;
    final int COMPUTERS = 2;
    final int GK = 3;
    final int ENGLISH = 4;
    final int MORALSCIENCE = 5;
    final int SCORE = 6;
    final int SHARE_APP_LINK = 7;
    final int APP_RATING = 8;
    final int GETMORE = 9;
    final int PRIVACY_POLICY = 10;
    final int EXIT = 11;

    @Override
	public void onCreate(Bundle savedInstanceState)
	{
		super.onCreate(savedInstanceState);
		setContentView(R.layout.subject_list);

        _listView = findViewById(android.R.id.list);
        _sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        ringProgressDialog = new ProgressDialog(SubjectList.this);

        try {
            // this is the first time the database is opened.
            openDatabase();
        }
        catch(Exception e)
        {
            Util.displayAlert("Error-SUB-001: " + e.getMessage(), "ERROR-SUB-001", SubjectList.this);
        }

        _listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                switch(position)
                {
                    case SCIENCE:
                        Util.Subject = "science";
                        break;

                    case MATHS:
                        Util.Subject = "maths";
                        break;

                    case COMPUTERS:
                        Util.Subject = "computers";
                        break;

                    case GK:
                        Util.Subject = "gk";
                        break;

                    case ENGLISH:
                        Util.Subject = "english";
                        break;

                    case MORALSCIENCE:
                        Util.Subject = "moralscience";
                        break;

                    case GETMORE:
                        Util.Subject = "";
                        Intent intentGetMore = new Intent(SubjectList.this, GetMore.class);
                        startActivity(intentGetMore);
                        break;

                    case SCORE:
                        Util.Subject = "";
                        Intent subPage = new Intent();
                        subPage.setClassName(Util.PACKAGE_NAME, Util.PACKAGE_NAME + ".ScoreHistory");
                        startActivity(subPage);
                        break;

                    case SHARE_APP_LINK:
                        Util.Subject = "";
                        shareAppLink();
                        break;

                    case APP_RATING:
                        Util.Subject = "";
                        openPlayStoreForRating();
                        break;

                    case PRIVACY_POLICY:
                        Util.Subject = "";
                        openPrivacyPolicyActivity();
                        break;

                    case EXIT:
                        Util.Subject = "";
                        finish();
                        break;

                    default:
                        break;
                }

                if (!Util.Subject.isEmpty())
                {
                    GetDatabaseLocation();
                }
            }
        });

        MobileAds.initialize(this); // admob app id for cbse-3

        populateAdapter();

        addBannerAd();
		findViewById(R.id.adView).setVisibility(View.VISIBLE);

		if(Util.AdDetail == null) {
            FirebaseManager.readAds(value -> {

            });
        }
	}

    @Override
    public void onStop()
    {
        if(runnableStarted) {
            handler.removeCallbacks(runnable);
        }
        super.onStop();
    }

    private void saveLastCloudVersion(int cloudVersion)
    {
        SharedPreferences.Editor prefEdit = _sharedPreferences.edit();
        prefEdit.putInt("CloudVersion", cloudVersion);
        prefEdit.apply();
    }

	private void addBannerAd()
	{
		AdView mAdView = findViewById(R.id.adView);
		AdRequest adRequest = new AdRequest.Builder()
				.build();
		mAdView.loadAd(adRequest);
	}

	private void openDatabase()
	{
		_databaseHelper = new DatabaseHelper(getApplicationContext());
		try
		{
			_databaseHelper.createDataBase();
		}
		catch(IOException e)
        {
            Log.d("CBSE_ERROR_OPENDATABASE", Objects.requireNonNull(e.getMessage()));
        }

		_databaseHelper.openDataBase();
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu)
	{
		MenuInflater inflater = getMenuInflater();
		inflater.inflate(R.menu.activity_main, menu);
		return true;
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item)
	{
		int id = item.getItemId();
		if (id == R.id.menu_settings) {
			openSettingsPage();
			return true;
		}

		return super.onOptionsItemSelected(item);
	}

	public void openSettingsPage()
	{
		Intent subPage = new Intent();
		subPage.setClassName(Util.PACKAGE_NAME, Util.PACKAGE_NAME + ".SettingsActivity");
		startActivity(subPage);
	}

	/*private void downloadAdData()
	{
        //Firebase ref;
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        DatabaseReference databaseReference;

        int versionCode = BuildConfig.VERSION_CODE;

        if(versionCode < 29)
        {
            databaseReference = firebaseDatabase.getReference("extras/ads/activeAd");
        }
        else
        {
            databaseReference = firebaseDatabase.getReference("extras/ads/activeAd2"); // the other normal ad
        }

        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(DataSnapshot snapshot) {
				long count = snapshot.getChildrenCount();
				Log.d("ImageDataCount", String.valueOf(count));
				for (DataSnapshot postSnapshot : snapshot.getChildren()) {
					Util.adData = postSnapshot.getValue(AdData.class);
				}
			}

			@Override
			public void onCancelled(DatabaseError firebaseError) {
				Log.d("Exception: ", firebaseError.getMessage());
			}
		});
	}*/

	public void openChapters(String questionSet)
	{
		Intent chapterIntent = new Intent();
		chapterIntent.setClassName(Util.PACKAGE_NAME, Util.PACKAGE_NAME + ".Chapters");
		chapterIntent.putExtra("question_set", questionSet);
		startActivity(chapterIntent);
	}

	private int getRandomQuestionSet()
	{
		Random random = new Random();
		return random.nextInt(9) + 11;
	}

    private void shareAppLink()
    {
        Intent sharingIntent = new Intent(android.content.Intent.ACTION_SEND);
        sharingIntent.setType("text/plain");
        String shareBody = Util.ShareLinkTitle + System.getProperty("line.separator") + Util.PlayStoreLink;
        sharingIntent.putExtra(android.content.Intent.EXTRA_SUBJECT, Util.ShareLinkTitle);
        sharingIntent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
        startActivity(Intent.createChooser(sharingIntent, "Share via"));
    }

    private void openPlayStoreForRating()
    {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(Util.PlayStoreLink));
            startActivity(intent);
        }
        catch(Exception e)
        {
            Util.displayAlert("Cannot open play store. Open play store manually and search for CBSE Class 3", "Error", SubjectList.this);
        }
    }

    private void openPrivacyPolicyActivity()
    {
        Intent privacyPolicy = new Intent(SubjectList.this, PrivacyPolicy.class);
        startActivity(privacyPolicy);
    }

    private void DownloadQuestionsOnlyIfAllowed()
    {
        String path = "questionDatabaseVersionNew/cbse/settings/disableDownload";
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        DatabaseReference databaseReference = firebaseDatabase.getReference(path);

        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                int temp = snapshot.getValue(Integer.class);
                int isDownloadDisabled = 0;
                try
                {
                    isDownloadDisabled = temp;
                    //Log.d("CBSE_isDownloadDisabled", String.valueOf(isDownloadDisabled));
                }

                catch(Exception e)
                {
                    //Log.d("CBSE_Exception", e.getMessage());
                }

                if(isDownloadDisabled == 1) // download is disabled
                {
                    ArrayList<Integer> downloadedSets = _databaseHelper.getDownloadedQuestionSets(Util.Subject);
                    int downloadedSetsSize = downloadedSets.size();

                    // :-( no sets available, must download
                    if(downloadedSetsSize == 0)
                    {
                        downloadQuestions(_downloadLinks.get(0));
                    }
                    else // some downloads are available, will use the downloaded sets
                    {
                        Log.d("CBSE_downloaddisabled", "Download disabled, using local database, size is:" + String.valueOf(downloadedSetsSize));
                        Random random = new Random();
                        _randomQuestionSet = random.nextInt(downloadedSets.size());
                        _randomQuestionSet = downloadedSets.get(_randomQuestionSet);

                        runnable = new Runnable(){
                            @Override
                            public void run()
                            {
                                runnableStarted = true;
                                readQuestionsFromLocalDatabase();
                                runnableStarted = false;
                            }
                        };
                        new Thread(runnable).start();
                    }
                }
                else
                {
                    downloadQuestions(_downloadLinks.get(0));
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError firebaseError) {
                Log.d("Exception: ", firebaseError.getMessage());
            }
        });
    }

	private void GetCloudQuestionDatabaseVersion()
	{
        showProgressDialog("Checking database for newer version...");

        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        DatabaseReference databaseReference = firebaseDatabase.getReference("questionDatabaseVersionNew/cbse/" + Util.Subject +"/cbseClass" + Util.GRADE);
		databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
			@Override
			public void onDataChange(@NonNull DataSnapshot snapshot) {
				int version = snapshot.getValue(Integer.class);
                dismissProgressDialog();

                Log.d("myVersion", String.valueOf(version));

				try
				{
                    _cloudVersion = version;
                    saveLastCloudVersion(_cloudVersion);
					Log.d("CloudVersion", String.valueOf(_cloudVersion));
				}

				catch(Exception e)
				{
					Log.d("CloudVersionException", Objects.requireNonNull(e.getMessage()));
		    	}

                try {
                    int localVersion = _databaseHelper.getLocalQuestionDatabaseVersion(Util.Subject);
                    Log.d("CBSE_LocalVersion", String.valueOf(localVersion));

                    if (_cloudVersion > localVersion) {
                        Log.d("CBSE_CloudVersion", String.valueOf(_cloudVersion));
                        Log.d("CBSE_CloudVersionInfo", "Cloud Version is greater than local version");
                        _databaseHelper.resetDownloadStatus(Util.Subject);
                    }
                }
                catch(Exception e)
                {
                    Util.displayAlert("ERROR-121: " + e.getMessage(), "ERROR-121", SubjectList.this);
                }

                getQuestions();
			}

			@Override
			public void onCancelled(@NonNull DatabaseError firebaseError) {
                dismissProgressDialog();

			    Log.d("CBSE_Exception: ", firebaseError.getMessage());
                Util.displayAlert("Unable to connect to the server. Make sure you are connected to the internet and try again","Unable to connect", SubjectList.this);
            }
		});
	}

    private void getQuestions()
    {
        if(Util.Subject.equalsIgnoreCase("maths"))
        {
            // we have only one question set for maths, since all questions are generated dynamically
            _randomQuestionSet = 21;
        }
        else {
            _randomQuestionSet = Util.getRandomQuestionSet(); //getRandomQuestionSet();
        }

        _pendingDownloads = _databaseHelper.pendingDownloads(Util.Subject, _randomQuestionSet);
        Log.d("CBSE_PendingDownloads", String.valueOf(_pendingDownloads.size()));

        if(!_pendingDownloads.isEmpty())
        {
            addDownloadLinksToDownload();
            DownloadQuestionsOnlyIfAllowed();
        }
        else {
            try {
                runnable = () -> {
                    runnableStarted = true;
                    readQuestionsFromLocalDatabase();
                    runnableStarted = false;
                };
                new Thread(runnable).start();
            }

            catch(Exception e)
            {
                Util.displayAlert("reading questions from local database failed. " + e.getMessage(), "Error", SubjectList.this);
            }
        }
    }

	public void readQuestionsFromLocalDatabase()
	{
		String tableName = Util.SCHOOL_NAME + "_" + Util.Subject;
		if(Util.allQuestions != null) {
            Util.allQuestions.clear();
        }
		Util.allQuestions = _databaseHelper.getAllQuestions(tableName.toUpperCase(), _randomQuestionSet);
        if(Util.allQuestions == null)
        {
            //Something went wrong, the database has returned null .. will use the questions from the cloud .. hope it does not rain
            String downloadLink = Util.Subject + "/set" + String.valueOf(_randomQuestionSet);
            downloadQuestions(downloadLink);
            return;
        }
		Log.d("CBSE_QuestionSet", String.valueOf(_randomQuestionSet));
		Log.d("CBSE_QuestionCount", String.valueOf(Util.allQuestions.size()));

		if(!Util.allQuestions.isEmpty()) {
			{
				openChapters("set" + String.valueOf(_randomQuestionSet));
			}
		}
	}

	private void GetDatabaseLocation()
    {
        GetCloudQuestionDatabaseVersion();
    }

    private void addQuestionToLocalDatabase(String downloadLink) {
        isAddToLocalDatabaseCompleted = false;
        String[] tokens = downloadLink.split("/");
        // the download link is in the format subject/setN, and it is there in the sqlite database packaged with the app
        // for example: math.set11 . only set11 to set19 is used in this app .. the older ones are also kept in the firebase
        // to support the older apps which was hardcoded from set1 to set9
        assert tokens.length > 1;
        String subject = tokens[0];
        String set = tokens[1]; // will be of the form SetNN (NN = 11 to NN = 19)
        int setNumber = Integer.parseInt(set.substring(set.length() - 2)); // get the last 2 chars
        //int setNumber = 19;

        ArrayList<Question> questions = (ArrayList<Question>)_questionList.clone();
        _questionList.clear();

        if (_databaseHelper.addQuestions("CBSE_" + subject, questions, setNumber)) {
            _databaseHelper.updateDownloadStatus(subject, setNumber);
            if(_cloudVersion > 0) {
                _databaseHelper.updateLocalQuestionDatabaseVersionInfo(subject, _cloudVersion);
            }
        }

        isAddToLocalDatabaseCompleted = true;
    }

    private void showProgressDialog(final String message)
    {
        runOnUiThread(() -> {
            try {
                ringProgressDialog.setTitle("Please wait ...");
                ringProgressDialog.setMessage(message);
                ringProgressDialog.setCancelable(false);
                ringProgressDialog.setButton(DialogInterface.BUTTON_NEGATIVE, "Cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                    }
                });

                if (ringProgressDialog != null && (!ringProgressDialog.isShowing())) {
                    ringProgressDialog.show();
                    ringProgressDialog.setCancelable(true);
                }
            }
            catch (Exception ignored)
            {
            }
        });
    }

    private void dismissProgressDialog()
    {
        runOnUiThread(() -> {
            if(ringProgressDialog!=null && ringProgressDialog.isShowing()) {
                ringProgressDialog.dismiss();
            }
        });
    }

    /*public void downloadPictographScenarios()
    {
        showProgressDialog("Connecting to online question database...");
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        DatabaseReference databaseReference = firebaseDatabase.getReference(QuestionSetRoot + "/maths/scenarios/pictograph");

        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                try {
                    for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                        PictographScenario scenario = new PictographScenario();
                        scenario.scenarioCode = postSnapshot.child("scenarioCode").getValue(String.class);
                        scenario.introduction = postSnapshot.child("introduction").getValue(String.class);
                        String labels = postSnapshot.child("labels").getValue(String.class);
                        assert labels != null;
                        scenario.labels = getAnyFourLabels(labels);
                        scenario.itemName = postSnapshot.child("singular").getValue(String.class);
                        scenario.pluralItemName = postSnapshot.child("plural").getValue(String.class);
                        scenario.mostQuestion = postSnapshot.child("most").getValue(String.class);
                        scenario.fewestQuestion = postSnapshot.child("fewest").getValue(String.class);
                        scenario.totalInCategoryTemplate = postSnapshot.child("totalInCategory").getValue(String.class);
                        scenario.moreThanTemplate = postSnapshot.child("moreThan").getValue(String.class);
                        scenario.totalTwoCategoriesTemplate = postSnapshot.child("totalTwoCategories").getValue(String.class);
                        scenario.sameValueTemplate = postSnapshot.child("sameValue").getValue(String.class);
                        scenario.totalAllQuestion = postSnapshot.child("totalAll").getValue(String.class);
                        String iconNames = postSnapshot.child("iconNames").getValue(String.class);
                        if(iconNames != null && !iconNames.isEmpty()) {
                            String[] iconTypes = iconNames.split(",");

                            PictographIconType[] pictographIconTypes = new PictographIconType[iconTypes.length];
                            for (int i = 0; i < iconTypes.length; i++) {
                                pictographIconTypes[i] = getIconType(iconTypes[i].trim());
                            }
                            scenario.allowedIconTypes = pictographIconTypes;
                        }
                        addScenario(scenario);
                    }

                    dismissProgressDialog();
                }
                catch(Exception e) {
                    Log.d("CBSE_ERROR", Objects.requireNonNull(e.getMessage()));
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError firebaseError) {
                Log.d("Exception: ", firebaseError.getMessage());
            }
        });
    }

    private static String[] getAnyFourLabels(String commaSeparatedLabels)
    {
        String[] labels = commaSeparatedLabels.split(",");
        List<String> list = Arrays.asList(labels);
        Collections.shuffle(list);
        return list.subList(0, 4).toArray(new String[4]);
    }

    private void addScenario(PictographScenario scenario)
    {
        Util.DownloadedPictographScenarios.add(scenario);
    }*/

    public void downloadQuestions(final String downloadLink)
    {
        showProgressDialog("Connecting to online question database...");

        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        //DatabaseReference databaseReference = firebaseDatabase.getReference(downloadLink);
        DatabaseReference databaseReference = firebaseDatabase.getReference(QuestionSetRoot + "/" + downloadLink);
        Query queryRef = databaseReference.orderByChild("chapter");
        //Firebase ref = new Firebase(downloadLink);
        //Query queryRef = ref.orderByChild("chapter");
        queryRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                try {
                    for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                        try {
                            Question question = postSnapshot.getValue(Question.class);
                            _questionList.add(question);
                        } catch (Exception e) {
                            Log.d("CBSE_ERROR", Objects.requireNonNull(e.getMessage()));
                        }
                    }

                    Log.d("CBSE_", String.valueOf(_questionList.size()) + " were downloaded");

                    if (!_questionList.isEmpty()) {
                        Util.allQuestions = (ArrayList<Question>) _questionList.clone();
                        if (isAddToLocalDatabaseCompleted)  // if the previous addition is completed, then only we add this, otherwise just ignore adding this set
                        {
                            Runnable runnable = () -> addQuestionToLocalDatabase(downloadLink);
                            new Thread(runnable).start();
                        }
                        else {
                            _questionList.clear();
                        }
                    } else {
                        Util.allQuestions.clear();
                        dismissProgressDialog();
                        Util.displayAlert("No questions available for this subject", "Questions not available", SubjectList.this);
                        return;
                    }

                    dismissProgressDialog();

                    openChapters("set" + String.valueOf(_randomQuestionSet));
                }
                catch(Exception e)
                {
                    Util.displayAlert(e.getMessage(), "ERROR_SUB_589", SubjectList.this);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError firebaseError) {
                Log.d("Exception: ", firebaseError.getMessage());
            }
        });
    }

    private void addDownloadLinksToDownload()
    {
        _downloadLinks.clear();
        //final String subjectRoot = Util.SubjectRoot;

        for(int i = 0; i < _pendingDownloads.size(); i++)
        {
            _downloadLinks.add(_pendingDownloads.get(i));
            Log.d("CBSE_PENDING_DOWNLOADS", _pendingDownloads.get(i));
        }
    }

	private void populateAdapter() {
		ArrayList<Integer> subjectImage = new ArrayList<>();
		ArrayList<String> subjectName = new ArrayList<>();
		ArrayList<String> tagLine = new ArrayList<>();

		subjectImage.add(SCIENCE, R.drawable.science);
		subjectImage.add(MATHS, R.drawable.maths);
		subjectImage.add(COMPUTERS, R.drawable.computers);
		subjectImage.add(GK, R.drawable.gk);
		subjectImage.add(ENGLISH, R.drawable.books_english);
		subjectImage.add(MORALSCIENCE, R.drawable.books_moralscience);
		subjectImage.add(SCORE, R.drawable.score);
        subjectImage.add(SHARE_APP_LINK, R.drawable.share);
        subjectImage.add(APP_RATING, R.drawable.rating);
        subjectImage.add(GETMORE, R.drawable.getmore);
        subjectImage.add(PRIVACY_POLICY, R.drawable.privacy_policy);
        subjectImage.add(EXIT, R.drawable.exit);

		subjectName.add(SCIENCE, "Science");
		subjectName.add(MATHS, "Maths");
		subjectName.add(COMPUTERS, "Computers");
		subjectName.add(GK, "GK");
        subjectName.add(ENGLISH, "English");
        subjectName.add(MORALSCIENCE, "Moral Science");
		subjectName.add(SCORE, "Score");
        subjectName.add(SHARE_APP_LINK, "Share App Link");
        subjectName.add(APP_RATING, "Rate this app");
        subjectName.add(GETMORE, "Get More");
        subjectName.add(PRIVACY_POLICY, "Privacy Policy");
        subjectName.add(EXIT, "Exit");

        tagLine.add(SCIENCE, "");
        tagLine.add(MATHS, "");
        tagLine.add(COMPUTERS, "");
        tagLine.add(GK, "");
        tagLine.add(ENGLISH, "");
        tagLine.add(MORALSCIENCE, "");
        tagLine.add(SCORE, "");
        tagLine.add(SHARE_APP_LINK, "");
        tagLine.add(APP_RATING, "");
        tagLine.add(GETMORE, "");
        tagLine.add(PRIVACY_POLICY, "");
        tagLine.add(EXIT, "");

        BaseAdapter _listAdapter = new ListViewAdapterForSubjectList(SubjectList.this, subjectImage, subjectName, tagLine);
		_listView.setAdapter(_listAdapter);
	}
}
