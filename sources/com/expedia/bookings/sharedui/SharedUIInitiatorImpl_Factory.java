package com.expedia.bookings.sharedui;

import android.content.Context;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.hotels.utils.HotelExposureInputs;
import hz2.C33416e;
import pj0.InterfaceC60322c;
import tj0.InterfaceC72636a0;
import tj0.InterfaceC72640c0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74570b;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74582n;
import tz2.InterfaceC74584p;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SharedUIInitiatorImpl_Factory implements InterfaceC86007c<SharedUIInitiatorImpl> {
    private final InterfaceC83974a<InterfaceC60322c> analyticsProvider;
    private final InterfaceC83974a<InterfaceC74570b> apolloInterceptorsProvider;
    private final InterfaceC83974a<InterfaceC74571c> clientInfoProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<InterfaceC74582n> experienceApiProvider;
    private final InterfaceC83974a<AbstractC74583o> experimentProvider;
    private final InterfaceC83974a<HotelExposureInputs> hotelInputsProvider;
    private final InterfaceC83974a<InterfaceC74584p> httpClientProvider;
    private final InterfaceC83974a<InterfaceC72640c0> performanceTrackableProvider;
    private final InterfaceC83974a<InterfaceC72636a0> performanceTrackerProvider;
    private final InterfaceC83974a<C33416e> sharedUIProvider;
    private final InterfaceC83974a<InterfaceC77835d> signalsProvider;
    private final InterfaceC83974a<InterfaceC74589u> telemetryProvider;
    private final InterfaceC83974a<InterfaceC74591w> trackingProvider;

    public SharedUIInitiatorImpl_Factory(InterfaceC83974a<InterfaceC74584p> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<InterfaceC74582n> interfaceC83974a3, InterfaceC83974a<InterfaceC74591w> interfaceC83974a4, InterfaceC83974a<InterfaceC60322c> interfaceC83974a5, InterfaceC83974a<InterfaceC74589u> interfaceC83974a6, InterfaceC83974a<InterfaceC74570b> interfaceC83974a7, InterfaceC83974a<Context> interfaceC83974a8, InterfaceC83974a<C33416e> interfaceC83974a9, InterfaceC83974a<HotelExposureInputs> interfaceC83974a10, InterfaceC83974a<AbstractC74583o> interfaceC83974a11, InterfaceC83974a<InterfaceC74571c> interfaceC83974a12, InterfaceC83974a<InterfaceC77835d> interfaceC83974a13, InterfaceC83974a<InterfaceC72636a0> interfaceC83974a14, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a15) {
        this.httpClientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.experienceApiProvider = interfaceC83974a3;
        this.trackingProvider = interfaceC83974a4;
        this.analyticsProvider = interfaceC83974a5;
        this.telemetryProvider = interfaceC83974a6;
        this.apolloInterceptorsProvider = interfaceC83974a7;
        this.contextProvider = interfaceC83974a8;
        this.sharedUIProvider = interfaceC83974a9;
        this.hotelInputsProvider = interfaceC83974a10;
        this.experimentProvider = interfaceC83974a11;
        this.clientInfoProvider = interfaceC83974a12;
        this.signalsProvider = interfaceC83974a13;
        this.performanceTrackerProvider = interfaceC83974a14;
        this.performanceTrackableProvider = interfaceC83974a15;
    }

    public static SharedUIInitiatorImpl_Factory create(InterfaceC83974a<InterfaceC74584p> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<InterfaceC74582n> interfaceC83974a3, InterfaceC83974a<InterfaceC74591w> interfaceC83974a4, InterfaceC83974a<InterfaceC60322c> interfaceC83974a5, InterfaceC83974a<InterfaceC74589u> interfaceC83974a6, InterfaceC83974a<InterfaceC74570b> interfaceC83974a7, InterfaceC83974a<Context> interfaceC83974a8, InterfaceC83974a<C33416e> interfaceC83974a9, InterfaceC83974a<HotelExposureInputs> interfaceC83974a10, InterfaceC83974a<AbstractC74583o> interfaceC83974a11, InterfaceC83974a<InterfaceC74571c> interfaceC83974a12, InterfaceC83974a<InterfaceC77835d> interfaceC83974a13, InterfaceC83974a<InterfaceC72636a0> interfaceC83974a14, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a15) {
        return new SharedUIInitiatorImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15);
    }

    public static SharedUIInitiatorImpl newInstance(InterfaceC74584p interfaceC74584p, BexApiContextInputProvider bexApiContextInputProvider, InterfaceC74582n interfaceC74582n, InterfaceC74591w interfaceC74591w, InterfaceC60322c interfaceC60322c, InterfaceC74589u interfaceC74589u, InterfaceC74570b interfaceC74570b, Context context, C33416e c33416e, HotelExposureInputs hotelExposureInputs, AbstractC74583o abstractC74583o, InterfaceC74571c interfaceC74571c, InterfaceC77835d interfaceC77835d, InterfaceC72636a0 interfaceC72636a0, InterfaceC72640c0 interfaceC72640c0) {
        return new SharedUIInitiatorImpl(interfaceC74584p, bexApiContextInputProvider, interfaceC74582n, interfaceC74591w, interfaceC60322c, interfaceC74589u, interfaceC74570b, context, c33416e, hotelExposureInputs, abstractC74583o, interfaceC74571c, interfaceC77835d, interfaceC72636a0, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public SharedUIInitiatorImpl get() {
        return newInstance(this.httpClientProvider.get(), this.contextInputProvider.get(), this.experienceApiProvider.get(), this.trackingProvider.get(), this.analyticsProvider.get(), this.telemetryProvider.get(), this.apolloInterceptorsProvider.get(), this.contextProvider.get(), this.sharedUIProvider.get(), this.hotelInputsProvider.get(), this.experimentProvider.get(), this.clientInfoProvider.get(), this.signalsProvider.get(), this.performanceTrackerProvider.get(), this.performanceTrackableProvider.get());
    }
}
