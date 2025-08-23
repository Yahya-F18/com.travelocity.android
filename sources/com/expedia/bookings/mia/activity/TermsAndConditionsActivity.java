package com.expedia.bookings.mia.activity;

import android.os.Bundle;
import android.view.View;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.databinding.ActivityTermsAndConditionsBinding;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TermsAndConditionsActivity.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/mia/activity/TermsAndConditionsActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TermsAndConditionsActivity extends AbstractAppCompatActivity {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityTermsAndConditionsBinding activityTermsAndConditionsBindingInflate = ActivityTermsAndConditionsBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityTermsAndConditionsBindingInflate, "inflate(...)");
        setContentView(activityTermsAndConditionsBindingInflate.getRoot());
        activityTermsAndConditionsBindingInflate.termsAndConditionsTextview.setText(getIntent().getStringExtra(Constants.TERMS_AND_CONDITIONS_KEY));
        activityTermsAndConditionsBindingInflate.tncToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.mia.activity.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f48874d.onBackPressed();
            }
        });
    }
}
