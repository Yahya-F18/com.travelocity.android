package com.expedia.bookings.mia.activity;

import android.os.Bundle;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import kotlin.Metadata;

/* compiled from: CustomerFirstActivity.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/mia/activity/CustomerFirstActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CustomerFirstActivity extends AbstractAppCompatActivity {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C9869R.layout.customer_first_support_activity);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        OmnitureTracking.trackCustomerFirstSupportPageLoad();
    }
}
