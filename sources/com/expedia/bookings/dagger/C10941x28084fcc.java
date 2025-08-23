package com.expedia.bookings.dagger;

import androidx.appcompat.app.AppCompatActivity;
import androidx.view.InterfaceC4149x;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideLifeCycleOwner$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10941x28084fcc implements InterfaceC86007c<InterfaceC4149x> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;
    private final ItinScreenModule module;

    public C10941x28084fcc(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.module = itinScreenModule;
        this.activityProvider = interfaceC83974a;
    }

    public static C10941x28084fcc create(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new C10941x28084fcc(itinScreenModule, interfaceC83974a);
    }

    public static InterfaceC4149x provideLifeCycleOwner$project_travelocityRelease(ItinScreenModule itinScreenModule, AppCompatActivity appCompatActivity) {
        return (InterfaceC4149x) C86010f.m270122e(itinScreenModule.provideLifeCycleOwner$project_travelocityRelease(appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC4149x get() {
        return provideLifeCycleOwner$project_travelocityRelease(this.module, this.activityProvider.get());
    }
}
