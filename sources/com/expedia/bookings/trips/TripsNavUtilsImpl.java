package com.expedia.bookings.trips;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.C3733c;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.sdui.TripsModalActivity;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsNavUtilsImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/trips/TripsNavUtilsImpl;", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "intentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "<init>", "(Lcom/expedia/bookings/utils/intent/EGIntentFactory;)V", "getIntentFactory", "()Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "launchTripsInModalScreen", "", "activity", "Landroid/app/Activity;", "tripsAction", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripsNavUtilsImpl implements TripsNavUtils {
    public static final int $stable = 8;

    @NotNull
    private final EGIntentFactory intentFactory;

    public TripsNavUtilsImpl(@NotNull EGIntentFactory intentFactory) {
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        this.intentFactory = intentFactory;
    }

    @NotNull
    public final EGIntentFactory getIntentFactory() {
        return this.intentFactory;
    }

    @Override // com.expedia.bookings.androidcommon.trips.TripsNavUtils
    public void launchTripsInModalScreen(@NotNull Activity activity, @NotNull TripsAction tripsAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tripsAction, "tripsAction");
        if (activity instanceof PhoneLaunchActivity) {
            throw new IllegalStateException("Showing Trips in a modal screen should be done from other activities. Use Tab navigation to launch Trips.");
        }
        TripsModalActivity.Companion companion = TripsModalActivity.INSTANCE;
        EGIntentFactory eGIntentFactory = this.intentFactory;
        Context baseContext = activity.getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        activity.startActivity(companion.createIntent(eGIntentFactory, baseContext, tripsAction), C3733c.m16230a(activity, C9671R.anim.slide_up, 0).mo16232c());
    }
}
