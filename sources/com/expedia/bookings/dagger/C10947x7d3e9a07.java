package com.expedia.bookings.dagger;

import androidx.appcompat.app.AppCompatActivity;
import com.squareup.picasso.C20383s;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvidePicasso$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10947x7d3e9a07 implements InterfaceC86007c<C20383s> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;
    private final ItinScreenModule module;

    public C10947x7d3e9a07(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.module = itinScreenModule;
        this.activityProvider = interfaceC83974a;
    }

    public static C10947x7d3e9a07 create(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new C10947x7d3e9a07(itinScreenModule, interfaceC83974a);
    }

    public static C20383s providePicasso$project_travelocityRelease(ItinScreenModule itinScreenModule, AppCompatActivity appCompatActivity) {
        return (C20383s) C86010f.m270122e(itinScreenModule.providePicasso$project_travelocityRelease(appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public C20383s get() {
        return providePicasso$project_travelocityRelease(this.module, this.activityProvider.get());
    }
}
