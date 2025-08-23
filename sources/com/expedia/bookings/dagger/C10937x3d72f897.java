package com.expedia.bookings.dagger;

import com.expedia.bookings.fragment.FragmentInjectingLifecycleCallbacks;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideItinScreenFragmentInjectingCallbacksFactory */
/* loaded from: classes4.dex */
public final class C10937x3d72f897 implements InterfaceC86007c<FragmentInjectingLifecycleCallbacks> {
    private final ItinScreenModule module;
    private final InterfaceC83974a<PendingPointsDialogFragment.Injector> pendingPointsDialogFragmentInjectorProvider;

    public C10937x3d72f897(ItinScreenModule itinScreenModule, InterfaceC83974a<PendingPointsDialogFragment.Injector> interfaceC83974a) {
        this.module = itinScreenModule;
        this.pendingPointsDialogFragmentInjectorProvider = interfaceC83974a;
    }

    public static C10937x3d72f897 create(ItinScreenModule itinScreenModule, InterfaceC83974a<PendingPointsDialogFragment.Injector> interfaceC83974a) {
        return new C10937x3d72f897(itinScreenModule, interfaceC83974a);
    }

    public static FragmentInjectingLifecycleCallbacks provideItinScreenFragmentInjectingCallbacks(ItinScreenModule itinScreenModule, PendingPointsDialogFragment.Injector injector) {
        return (FragmentInjectingLifecycleCallbacks) C86010f.m270122e(itinScreenModule.provideItinScreenFragmentInjectingCallbacks(injector));
    }

    @Override // xt3.InterfaceC83974a
    public FragmentInjectingLifecycleCallbacks get() {
        return provideItinScreenFragmentInjectingCallbacks(this.module, this.pendingPointsDialogFragmentInjectorProvider.get());
    }
}
