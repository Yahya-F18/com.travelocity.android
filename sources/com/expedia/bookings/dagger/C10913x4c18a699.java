package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.bookings.utils.DateTimeSourceImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideDateTimeSource$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10913x4c18a699 implements InterfaceC86007c<DateTimeSource> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<DateTimeSourceImpl> sourceProvider;

    public C10913x4c18a699(ItinScreenModule itinScreenModule, InterfaceC83974a<DateTimeSourceImpl> interfaceC83974a) {
        this.module = itinScreenModule;
        this.sourceProvider = interfaceC83974a;
    }

    public static C10913x4c18a699 create(ItinScreenModule itinScreenModule, InterfaceC83974a<DateTimeSourceImpl> interfaceC83974a) {
        return new C10913x4c18a699(itinScreenModule, interfaceC83974a);
    }

    public static DateTimeSource provideDateTimeSource$project_travelocityRelease(ItinScreenModule itinScreenModule, DateTimeSourceImpl dateTimeSourceImpl) {
        return (DateTimeSource) C86010f.m270122e(itinScreenModule.provideDateTimeSource$project_travelocityRelease(dateTimeSourceImpl));
    }

    @Override // xt3.InterfaceC83974a
    public DateTimeSource get() {
        return provideDateTimeSource$project_travelocityRelease(this.module, this.sourceProvider.get());
    }
}
