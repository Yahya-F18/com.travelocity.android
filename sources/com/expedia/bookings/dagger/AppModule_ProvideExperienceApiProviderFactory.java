package com.expedia.bookings.dagger;

import com.expedia.bookings.sharedui.BEXExperienceApiProvider;
import tz2.InterfaceC74582n;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideExperienceApiProviderFactory implements InterfaceC86007c<InterfaceC74582n> {
    private final InterfaceC83974a<BEXExperienceApiProvider> implProvider;

    public AppModule_ProvideExperienceApiProviderFactory(InterfaceC83974a<BEXExperienceApiProvider> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvideExperienceApiProviderFactory create(InterfaceC83974a<BEXExperienceApiProvider> interfaceC83974a) {
        return new AppModule_ProvideExperienceApiProviderFactory(interfaceC83974a);
    }

    public static InterfaceC74582n provideExperienceApiProvider(BEXExperienceApiProvider bEXExperienceApiProvider) {
        return (InterfaceC74582n) C86010f.m270122e(AppModule.INSTANCE.provideExperienceApiProvider(bEXExperienceApiProvider));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC74582n get() {
        return provideExperienceApiProvider(this.implProvider.get());
    }
}
