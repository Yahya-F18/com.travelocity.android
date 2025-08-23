package com.expedia.bookings.androidcommon.trips;

import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.utils.SnackbarProvider;
import com.expedia.bookings.data.sdui.trips.SDUITripsToastFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TripsViewDataHandlerImpl_Factory implements InterfaceC86007c<TripsViewDataHandlerImpl> {
    private final InterfaceC83974a<AnalyticsLogger> analyticsLoggerProvider;
    private final InterfaceC83974a<TripsSnackbarViewModelFactory> snackbarFactoryProvider;
    private final InterfaceC83974a<SnackbarProvider> snackbarProvider;
    private final InterfaceC83974a<SDUITripsToastFactory> toastFactoryProvider;

    public TripsViewDataHandlerImpl_Factory(InterfaceC83974a<SnackbarProvider> interfaceC83974a, InterfaceC83974a<SDUITripsToastFactory> interfaceC83974a2, InterfaceC83974a<TripsSnackbarViewModelFactory> interfaceC83974a3, InterfaceC83974a<AnalyticsLogger> interfaceC83974a4) {
        this.snackbarProvider = interfaceC83974a;
        this.toastFactoryProvider = interfaceC83974a2;
        this.snackbarFactoryProvider = interfaceC83974a3;
        this.analyticsLoggerProvider = interfaceC83974a4;
    }

    public static TripsViewDataHandlerImpl_Factory create(InterfaceC83974a<SnackbarProvider> interfaceC83974a, InterfaceC83974a<SDUITripsToastFactory> interfaceC83974a2, InterfaceC83974a<TripsSnackbarViewModelFactory> interfaceC83974a3, InterfaceC83974a<AnalyticsLogger> interfaceC83974a4) {
        return new TripsViewDataHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static TripsViewDataHandlerImpl newInstance(SnackbarProvider snackbarProvider, SDUITripsToastFactory sDUITripsToastFactory, TripsSnackbarViewModelFactory tripsSnackbarViewModelFactory, AnalyticsLogger analyticsLogger) {
        return new TripsViewDataHandlerImpl(snackbarProvider, sDUITripsToastFactory, tripsSnackbarViewModelFactory, analyticsLogger);
    }

    @Override // xt3.InterfaceC83974a
    public TripsViewDataHandlerImpl get() {
        return newInstance(this.snackbarProvider.get(), this.toastFactoryProvider.get(), this.snackbarFactoryProvider.get(), this.analyticsLoggerProvider.get());
    }
}
