package com.expedia.bookings.tracking;

import ad1.Event;
import ad1.Experience;
import ad1.TripReviewModuleFailed;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.p063eg.clickstream.Tracker;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ReviewCollectionTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010J+\u0010\u0011\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/tracking/ReviewCollectionTrackingImpl;", "Lcom/expedia/bookings/tracking/ReviewCollectionTracking;", "clickstreamTracker", "Lcom/eg/clickstream/Tracker;", "remoteLogger", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "<init>", "(Lcom/eg/clickstream/Tracker;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;)V", "logReviewCollectionFailed", "", "tuid", "", "throwable", "", "ctaLocation", "", "(Ljava/lang/Long;Ljava/lang/Throwable;Ljava/lang/String;)V", "logReviewCollectionLoaded", "items", "", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ReviewCollectionTrackingImpl implements ReviewCollectionTracking {
    public static final int $stable = 8;

    @NotNull
    private Tracker clickstreamTracker;

    @NotNull
    private RemoteLogger remoteLogger;

    public ReviewCollectionTrackingImpl(@NotNull Tracker clickstreamTracker, @NotNull RemoteLogger remoteLogger) {
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        this.clickstreamTracker = clickstreamTracker;
        this.remoteLogger = remoteLogger;
    }

    @Override // com.expedia.bookings.tracking.ReviewCollectionTracking
    public void logReviewCollectionFailed(Long tuid, @NotNull Throwable throwable, String ctaLocation) throws JSONException {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tuid", tuid);
        jSONObject.put("ctaLocation", ctaLocation);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(GrowthMobileProviderImpl.MESSAGE, throwable.getMessage());
        Throwable cause = throwable.getCause();
        jSONObject2.put("cause", cause != null ? cause.getMessage() : null);
        jSONObject2.put("exceptionClassName", throwable.getClass().getCanonicalName());
        Unit unit = Unit.f159932a;
        jSONObject.put("failure", jSONObject2);
        this.remoteLogger.log(Log.Level.INFO, "TripReviewCollection", jSONObject);
        Tracker.DefaultImpls.track$default(this.clickstreamTracker, new TripReviewModuleFailed(new Event(null, null, null, null, 15, null), new Experience("Home")), null, 2, null);
    }

    @Override // com.expedia.bookings.tracking.ReviewCollectionTracking
    public void logReviewCollectionLoaded(Long tuid, Integer items, String ctaLocation) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tuid", tuid);
        jSONObject.put("ctaLocation", ctaLocation);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("items", items != null ? items.intValue() : 0);
        Unit unit = Unit.f159932a;
        jSONObject.put("success", jSONObject2);
        this.remoteLogger.log(Log.Level.INFO, "TripReviewCollection", jSONObject);
    }
}
