package com.expedia.bookings.dagger;

import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import md0.UniversalProfileContextInput;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.HelpFeedbackModule_Companion_ProvidesUniversalProfileContextInputFactory */
/* loaded from: classes4.dex */
public final class C10805xfc876ebf implements InterfaceC86007c<UniversalProfileContextInput> {
    private final InterfaceC83974a<UniversalProfileContextProvider> universalProfileContextProvider;

    public C10805xfc876ebf(InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a) {
        this.universalProfileContextProvider = interfaceC83974a;
    }

    public static C10805xfc876ebf create(InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a) {
        return new C10805xfc876ebf(interfaceC83974a);
    }

    public static UniversalProfileContextInput providesUniversalProfileContextInput(UniversalProfileContextProvider universalProfileContextProvider) {
        return (UniversalProfileContextInput) C86010f.m270122e(HelpFeedbackModule.INSTANCE.providesUniversalProfileContextInput(universalProfileContextProvider));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalProfileContextInput get() {
        return providesUniversalProfileContextInput(this.universalProfileContextProvider.get());
    }
}
