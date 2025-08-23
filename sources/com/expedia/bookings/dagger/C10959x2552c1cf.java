package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideUniqueId$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10959x2552c1cf implements InterfaceC86007c<String> {
    private final InterfaceC83974a<ItinIdentifier> itinIdentifierProvider;
    private final ItinScreenModule module;

    public C10959x2552c1cf(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinIdentifier> interfaceC83974a) {
        this.module = itinScreenModule;
        this.itinIdentifierProvider = interfaceC83974a;
    }

    public static C10959x2552c1cf create(ItinScreenModule itinScreenModule, InterfaceC83974a<ItinIdentifier> interfaceC83974a) {
        return new C10959x2552c1cf(itinScreenModule, interfaceC83974a);
    }

    public static String provideUniqueId$project_travelocityRelease(ItinScreenModule itinScreenModule, ItinIdentifier itinIdentifier) {
        return (String) C86010f.m270122e(itinScreenModule.provideUniqueId$project_travelocityRelease(itinIdentifier));
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return provideUniqueId$project_travelocityRelease(this.module, this.itinIdentifierProvider.get());
    }
}
