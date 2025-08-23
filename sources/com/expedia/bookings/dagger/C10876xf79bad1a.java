package com.expedia.bookings.dagger;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationType$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10876xf79bad1a implements InterfaceC86007c<ItinConfirmationType> {
    private final InterfaceC83974a<AppCompatActivity> appCompatActivityProvider;
    private final ItinConfirmationScreenModule module;

    public C10876xf79bad1a(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.module = itinConfirmationScreenModule;
        this.appCompatActivityProvider = interfaceC83974a;
    }

    public static C10876xf79bad1a create(ItinConfirmationScreenModule itinConfirmationScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new C10876xf79bad1a(itinConfirmationScreenModule, interfaceC83974a);
    }

    @Override // xt3.InterfaceC83974a
    public ItinConfirmationType get() {
        return this.module.provideItinConfirmationType$trips_release(this.appCompatActivityProvider.get());
    }
}
