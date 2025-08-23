package com.expedia.creditcard;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.expedia.bookings.activity.WebViewActivity;
import com.expedia.bookings.fragment.WebViewFragment;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardWebViewActivity.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0002JD\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000eH\u0014¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/creditcard/CreditCardWebViewActivity;", "Lcom/expedia/bookings/activity/WebViewActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "persistentState", "Landroid/os/PersistableBundle;", "createWebViewFragment", "Lcom/expedia/bookings/fragment/WebViewFragment;", "extras", "allowMobileRedirects", "", "name", "", "handleBack", "retryOnError", "enableDomStorage", "useWideViewPort", "IntentBuilder", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardWebViewActivity extends WebViewActivity {
    public static final int $stable = 0;

    /* compiled from: CreditCardWebViewActivity.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/creditcard/CreditCardWebViewActivity$IntentBuilder;", "Lcom/expedia/bookings/activity/WebViewActivity$IntentBuilder;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class IntentBuilder extends WebViewActivity.IntentBuilder {
        public static final int $stable = 0;

        public IntentBuilder(Context context) {
            super(context);
            Intent intent = getIntent();
            Intrinsics.m123812g(context);
            intent.setClass(context, CreditCardWebViewActivity.class);
            setDomStorage(true);
            setHandleBack(true);
        }
    }

    private final WebViewFragment createWebViewFragment(Bundle extras) {
        return createWebViewFragment(extras, false, null, false, false, false, false);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState, PersistableBundle persistentState) {
        super.onCreate(savedInstanceState, persistentState);
        this.webViewFragment = createWebViewFragment(savedInstanceState);
    }

    @Override // com.expedia.bookings.activity.WebViewActivity
    @NotNull
    public WebViewFragment createWebViewFragment(Bundle extras, boolean allowMobileRedirects, String name, boolean handleBack, boolean retryOnError, boolean enableDomStorage, boolean useWideViewPort) {
        return CreditCardWebViewFragment.INSTANCE.newInstance(extras != null ? extras.getString(Constants.ARG_URL) : null);
    }
}
