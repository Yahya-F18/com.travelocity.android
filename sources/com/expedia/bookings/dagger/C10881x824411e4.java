package com.expedia.bookings.dagger;

import androidx.appcompat.app.AppCompatActivity;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinErrorId$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10881x824411e4 implements InterfaceC86007c<String> {
    private final InterfaceC83974a<AppCompatActivity> appCompatActivityProvider;
    private final ItinConfirmationScreenModule module;

    public C10881x824411e4(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.appCompatActivityProvider = interfaceC83974a;
    }

    public static C10881x824411e4 create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new C10881x824411e4(itinConfirmationScreenModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public String get() {
        return this.module.provideItinErrorId$trips_release(this.appCompatActivityProvider.get());
    }
}
