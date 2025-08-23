package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.PageUsableData;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinTrackingModule_ProvidePageUsableData$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10971x981b49ff implements InterfaceC86007c<PageUsableData> {
    private final ItinTrackingModule module;

    public C10971x981b49ff(ItinTrackingModule itinTrackingModule) {
        this.module = itinTrackingModule;
    }

    public static C10971x981b49ff create(ItinTrackingModule itinTrackingModule) {
        return new C10971x981b49ff(itinTrackingModule);
    }

    public static PageUsableData providePageUsableData$project_travelocityRelease(ItinTrackingModule itinTrackingModule) {
        return (PageUsableData) C86010f.m270122e(itinTrackingModule.providePageUsableData$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public PageUsableData get() {
        return providePageUsableData$project_travelocityRelease(this.module);
    }
}
