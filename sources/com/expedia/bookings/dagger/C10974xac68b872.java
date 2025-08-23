package com.expedia.bookings.dagger;

import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import md0.UniversalProfileAdditionalTravelerContextInput;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.LegalInfoModule_Companion_ProvidesUniversalProfileAdditionalTravelerContextInputFactory */
/* loaded from: classes4.dex */
public final class C10974xac68b872 implements InterfaceC86007c<UniversalProfileAdditionalTravelerContextInput> {
    private final InterfaceC83974a<UniversalProfileContextProvider> universalProfileContextProvider;

    public C10974xac68b872(InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a) {
        this.universalProfileContextProvider = interfaceC83974a;
    }

    public static C10974xac68b872 create(InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a) {
        return new C10974xac68b872(interfaceC83974a);
    }

    public static UniversalProfileAdditionalTravelerContextInput providesUniversalProfileAdditionalTravelerContextInput(UniversalProfileContextProvider universalProfileContextProvider) {
        return (UniversalProfileAdditionalTravelerContextInput) C86010f.m270122e(LegalInfoModule.INSTANCE.providesUniversalProfileAdditionalTravelerContextInput(universalProfileContextProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalProfileAdditionalTravelerContextInput get() {
        return providesUniversalProfileAdditionalTravelerContextInput(this.universalProfileContextProvider.get());
    }
}
