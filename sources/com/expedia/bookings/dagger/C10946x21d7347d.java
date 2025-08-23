package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.PhoneCallUtil;
import com.expedia.bookings.itin.utils.PhoneCallUtilImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvidePhoneCallUtil$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10946x21d7347d implements InterfaceC86007c<PhoneCallUtil> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<PhoneCallUtilImpl> utilProvider;

    public C10946x21d7347d(ItinScreenModule itinScreenModule, InterfaceC83974a<PhoneCallUtilImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.utilProvider = interfaceC83974a;
    }

    public static C10946x21d7347d create(ItinScreenModule itinScreenModule, InterfaceC83974a<PhoneCallUtilImpl> interfaceC83974a) {
        return new C10946x21d7347d(itinScreenModule, interfaceC83974a);
    }

    public static PhoneCallUtil providePhoneCallUtil$project_travelocityRelease(ItinScreenModule itinScreenModule, PhoneCallUtilImpl phoneCallUtilImpl) {
        return (PhoneCallUtil) C86010f.m270122e(itinScreenModule.providePhoneCallUtil$project_travelocityRelease(phoneCallUtilImpl));
    }

    @Override // xt3.InterfaceC83974a
    public PhoneCallUtil get() {
        return providePhoneCallUtil$project_travelocityRelease(this.module, this.utilProvider.get());
    }
}
