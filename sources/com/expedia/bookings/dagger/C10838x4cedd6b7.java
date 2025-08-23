package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.DateRangeUtils;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideDateRangeUtils$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10838x4cedd6b7 implements InterfaceC86007c<DateRangeUtils> {
    private final ItinConfirmationScreenModule module;

    public C10838x4cedd6b7(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10838x4cedd6b7 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10838x4cedd6b7(itinConfirmationScreenModule);
    }

    public static DateRangeUtils provideDateRangeUtils$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (DateRangeUtils) C86010f.m270122e(itinConfirmationScreenModule.provideDateRangeUtils$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public DateRangeUtils get() {
        return provideDateRangeUtils$trips_release(this.module);
    }
}
