package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import kotlin.jvm.functions.Function2;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideFlightItinConfirmationTimingInfoViewModelFactory$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10843x4b209166 implements InterfaceC86007c<Function2<ItinFlight, Integer, ItinConfirmationTimingInfoViewModel>> {
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<IFetchResources> resourceSourceProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public C10843x4b209166(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2) {
        this.module = itinConfirmationScreenModule;
        this.stringSourceProvider = interfaceC83974a;
        this.resourceSourceProvider = interfaceC83974a2;
    }

    public static C10843x4b209166 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2) {
        return new C10843x4b209166(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2);
    }

    /* renamed from: provideFlightItinConfirmationTimingInfoViewModelFactory$trips_release */
    public static Function2<ItinFlight, Integer, ItinConfirmationTimingInfoViewModel> m40736xa0f0a346(ItinConfirmationScreenModule itinConfirmationScreenModule, StringSource stringSource, IFetchResources iFetchResources) {
        return (Function2) C86010f.m270122e(itinConfirmationScreenModule.m40725xa0f0a346(stringSource, iFetchResources));
    }

    @Override // xt3.InterfaceC83974a
    public Function2<ItinFlight, Integer, ItinConfirmationTimingInfoViewModel> get() {
        return m40736xa0f0a346(this.module, this.stringSourceProvider.get(), this.resourceSourceProvider.get());
    }
}
