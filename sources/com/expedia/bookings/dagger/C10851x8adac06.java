package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideHotelItinConfirmationTimingInfoViewModel$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10851x8adac06 implements InterfaceC86007c<ItinConfirmationTimingInfoViewModel> {
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final ItinConfirmationScreenModule module;
    private final InterfaceC83974a<ItinConfirmationRepository> repositoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public C10851x8adac06(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.module = itinConfirmationScreenModule;
        this.repositoryProvider = interfaceC83974a;
        this.itinIdentifierProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
    }

    public static C10851x8adac06 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<ItinConfirmationRepository> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new C10851x8adac06(itinConfirmationScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ItinConfirmationTimingInfoViewModel provideHotelItinConfirmationTimingInfoViewModel$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule, ItinConfirmationRepository itinConfirmationRepository, ItinIdentifier itinIdentifier, StringSource stringSource) {
        return (ItinConfirmationTimingInfoViewModel) C86010f.m270122e(itinConfirmationScreenModule.provideHotelItinConfirmationTimingInfoViewModel$trips_release(itinConfirmationRepository, itinIdentifier, stringSource));
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationTimingInfoViewModel get() {
        return provideHotelItinConfirmationTimingInfoViewModel$trips_release(this.module, this.repositoryProvider.get(), this.itinIdentifierProvider.get(), this.stringSourceProvider.get());
    }
}
