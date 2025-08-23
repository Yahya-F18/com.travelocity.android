package com.expedia.bookings.dagger;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.utils.ViewInflaterSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideViewInflaterSource$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10961xe0a8920e implements InterfaceC86007c<ViewInflaterSource> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;
    private final ItinScreenModule module;

    public C10961xe0a8920e(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.module = itinScreenModule;
        this.activityProvider = interfaceC83974a;
    }

    public static C10961xe0a8920e create(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new C10961xe0a8920e(itinScreenModule, interfaceC83974a);
    }

    public static ViewInflaterSource provideViewInflaterSource$project_travelocityRelease(ItinScreenModule itinScreenModule, AppCompatActivity appCompatActivity) {
        return (ViewInflaterSource) C86010f.m270122e(itinScreenModule.provideViewInflaterSource$project_travelocityRelease(appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public ViewInflaterSource get() {
        return provideViewInflaterSource$project_travelocityRelease(this.module, this.activityProvider.get());
    }
}
