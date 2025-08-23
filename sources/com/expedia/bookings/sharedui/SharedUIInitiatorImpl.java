package com.expedia.bookings.sharedui;

import android.content.Context;
import com.expedia.bookings.apollographql.type.ExposureInput;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.hotels.utils.HotelExposureInputs;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import pj0.InterfaceC60322c;
import tj0.InterfaceC72636a0;
import tj0.InterfaceC72640c0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74570b;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74575g;
import tz2.InterfaceC74582n;
import tz2.InterfaceC74584p;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;

/* compiled from: SharedUIInitiator.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0081\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010*R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010+R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010-R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010/R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00100R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00101R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00102R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/sharedui/SharedUIInitiatorImpl;", "Lcom/expedia/bookings/sharedui/SharedUIInitiator;", "Ltz2/p;", "httpClientProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Ltz2/n;", "experienceApiProvider", "Ltz2/w;", "trackingProvider", "Lpj0/c;", "analyticsProvider", "Ltz2/u;", "telemetryProvider", "Ltz2/b;", "apolloInterceptorsProvider", "Landroid/content/Context;", "context", "Lhz2/e;", "sharedUI", "Lcom/expedia/hotels/utils/HotelExposureInputs;", "hotelInputs", "Ltz2/o;", "experimentProvider", "Ltz2/c;", "clientInfoProvider", "Lvj0/d;", "signalsProvider", "Ltj0/a0;", "performanceTrackerProvider", "Ltj0/c0;", "performanceTrackableProvider", "<init>", "(Ltz2/p;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Ltz2/n;Ltz2/w;Lpj0/c;Ltz2/u;Ltz2/b;Landroid/content/Context;Lhz2/e;Lcom/expedia/hotels/utils/HotelExposureInputs;Ltz2/o;Ltz2/c;Lvj0/d;Ltj0/a0;Ltj0/c0;)V", "", "init", "()V", "Ltz2/p;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Ltz2/n;", "Ltz2/w;", "Lpj0/c;", "Ltz2/u;", "Ltz2/b;", "Landroid/content/Context;", "Lhz2/e;", "Lcom/expedia/hotels/utils/HotelExposureInputs;", "Ltz2/o;", "Ltz2/c;", "Lvj0/d;", "Ltj0/a0;", "Ltj0/c0;", "", "initialized", "Z", "isInitialized", "()Z", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SharedUIInitiatorImpl implements SharedUIInitiator {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC60322c analyticsProvider;

    @NotNull
    private final InterfaceC74570b apolloInterceptorsProvider;

    @NotNull
    private final InterfaceC74571c clientInfoProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    @NotNull
    private final InterfaceC74582n experienceApiProvider;

    @NotNull
    private final AbstractC74583o experimentProvider;

    @NotNull
    private final HotelExposureInputs hotelInputs;

    @NotNull
    private final InterfaceC74584p httpClientProvider;
    private boolean initialized;

    @NotNull
    private final InterfaceC72640c0 performanceTrackableProvider;

    @NotNull
    private final InterfaceC72636a0 performanceTrackerProvider;

    @NotNull
    private final C33416e sharedUI;

    @NotNull
    private final InterfaceC77835d signalsProvider;

    @NotNull
    private final InterfaceC74589u telemetryProvider;

    @NotNull
    private final InterfaceC74591w trackingProvider;

    public SharedUIInitiatorImpl(@NotNull InterfaceC74584p httpClientProvider, @NotNull BexApiContextInputProvider contextInputProvider, @NotNull InterfaceC74582n experienceApiProvider, @NotNull InterfaceC74591w trackingProvider, @NotNull InterfaceC60322c analyticsProvider, @NotNull InterfaceC74589u telemetryProvider, @NotNull InterfaceC74570b apolloInterceptorsProvider, @NotNull Context context, @NotNull C33416e sharedUI, @NotNull HotelExposureInputs hotelInputs, @NotNull AbstractC74583o experimentProvider, @NotNull InterfaceC74571c clientInfoProvider, @NotNull InterfaceC77835d signalsProvider, @NotNull InterfaceC72636a0 performanceTrackerProvider, @NotNull InterfaceC72640c0 performanceTrackableProvider) {
        Intrinsics.checkNotNullParameter(httpClientProvider, "httpClientProvider");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(experienceApiProvider, "experienceApiProvider");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(analyticsProvider, "analyticsProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(apolloInterceptorsProvider, "apolloInterceptorsProvider");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharedUI, "sharedUI");
        Intrinsics.checkNotNullParameter(hotelInputs, "hotelInputs");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        Intrinsics.checkNotNullParameter(clientInfoProvider, "clientInfoProvider");
        Intrinsics.checkNotNullParameter(signalsProvider, "signalsProvider");
        Intrinsics.checkNotNullParameter(performanceTrackerProvider, "performanceTrackerProvider");
        Intrinsics.checkNotNullParameter(performanceTrackableProvider, "performanceTrackableProvider");
        this.httpClientProvider = httpClientProvider;
        this.contextInputProvider = contextInputProvider;
        this.experienceApiProvider = experienceApiProvider;
        this.trackingProvider = trackingProvider;
        this.analyticsProvider = analyticsProvider;
        this.telemetryProvider = telemetryProvider;
        this.apolloInterceptorsProvider = apolloInterceptorsProvider;
        this.context = context;
        this.sharedUI = sharedUI;
        this.hotelInputs = hotelInputs;
        this.experimentProvider = experimentProvider;
        this.clientInfoProvider = clientInfoProvider;
        this.signalsProvider = signalsProvider;
        this.performanceTrackerProvider = performanceTrackerProvider;
        this.performanceTrackableProvider = performanceTrackableProvider;
    }

    @Override // com.expedia.bookings.sharedui.SharedUIInitiator
    public void init() {
        if (this.initialized) {
            return;
        }
        this.initialized = true;
        C33416e c33416e = this.sharedUI;
        InterfaceC74571c interfaceC74571c = this.clientInfoProvider;
        InterfaceC74575g interfaceC74575g = new InterfaceC74575g() { // from class: com.expedia.bookings.sharedui.SharedUIInitiatorImpl.init.1
            @Override // tz2.InterfaceC74575g
            public ContextInput contextInput() {
                List<ExposureInput> listT1 = CollectionsKt.m123358t1(SharedUIInitiatorImpl.this.hotelInputs.getExposureInputs());
                SharedUIInitiatorImpl.this.hotelInputs.addSharedUIUnits(listT1);
                List<ExposureInput> list = listT1;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (ExposureInput exposureInput : list) {
                    arrayList.add(new md0.ExposureInput(exposureInput.getBucket(), exposureInput.getId()));
                }
                return SharedUIInitiatorImpl.this.contextInputProvider.createContextInput(arrayList);
            }
        };
        InterfaceC74584p interfaceC74584p = this.httpClientProvider;
        InterfaceC74582n interfaceC74582n = this.experienceApiProvider;
        InterfaceC74591w interfaceC74591w = this.trackingProvider;
        InterfaceC60322c interfaceC60322c = this.analyticsProvider;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        InterfaceC74570b interfaceC74570b = this.apolloInterceptorsProvider;
        Context context = this.context;
        C33416e.m99019l(c33416e, interfaceC74571c, null, this.signalsProvider, null, this.experimentProvider, interfaceC74575g, interfaceC74584p, interfaceC74582n, interfaceC74591w, interfaceC60322c, interfaceC74589u, interfaceC74570b, this.performanceTrackerProvider, this.performanceTrackableProvider, context, 10, null);
    }

    @Override // com.expedia.bookings.sharedui.SharedUIInitiator
    /* renamed from: isInitialized, reason: from getter */
    public boolean getInitialized() {
        return this.initialized;
    }
}
