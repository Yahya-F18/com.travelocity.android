package com.expedia.shopping.flights.dagger;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import kotlin.jvm.functions.Function1;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideNavController$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17905x974d3d6d implements InterfaceC86007c<Function1<Fragment, FlightsNavigationSource>> {
    private final InterfaceC83974a<Context> applicationContextProvider;

    public C17905x974d3d6d(InterfaceC83974a<Context> interfaceC83974a) {
        this.applicationContextProvider = interfaceC83974a;
    }

    public static C17905x974d3d6d create(InterfaceC83974a<Context> interfaceC83974a) {
        return new C17905x974d3d6d(interfaceC83974a);
    }

    public static Function1<Fragment, FlightsNavigationSource> provideNavController$project_travelocityRelease(Context context) {
        return (Function1) C86010f.m270122e(FlightModule.INSTANCE.provideNavController$project_travelocityRelease(context));
    }

    @Override // xt3.InterfaceC83974a
    public Function1<Fragment, FlightsNavigationSource> get() {
        return provideNavController$project_travelocityRelease(this.applicationContextProvider.get());
    }
}
