package com.expedia.bookings.dagger;

import android.content.pm.PackageManager;
import androidx.appcompat.app.AppCompatActivity;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvidePackageManager$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10944xab353f4a implements InterfaceC86007c<PackageManager> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;
    private final ItinScreenModule module;

    public C10944xab353f4a(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.module = itinScreenModule;
        this.activityProvider = interfaceC83974a;
    }

    public static C10944xab353f4a create(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new C10944xab353f4a(itinScreenModule, interfaceC83974a);
    }

    public static PackageManager providePackageManager$project_travelocityRelease(ItinScreenModule itinScreenModule, AppCompatActivity appCompatActivity) {
        return (PackageManager) C86010f.m270122e(itinScreenModule.providePackageManager$project_travelocityRelease(appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public PackageManager get() {
        return providePackageManager$project_travelocityRelease(this.module, this.activityProvider.get());
    }
}
