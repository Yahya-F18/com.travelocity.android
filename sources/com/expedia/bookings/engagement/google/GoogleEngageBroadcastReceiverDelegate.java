package com.expedia.bookings.engagement.google;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageBroadcastReceiver.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/GoogleEngageBroadcastReceiverDelegate;", "", "googleEngagePublishManager", "Lcom/expedia/bookings/engagement/google/GoogleEngagePublishManager;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/engagement/google/GoogleEngagePublishManager;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "onReceive", "", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "isExperimentEnabled", "", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageBroadcastReceiverDelegate {
    public static final int $stable = 8;

    @NotNull
    private final GoogleEngagePublishManager googleEngagePublishManager;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public GoogleEngageBroadcastReceiverDelegate(@NotNull GoogleEngagePublishManager googleEngagePublishManager, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(googleEngagePublishManager, "googleEngagePublishManager");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.googleEngagePublishManager = googleEngagePublishManager;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final boolean isExperimentEnabled() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.ENGAGE_SDK_GOOGLE_PLAY_STORE_COLLECTIONS, false, 2, null);
    }

    public final void onReceive(Context context, Intent intent) {
        String action;
        if (!isExperimentEnabled() || context == null || intent == null || (action = intent.getAction()) == null) {
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode == 104124347) {
            if (action.equals("com.google.android.engage.action.PUBLISH_RECOMMENDATION")) {
                this.googleEngagePublishManager.validateSignInAndPublishRecommendationCluster();
            }
        } else if (iHashCode == 922495408 && action.equals("com.google.android.engage.action.PUBLISH_FEATURED")) {
            this.googleEngagePublishManager.validateSignOutAndPublishFeaturedCluster();
        }
    }
}
