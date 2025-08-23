package com.expedia.trips.template.error;

import com.expedia.bookings.androidcommon.utils.network.EGNetworkStatusProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class TripsTemplateErrorViewModel_Factory implements InterfaceC86007c<TripsTemplateErrorViewModel> {
    private final InterfaceC83974a<EGNetworkStatusProvider> networkStatusProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public TripsTemplateErrorViewModel_Factory(InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        this.networkStatusProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
        this.tnLEvaluatorProvider = interfaceC83974a3;
    }

    public static TripsTemplateErrorViewModel_Factory create(InterfaceC83974a<EGNetworkStatusProvider> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3) {
        return new TripsTemplateErrorViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TripsTemplateErrorViewModel newInstance(EGNetworkStatusProvider eGNetworkStatusProvider, StringSource stringSource, TnLEvaluator tnLEvaluator) {
        return new TripsTemplateErrorViewModel(eGNetworkStatusProvider, stringSource, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public TripsTemplateErrorViewModel get() {
        return newInstance(this.networkStatusProvider.get(), this.stringSourceProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
