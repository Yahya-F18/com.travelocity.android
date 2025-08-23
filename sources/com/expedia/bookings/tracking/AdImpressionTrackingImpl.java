package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AdImpressionTracking;
import com.expedia.analytics.legacy.AdTrackingApi;
import com.expedia.bookings.androidcommon.util.NoOpObserver;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.server.EndpointProviderInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80857y;

/* compiled from: AdImpressionTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/tracking/AdImpressionTrackingImpl;", "Lcom/expedia/analytics/legacy/AdImpressionTracking;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/analytics/legacy/AdTrackingApi;", "adTrackingApi", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/analytics/legacy/AdTrackingApi;Lws3/y;Lws3/y;)V", "", "url", "tripId", "", "trackAdClickOrImpression", "(Ljava/lang/String;Ljava/lang/String;)V", "trackAdConversion", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/analytics/legacy/AdTrackingApi;", "Lws3/y;", "CONVERSION_URL", "Ljava/lang/String;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AdImpressionTrackingImpl implements AdImpressionTracking {
    public static final int $stable = 8;

    @NotNull
    private final String CONVERSION_URL;

    @NotNull
    private final AdTrackingApi adTrackingApi;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public AdImpressionTrackingImpl(@NotNull EndpointProviderInterface endpointProvider, @NotNull AdTrackingApi adTrackingApi, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(adTrackingApi, "adTrackingApi");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.endpointProvider = endpointProvider;
        this.adTrackingApi = adTrackingApi;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.CONVERSION_URL = "ads/hooklogic";
    }

    @Override // com.expedia.analytics.legacy.AdImpressionTracking
    public void trackAdClickOrImpression(String url, String tripId) {
        if (url == null || url.length() == 0) {
            return;
        }
        this.adTrackingApi.trackTravelAd(url, tripId).m255844n(this.observeOn).m255848s(this.subscribeOn).mo255791a(new NoOpObserver());
    }

    @Override // com.expedia.analytics.legacy.AdImpressionTracking
    public void trackAdConversion(@NotNull String tripId) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        trackAdClickOrImpression(this.endpointProvider.getE3EndpointUrl() + this.CONVERSION_URL, tripId);
    }
}
