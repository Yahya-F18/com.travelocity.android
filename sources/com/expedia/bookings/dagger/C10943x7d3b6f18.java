package com.expedia.bookings.dagger;

import android.content.Intent;
import com.expedia.bookings.itin.tripstore.data.NameAddress;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideNameAddress$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10943x7d3b6f18 implements InterfaceC86007c<NameAddress> {
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<Intent> intentProvider;
    private final ItinScreenModule module;

    public C10943x7d3b6f18(ItinScreenModule itinScreenModule, InterfaceC83974a<Intent> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        this.module = itinScreenModule;
        this.intentProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
    }

    public static C10943x7d3b6f18 create(ItinScreenModule itinScreenModule, InterfaceC83974a<Intent> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2) {
        return new C10943x7d3b6f18(itinScreenModule, interfaceC83974a, interfaceC83974a2);
    }

    public static NameAddress provideNameAddress$project_travelocityRelease(ItinScreenModule itinScreenModule, Intent intent, C19427e c19427e) {
        return (NameAddress) C86010f.m270122e(itinScreenModule.provideNameAddress$project_travelocityRelease(intent, c19427e));
    }

    @Override // xt3.InterfaceC83974a
    public NameAddress get() {
        return provideNameAddress$project_travelocityRelease(this.module, this.intentProvider.get(), this.gsonProvider.get());
    }
}
