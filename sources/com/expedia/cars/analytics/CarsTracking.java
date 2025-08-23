package com.expedia.cars.analytics;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarsTracking.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\bJ'\u0010\u000e\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\b\b\u0002\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/cars/analytics/CarsTracking;", "", "", "Ltl/j;", "analytics", "", "trackClick", "(Ljava/util/List;)V", "(Ltl/j;)V", "trackImpression", "Lcom/expedia/analytics/tracking/data/UISPrimeData;", C20312i.f69494e, "", "addPageIdentifier", "trackCustomEvents", "(Ljava/util/List;Z)V", "trackOmnitureEvent", "()V", "", "loadTimeInMillis", "trackPageUsableTime", "(J)V", "", "getPageName", "()Ljava/lang/String;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarsTracking {

    /* compiled from: CarsTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackCustomEvents$default(CarsTracking carsTracking, List list, boolean z14, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackCustomEvents");
            }
            if ((i14 & 2) != 0) {
                z14 = true;
            }
            carsTracking.trackCustomEvents(list, z14);
        }
    }

    @NotNull
    String getPageName();

    void trackClick(@NotNull List<CarAnalytics> analytics);

    void trackClick(@NotNull CarAnalytics analytics);

    void trackCustomEvents(@NotNull List<? extends UISPrimeData> messages, boolean addPageIdentifier);

    void trackImpression(@NotNull CarAnalytics analytics);

    void trackOmnitureEvent();

    void trackPageUsableTime(long loadTimeInMillis);
}
