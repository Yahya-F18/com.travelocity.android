package com.expedia.analytics.tracking.uisPrime;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.cars.utils.CarConstants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeTracking.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J1\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¢\u0006\u0002\u0010\u000eJ(\u0010\u000f\u001a\u00020\u00032\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J:\u0010\u0013\u001a\u00020\u00032\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00150\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H&J&\u0010\u0019\u001a\u00020\u00032\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&JT\u0010\u001b\u001a\u00020\u00032\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00150\u00112\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00150\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H&¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "", "trackNativeTimeToInteract", "", "nativeTimeToInteract", "", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "parentView", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "trackPageUsableTime", "pageUsableTime", "", "nonSupplyOverHead", "(DLjava/lang/Double;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;)V", "trackAbacusData", "abTests", "", "Lcom/expedia/bookings/platformfeatures/abacus/ABTest;", "trackReferrer", "analytics", "Lkotlin/Pair;", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "mergeTraces", "traceIds", "trackMicroMessageWithReferrer", "analyticsMicroMessages", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UISPrimeTracking {

    /* compiled from: UISPrimeTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackPageUsableTime$default(UISPrimeTracking uISPrimeTracking, double d14, Double d15, UISPrimeData.PageIdentity pageIdentity, UISPrimeData.ParentView parentView, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackPageUsableTime");
            }
            if ((i14 & 2) != 0) {
                d15 = null;
            }
            uISPrimeTracking.trackPageUsableTime(d14, d15, pageIdentity, parentView);
        }
    }

    void mergeTraces(@NotNull List<String> traceIds, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView);

    void trackAbacusData(@NotNull List<ABTest> abTests, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView);

    void trackMicroMessageWithReferrer(@NotNull List<Pair<String, String>> analytics, @NotNull List<Pair<String, String>> analyticsMicroMessages, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView, @NotNull EventType eventType);

    void trackNativeTimeToInteract(long nativeTimeToInteract, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView);

    void trackPageUsableTime(double pageUsableTime, Double nonSupplyOverHead, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView);

    void trackReferrer(@NotNull List<Pair<String, String>> analytics, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView, @NotNull EventType eventType);
}
