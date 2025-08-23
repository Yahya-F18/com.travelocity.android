package com.expedia.shopping.flights.dagger;

import android.content.Context;
import android.location.Location;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.shopping.flights.dagger.FlightModule_Companion_ProvideLocationObservable$project_travelocityReleaseFactory */
/* loaded from: classes6.dex */
public final class C17904x1d56b49c implements InterfaceC86007c<AbstractC80849q<Location>> {
    private final InterfaceC83974a<Context> contextProvider;

    public C17904x1d56b49c(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static C17904x1d56b49c create(InterfaceC83974a<Context> interfaceC83974a) {
        return new C17904x1d56b49c(interfaceC83974a);
    }

    public static AbstractC80849q<Location> provideLocationObservable$project_travelocityRelease(Context context) {
        return (AbstractC80849q) C86010f.m270122e(FlightModule.INSTANCE.provideLocationObservable$project_travelocityRelease(context));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC80849q<Location> get() {
        return provideLocationObservable$project_travelocityRelease(this.contextProvider.get());
    }
}
