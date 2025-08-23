package com.expedia.bookings.dagger;

import com.expedia.bookings.interceptors.customheader.CustomHeaderData;
import com.expedia.bookings.interceptors.customheader.KeyValueDataSource;
import com.expedia.bookings.interceptors.customheader.NoOpKeyValueDataSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.DebugModule_ProvidesCustomHeaderDataSource$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10788x42eccaee implements InterfaceC86007c<KeyValueDataSource<CustomHeaderData>> {
    private final InterfaceC83974a<NoOpKeyValueDataSource> implProvider;
    private final DebugModule module;

    public C10788x42eccaee(DebugModule debugModule, InterfaceC83974a<NoOpKeyValueDataSource> interfaceC83974a) {
        this.module = debugModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10788x42eccaee create(DebugModule debugModule, InterfaceC83974a<NoOpKeyValueDataSource> interfaceC83974a) {
        return new C10788x42eccaee(debugModule, interfaceC83974a);
    }

    public static KeyValueDataSource<CustomHeaderData> providesCustomHeaderDataSource$project_travelocityRelease(DebugModule debugModule, NoOpKeyValueDataSource noOpKeyValueDataSource) {
        return (KeyValueDataSource) C86010f.m270122e(debugModule.providesCustomHeaderDataSource$project_travelocityRelease(noOpKeyValueDataSource));
    }

    @Override // xt3.InterfaceC83974a
    public KeyValueDataSource<CustomHeaderData> get() {
        return providesCustomHeaderDataSource$project_travelocityRelease(this.module, this.implProvider.get());
    }
}
