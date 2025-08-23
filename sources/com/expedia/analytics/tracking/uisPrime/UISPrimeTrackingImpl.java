package com.expedia.analytics.tracking.uisPrime;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.TrackingData;
import com.expedia.analytics.tracking.helpers.TrackingProviders;
import com.expedia.analytics.tracking.helpers.TrackingProvidersEnum;
import com.expedia.bookings.data.abacus.AbacusResponse;
import com.expedia.bookings.data.abacus.AbacusTest;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.services.NonFatalLogger;
import com.expedia.cars.utils.CarConstants;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.google.gson.C19435m;
import com.google.gson.C19436n;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0001+B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ:\u0010\u000e\u001a\u00020\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J \u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J/\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0002\u0010#J(\u0010$\u001a\u00020\u000f2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J&\u0010'\u001a\u00020\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016JT\u0010)\u001a\u00020\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0018\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTrackingImpl;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "trackingBuilder", "Lcom/expedia/analytics/tracking/helpers/TrackingProviders;", "abacusResponse", "Lcom/expedia/bookings/data/abacus/AbacusResponse;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "nonFatalLogger", "Lcom/expedia/bookings/services/NonFatalLogger;", "userDataProvider", "Lcom/expedia/analytics/tracking/uisPrime/UserDataProvider;", "<init>", "(Lcom/expedia/analytics/tracking/helpers/TrackingProviders;Lcom/expedia/bookings/data/abacus/AbacusResponse;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/services/NonFatalLogger;Lcom/expedia/analytics/tracking/uisPrime/UserDataProvider;)V", "trackReferrer", "", "analytics", "", "Lkotlin/Pair;", "", CarConstants.KEY_PAGE_IDENTITY, "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "parentView", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/expedia/analytics/tracking/uisPrime/EventType;", "trackNativeTimeToInteract", "nativeTimeToInteract", "", "isHome", "", "trackPageUsableTime", "pageUsableTime", "", "nonSupplyOverHead", "(DLjava/lang/Double;Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;)V", "trackAbacusData", "abTests", "Lcom/expedia/bookings/platformfeatures/abacus/ABTest;", "mergeTraces", "traceIds", "trackMicroMessageWithReferrer", "analyticsMicroMessages", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UISPrimeTrackingImpl implements UISPrimeTracking {
    private static final int HOME_FUNNEL_LOCATION = 10;

    @NotNull
    private static final String HOME_LINE_OF_BUSINESS = "U";

    @NotNull
    private static final String HOME_PAGE_IDENTIFIER = "app.LaunchScreen";

    @NotNull
    private final AbacusResponse abacusResponse;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final NonFatalLogger nonFatalLogger;

    @NotNull
    private final TrackingProviders trackingBuilder;

    @NotNull
    private final UserDataProvider userDataProvider;

    public UISPrimeTrackingImpl(@NotNull TrackingProviders trackingBuilder, @NotNull AbacusResponse abacusResponse, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider, @NotNull NonFatalLogger nonFatalLogger, @NotNull UserDataProvider userDataProvider) {
        Intrinsics.checkNotNullParameter(trackingBuilder, "trackingBuilder");
        Intrinsics.checkNotNullParameter(abacusResponse, "abacusResponse");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        Intrinsics.checkNotNullParameter(userDataProvider, "userDataProvider");
        this.trackingBuilder = trackingBuilder;
        this.abacusResponse = abacusResponse;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        this.nonFatalLogger = nonFatalLogger;
        this.userDataProvider = userDataProvider;
    }

    private final boolean isHome(UISPrimeData.PageIdentity pageIdentity) {
        return Intrinsics.m123810e(pageIdentity.getPageIdentifier(), HOME_PAGE_IDENTIFIER) && pageIdentity.getFunnelLocation() == 10 && Intrinsics.m123810e(pageIdentity.getLineOfBusiness(), "U");
    }

    @Override // com.expedia.analytics.tracking.uisPrime.UISPrimeTracking
    public void mergeTraces(@NotNull List<String> traceIds, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView) {
        Intrinsics.checkNotNullParameter(traceIds, "traceIds");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.trackingBuilder.usingProviders(C41062e.m123518e(TrackingProvidersEnum.UISPrime)).withData(CollectionsKt.m123320W0(C41063f.m123530q(pageIdentity, parentView), new UISPrimeData.UISPrimeMergeTraceIdContent(traceIds))).track();
    }

    @Override // com.expedia.analytics.tracking.uisPrime.UISPrimeTracking
    public void trackAbacusData(@NotNull List<ABTest> abTests, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView) {
        Intrinsics.checkNotNullParameter(abTests, "abTests");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        ArrayList<AbacusTest> arrayList = new ArrayList();
        Iterator<T> it = abTests.iterator();
        while (it.hasNext()) {
            arrayList.add(this.abacusResponse.testForKey((ABTest) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (AbacusTest abacusTest : arrayList) {
            if (abacusTest != null) {
                arrayList2.add(new UISPrimeData.UISPrimeAbacusMetrics(abacusTest.f48281id, abacusTest.instanceId, abacusTest.value, this.deviceUserAgentIdProvider.getDuaid(), 0, null, 48, null));
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        this.trackingBuilder.usingProviders(C41062e.m123518e(TrackingProvidersEnum.UISPrime)).withData(CollectionsKt.m123319V0(C41063f.m123530q(pageIdentity, parentView), arrayList2)).track();
    }

    @Override // com.expedia.analytics.tracking.uisPrime.UISPrimeTracking
    public void trackMicroMessageWithReferrer(@NotNull List<Pair<String, String>> analytics, @NotNull List<Pair<String, String>> analyticsMicroMessages, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(analyticsMicroMessages, "analyticsMicroMessages");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = analytics.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(new UISPrimeData.UISPrimeReferrer((String) pair.m122970e(), (String) pair.m122971f(), eventType.getType()));
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            Iterator<T> it4 = analyticsMicroMessages.iterator();
            while (it4.hasNext()) {
                Pair pair2 = (Pair) it4.next();
                C19435m c19435mM53956k = C19436n.m53978d((String) pair2.m122971f()).m53956k();
                String str = (String) pair2.m122970e();
                Intrinsics.m123812g(c19435mM53956k);
                arrayList2.add(new AnalyticsMicroMessage(str, c19435mM53956k));
            }
        } catch (JsonSyntaxException e14) {
            this.nonFatalLogger.log("Flight trackCheckOutButtonClick, uisPrimeMessages \n " + e14.getMessage());
        }
        this.trackingBuilder.usingProviders(C41062e.m123518e(TrackingProvidersEnum.UISPrime)).withData(CollectionsKt.m123319V0(CollectionsKt.m123319V0(C41063f.m123530q(pageIdentity, parentView, this.userDataProvider.getUserData()), arrayList), arrayList2)).track();
    }

    @Override // com.expedia.analytics.tracking.uisPrime.UISPrimeTracking
    public void trackNativeTimeToInteract(long nativeTimeToInteract, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView) {
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        TrackingData trackingDataUsingProviders = this.trackingBuilder.usingProviders(C41062e.m123518e(TrackingProvidersEnum.UISPrime));
        UISPrimeData.UISPrimeNativeTimeToInteractive uISPrimeNativeTimeToInteractive = new UISPrimeData.UISPrimeNativeTimeToInteractive(nativeTimeToInteract);
        UISPrimeData.UISPrimeEvent uISPrimeEvent = new UISPrimeData.UISPrimeEvent("PerformanceMetricsPublished", null);
        if (!isHome(pageIdentity)) {
            uISPrimeEvent = null;
        }
        trackingDataUsingProviders.withData(C41063f.m123532s(pageIdentity, parentView, uISPrimeNativeTimeToInteractive, uISPrimeEvent)).track();
    }

    @Override // com.expedia.analytics.tracking.uisPrime.UISPrimeTracking
    public void trackPageUsableTime(double pageUsableTime, Double nonSupplyOverHead, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView) {
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        TrackingData trackingDataUsingProviders = this.trackingBuilder.usingProviders(C41062e.m123518e(TrackingProvidersEnum.UISPrime));
        ArrayList arrayListM123521h = C41063f.m123521h(pageIdentity, parentView);
        if (nonSupplyOverHead != null) {
            arrayListM123521h.add(new UISPrimeData.UISPrimeNonSupplyOverheadMetrics(nonSupplyOverHead.doubleValue(), null, 2, null));
        }
        trackingDataUsingProviders.withData(CollectionsKt.m123320W0(arrayListM123521h, new UISPrimeData.UISPrimePageUsableMetrics(pageUsableTime, null, 2, null))).track();
    }

    @Override // com.expedia.analytics.tracking.uisPrime.UISPrimeTracking
    public void trackReferrer(@NotNull List<Pair<String, String>> analytics, @NotNull UISPrimeData.PageIdentity pageIdentity, @NotNull UISPrimeData.ParentView parentView, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = analytics.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(new UISPrimeData.UISPrimeReferrer((String) pair.m122970e(), (String) pair.m122971f(), eventType.getType()));
        }
        this.trackingBuilder.usingProviders(C41062e.m123518e(TrackingProvidersEnum.UISPrime)).withData(CollectionsKt.m123319V0(C41063f.m123530q(pageIdentity, parentView, this.userDataProvider.getUserData()), arrayList)).track();
    }
}
