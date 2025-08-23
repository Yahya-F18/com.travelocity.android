package com.expedia.bookings.affiliate;

import android.content.Context;
import com.expedia.bookings.activity.AccountLibActivity;
import com.expedia.bookings.activity.UniversalLoginActivity;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.dagger.AppComponent;
import com.expedia.bookings.utils.C12889Ui;
import com.expedia.bookings.utils.navigation.BaseNavUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/affiliate/AffiliateUtils;", "", "<init>", "()V", "showAccountCreation", "", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AffiliateUtils {
    public static final int $stable = 0;

    @NotNull
    public static final AffiliateUtils INSTANCE = new AffiliateUtils();

    private AffiliateUtils() {
    }

    public final void showAccountCreation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppComponent appComponent = C12889Ui.getApplication(context).appComponent();
        appComponent.universalLoginExposureTracking().trackExposure();
        if (appComponent.universalLoginFeatureFilter().useUniversalLogin()) {
            UniversalLoginActivity.Companion companion = UniversalLoginActivity.INSTANCE;
            context.startActivity(companion.createIntent(context, companion.createArgumentsBundle(UniversalLoginActivity.DEFAULT_VIEW_KEY, UniversalLoginActivity.SIGN_UP_VIEW)));
        } else {
            BaseNavUtils.sendKillActivityBroadcast(context);
            context.startActivity(AccountLibActivity.createIntent(context, AccountLibActivity.createArgumentsBundle(AccountTab.CREATE_ACCOUNT)));
        }
    }
}
