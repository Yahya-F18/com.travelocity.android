package com.expedia.bookings.sdui.fullscreendialog;

import androidx.view.C4095g1;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.util.ScreenDimensionProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class TripsFullScreenDialogFragment_MembersInjector implements InterfaceC53110b<TripsFullScreenDialogFragment> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<ScreenDimensionProvider> screenDimensionProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public TripsFullScreenDialogFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<AnalyticsLogger> interfaceC83974a2, InterfaceC83974a<ScreenDimensionProvider> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.analyticsLoggerProvider = interfaceC83974a2;
        this.screenDimensionProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<TripsFullScreenDialogFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<AnalyticsLogger> interfaceC83974a2, InterfaceC83974a<ScreenDimensionProvider> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4) {
        return new TripsFullScreenDialogFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectAnalyticsLogger(TripsFullScreenDialogFragment tripsFullScreenDialogFragment, AnalyticsLogger analyticsLogger) {
        tripsFullScreenDialogFragment.analyticsLogger = analyticsLogger;
    }

    public static void injectScreenDimensionProvider(TripsFullScreenDialogFragment tripsFullScreenDialogFragment, ScreenDimensionProvider screenDimensionProvider) {
        tripsFullScreenDialogFragment.screenDimensionProvider = screenDimensionProvider;
    }

    public static void injectTnLEvaluator(TripsFullScreenDialogFragment tripsFullScreenDialogFragment, TnLEvaluator tnLEvaluator) {
        tripsFullScreenDialogFragment.tnLEvaluator = tnLEvaluator;
    }

    public static void injectViewModelFactory(TripsFullScreenDialogFragment tripsFullScreenDialogFragment, C4095g1.c cVar) {
        tripsFullScreenDialogFragment.viewModelFactory = cVar;
    }

    public void injectMembers(TripsFullScreenDialogFragment tripsFullScreenDialogFragment) {
        injectViewModelFactory(tripsFullScreenDialogFragment, this.viewModelFactoryProvider.get());
        injectAnalyticsLogger(tripsFullScreenDialogFragment, this.analyticsLoggerProvider.get());
        injectScreenDimensionProvider(tripsFullScreenDialogFragment, this.screenDimensionProvider.get());
        injectTnLEvaluator(tripsFullScreenDialogFragment, this.tnLEvaluatorProvider.get());
    }
}
