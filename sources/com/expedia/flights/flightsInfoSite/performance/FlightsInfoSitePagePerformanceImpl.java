package com.expedia.flights.flightsInfoSite.performance;

import c32.EnumC7468c;
import com.expedia.analytics.RemoteLoggerExtensionsKt;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.androidcommon.utils.PageUsableData;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUnload;

/* compiled from: FlightsInfoSitePagePerformanceImpl.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J+\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010 R.\u0010$\u001a\u001c\u0012\u0004\u0012\u00020\u0013\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010\u00170\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010&\u001a\u00020#8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b,\u0010\u0010\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSitePagePerformanceImpl;", "Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSitePagePerformance;", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "pageUsableData", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSiteKeyComponents;", "flightsInfoSiteKeyComponents", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PageUsableData;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Ltj0/c0;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSiteKeyComponents;)V", "", "initialisePageKeyComponents", "()V", "reportRunningExperiments", "onScreenViewInit", "Lc32/c;", "flightsComponentsKey", "", "tripType", "", "supplyOverhead", "onScreenViewLoaded", "(Lc32/c;Ljava/lang/String;Ljava/lang/Long;)V", "onScreenViewCleared", "Lcom/expedia/bookings/androidcommon/utils/PageUsableData;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Ltj0/c0;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/flights/flightsInfoSite/performance/FlightsInfoSiteKeyComponents;", "", "Lkotlin/Pair;", "", "pageUsableKeyComponents", "Ljava/util/Map;", "shouldLogPageUsableTime", "Z", "getShouldLogPageUsableTime", "()Z", "setShouldLogPageUsableTime", "(Z)V", "getShouldLogPageUsableTime$annotations", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsInfoSitePagePerformanceImpl implements FlightsInfoSitePagePerformance {
    public static final int $stable = 8;

    @NotNull
    private final FlightsInfoSiteKeyComponents flightsInfoSiteKeyComponents;

    @NotNull
    private final PageUsableData pageUsableData;

    @NotNull
    private final Map<EnumC7468c, Pair<Boolean, Long>> pageUsableKeyComponents;

    @NotNull
    private final RemoteLogger remoteLogger;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;
    private boolean shouldLogPageUsableTime;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public FlightsInfoSitePagePerformanceImpl(@NotNull PageUsableData pageUsableData, @NotNull RemoteLogger remoteLogger, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull FlightsInfoSiteKeyComponents flightsInfoSiteKeyComponents) {
        Intrinsics.checkNotNullParameter(pageUsableData, "pageUsableData");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(flightsInfoSiteKeyComponents, "flightsInfoSiteKeyComponents");
        this.pageUsableData = pageUsableData;
        this.remoteLogger = remoteLogger;
        this.rumTrackerProvider = rumTrackerProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.flightsInfoSiteKeyComponents = flightsInfoSiteKeyComponents;
        this.pageUsableKeyComponents = new LinkedHashMap();
        this.shouldLogPageUsableTime = true;
        initialisePageKeyComponents();
        reportRunningExperiments();
    }

    private final void initialisePageKeyComponents() {
        Map<EnumC7468c, Pair<Boolean, Long>> map = this.pageUsableKeyComponents;
        EnumC7468c enumC7468c = EnumC7468c.f38592e;
        Boolean bool = Boolean.FALSE;
        map.put(enumC7468c, new Pair<>(bool, null));
        this.pageUsableKeyComponents.put(EnumC7468c.f38593f, new Pair<>(bool, null));
        this.pageUsableKeyComponents.put(EnumC7468c.f38594g, new Pair<>(bool, null));
    }

    private final void reportRunningExperiments() {
        if (this.shouldLogPageUsableTime) {
            RemoteLoggerExtensionsKt.addExperimentsToGlobalPropertiesIfRunning(this.remoteLogger, this.tnLEvaluator, TnLMVTValue.FLIGHTS_FIS_STEPPED_EXPERIENCE_TEST);
            RemoteLoggerExtensionsKt.addExperimentsToGlobalPropertiesIfRunning(this.remoteLogger, this.tnLEvaluator, TnLMVTValue.FLIGHTS_FSR_NEW_FLIGHT_DETAILS_CARD_TEST);
        }
    }

    public final boolean getShouldLogPageUsableTime() {
        return this.shouldLogPageUsableTime;
    }

    @Override // com.expedia.flights.flightsInfoSite.performance.FlightsInfoSitePagePerformance
    public void onScreenViewCleared() {
        this.rumTrackerProvider.trackEvent(new ViewUnload(ScreenId.FLIGHTS_INFOSITE.getId(), null, 2, null));
    }

    @Override // com.expedia.flights.flightsInfoSite.performance.FlightsInfoSitePagePerformance
    public void onScreenViewInit() {
        if (this.shouldLogPageUsableTime) {
            PageUsableData.markPageLoadStarted$default(this.pageUsableData, 0L, 1, null);
            InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
            ScreenId screenId = ScreenId.FLIGHTS_INFOSITE;
            interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.flightsInfoSiteKeyComponents.getComponentsIds(), null, 8, null));
        }
    }

    @Override // com.expedia.flights.flightsInfoSite.performance.FlightsInfoSitePagePerformance
    public void onScreenViewLoaded(@NotNull EnumC7468c flightsComponentsKey, String tripType, Long supplyOverhead) throws JSONException {
        Intrinsics.checkNotNullParameter(flightsComponentsKey, "flightsComponentsKey");
        if (this.shouldLogPageUsableTime) {
            this.pageUsableKeyComponents.put(flightsComponentsKey, new Pair<>(Boolean.TRUE, supplyOverhead));
            Collection<Pair<Boolean, Long>> collectionValues = this.pageUsableKeyComponents.values();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                Long l14 = (Long) ((Pair) it.next()).m122971f();
                if (l14 != null) {
                    arrayList.add(l14);
                }
            }
            Long l15 = (Long) CollectionsKt.m123308K0(arrayList);
            Collection<Pair<Boolean, Long>> collectionValues2 = this.pageUsableKeyComponents.values();
            if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                Iterator<T> it4 = collectionValues2.iterator();
                while (it4.hasNext()) {
                    if (!((Boolean) ((Pair) it4.next()).m122970e()).booleanValue()) {
                        return;
                    }
                }
            }
            PageUsableData.markAllViewsLoaded$default(this.pageUsableData, 0L, 1, null);
            Long loadTimeInMillis = this.pageUsableData.getLoadTimeInMillis();
            if (loadTimeInMillis != null) {
                long jLongValue = loadTimeInMillis.longValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("trip_type", tripType);
                jSONObject.put("put", jLongValue);
                jSONObject.put("pageName", FlightsConstants.FLIGHTS_RATE_DETAILS);
                if (l15 != null) {
                    long jLongValue2 = l15.longValue();
                    jSONObject.put("so", jLongValue2);
                    jSONObject.put("nso", jLongValue - jLongValue2);
                }
                this.remoteLogger.log(Log.Level.INFO, "page_usable", jSONObject);
            }
            this.shouldLogPageUsableTime = false;
        }
    }

    public final void setShouldLogPageUsableTime(boolean z14) {
        this.shouldLogPageUsableTime = z14;
    }

    public static /* synthetic */ void getShouldLogPageUsableTime$annotations() {
    }
}
