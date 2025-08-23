package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinProductFinder;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideTripProduct$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10955x79f4bcf9 implements InterfaceC86007c<TripProducts> {
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final InterfaceC83974a<ItinSource> jsonUtilProvider;
    private final ItinScreenModule module;
    private final InterfaceC83974a<ItinProductFinder> productFinderProvider;

    public C10955x79f4bcf9(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinSource> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<ItinProductFinder> interfaceC83974a3) {
        this.module = itinScreenModule;
        this.jsonUtilProvider = interfaceC83974a;
        this.itinIdentifierProvider = interfaceC83974a2;
        this.productFinderProvider = interfaceC83974a3;
    }

    public static C10955x79f4bcf9 create(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinSource> interfaceC83974a, InterfaceC83974a<ItinIdentifier> interfaceC83974a2, InterfaceC83974a<ItinProductFinder> interfaceC83974a3) {
        return new C10955x79f4bcf9(itinScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    @Override // xt3.InterfaceC83974a
    public TripProducts get() {
        return this.module.provideTripProduct$project_travelocityRelease(this.jsonUtilProvider.get(), this.itinIdentifierProvider.get(), this.productFinderProvider.get());
    }
}
