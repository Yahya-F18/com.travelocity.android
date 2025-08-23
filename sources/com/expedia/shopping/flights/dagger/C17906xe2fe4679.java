package com.expedia.shopping.flights.dagger;

import com.expedia.shopping.flights.fragments.INavHostFragment;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideNavHost$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17906xe2fe4679 implements InterfaceC86007c<INavHostFragment> {

    /* compiled from: FlightModule_Companion_ProvideNavHost$project_travelocityReleaseFactory.java */
    /* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideNavHost$project_travelocityReleaseFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17906xe2fe4679 INSTANCE = new C17906xe2fe4679();

        private InstanceHolder() {
        }
    }

    public static C17906xe2fe4679 create() {
        return InstanceHolder.INSTANCE;
    }

    public static INavHostFragment provideNavHost$project_travelocityRelease() {
        return (INavHostFragment) C86010f.m270122e(FlightModule.INSTANCE.provideNavHost$project_travelocityRelease());
    }

    @Override // xt3.InterfaceC83974a
    public INavHostFragment get() {
        return provideNavHost$project_travelocityRelease();
    }
}
