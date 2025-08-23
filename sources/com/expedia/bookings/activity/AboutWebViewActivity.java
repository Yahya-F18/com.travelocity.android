package com.expedia.bookings.activity;

import android.content.Context;
import com.expedia.bookings.activity.WebViewActivity;

/* loaded from: classes3.dex */
public class AboutWebViewActivity extends WebViewActivity {

    public static class IntentBuilder extends WebViewActivity.IntentBuilder {
        public IntentBuilder(Context context) {
            super(context);
            getIntent().setClass(context, AboutWebViewActivity.class);
            setDomStorage(true);
            setHandleBack(true);
        }
    }

    @Override // com.expedia.bookings.activity.WebViewActivity, com.expedia.bookings.fragment.WebViewFragment.WebViewFragmentListener
    public void setLoading(boolean z14) {
        super.setLoading(false);
    }
}
