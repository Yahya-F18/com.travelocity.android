package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.universallogin.UniversalLoginTrustWidgetProvider;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.UniversalLoginModule_ProvideUniversalLoginTrustWidgetProviderFactory */
/* loaded from: classes4.dex */
public final class C11052xb7742d67 implements InterfaceC86007c<UniversalLoginTrustWidgetProvider> {
    private final InterfaceC83974a<Context> contextProvider;
    private final UniversalLoginModule module;

    public C11052xb7742d67(UniversalLoginModule universalLoginModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = universalLoginModule;
        this.contextProvider = interfaceC83974a;
    }

    public static C11052xb7742d67 create(UniversalLoginModule universalLoginModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new C11052xb7742d67(universalLoginModule, interfaceC83974a);
    }

    public static UniversalLoginTrustWidgetProvider provideUniversalLoginTrustWidgetProvider(UniversalLoginModule universalLoginModule, Context context) {
        return (UniversalLoginTrustWidgetProvider) C86010f.m270122e(universalLoginModule.provideUniversalLoginTrustWidgetProvider(context));
    }

    @Override // xt3.InterfaceC83974a
    public UniversalLoginTrustWidgetProvider get() {
        return provideUniversalLoginTrustWidgetProvider(this.module, this.contextProvider.get());
    }
}
