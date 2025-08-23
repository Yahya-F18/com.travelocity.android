package com.qualtrics.digital;

import android.R;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.qualtrics.C19851R;

/* loaded from: classes11.dex */
public class QualtricsSurveyActivity extends AppCompatActivity {
    protected ViewGroup linearLayout;

    public final class IntentKeys {
        static final String AUTO_CLOSE_AT_END_OF_SURVEY = "autoCloseAtEndOfSurvey";
        static final String LAYOUT_FLAGS = "layoutFlags";

        public IntentKeys() {
        }
    }

    @Override // android.app.Activity
    public void finish() {
        if (isTaskRoot()) {
            getApplicationContext().startActivity(getApplicationContext().getPackageManager().getLaunchIntentForPackage(getApplicationContext().getPackageName()));
        } else {
            super.finish();
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i14, int i15, Intent intent) {
        super.onActivityResult(i14, i15, intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (isTaskRoot()) {
            getApplicationContext().startActivity(getApplicationContext().getPackageManager().getLaunchIntentForPackage(getApplicationContext().getPackageName()));
        } else {
            super.onBackPressed();
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            String stringExtra = getIntent().getStringExtra("targetURL");
            String stringExtra2 = getIntent().getStringExtra("interceptID");
            String stringExtra3 = getIntent().getStringExtra("creativeID");
            String stringExtra4 = getIntent().getStringExtra("actionSetID");
            boolean booleanExtra = getIntent().getBooleanExtra("autoCloseAtEndOfSurvey", false);
            if (stringExtra == null) {
                Log.e("Qualtrics", "Could not get target URL from intent");
            }
            setTheme(C19851R.style.Theme_AppCompat_Light);
            if (getSupportActionBar() != null) {
                getSupportActionBar().mo5023x(Qualtrics.instance().getWebviewTheme().getCloseButtonId());
                getSupportActionBar().mo5017r(new ColorDrawable(Qualtrics.instance().getWebviewTheme().getActionBarColor()));
                getSupportActionBar().mo5019t(true);
                getSupportActionBar().mo5021v(false);
            }
            getWindow().setSoftInputMode(16);
            getWindow().addFlags(getIntent().getIntExtra("layoutFlags", 0));
            this.linearLayout = new LinearLayout(this);
            this.linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            ((LinearLayout) this.linearLayout).setOrientation(1);
            this.linearLayout.setFitsSystemWindows(true);
            this.linearLayout.setBackgroundColor(-1);
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            frameLayout.setId(View.generateViewId());
            this.linearLayout.addView(frameLayout);
            getFragmentManager().beginTransaction().add(frameLayout.getId(), QualtricsSurveyFragment.newInstance(stringExtra, stringExtra2, stringExtra3, stringExtra4, getPackageName(), booleanExtra)).commit();
            setContentView(this.linearLayout);
        } catch (Throwable th4) {
            CrashReporter.logCrash(th4);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return false;
    }
}
