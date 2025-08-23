package com.expedia.bookings.dagger;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideWeakReferenceFragmentManager$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10962xb8ba948d implements InterfaceC86007c<WeakReference<FragmentManager>> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;
    private final ItinScreenModule module;

    public C10962xb8ba948d(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.module = itinScreenModule;
        this.activityProvider = interfaceC83974a;
    }

    public static C10962xb8ba948d create(ItinScreenModule itinScreenModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new C10962xb8ba948d(itinScreenModule, interfaceC83974a);
    }

    public static WeakReference<FragmentManager> provideWeakReferenceFragmentManager$project_travelocityRelease(ItinScreenModule itinScreenModule, AppCompatActivity appCompatActivity) {
        return (WeakReference) C86010f.m270122e(itinScreenModule.provideWeakReferenceFragmentManager$project_travelocityRelease(appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public WeakReference<FragmentManager> get() {
        return provideWeakReferenceFragmentManager$project_travelocityRelease(this.module, this.activityProvider.get());
    }
}
