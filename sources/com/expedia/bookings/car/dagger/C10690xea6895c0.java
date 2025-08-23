package com.expedia.bookings.car.dagger;

import android.content.Context;
import android.location.Location;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.car.dagger.CarModule_Companion_ProvideLocationObservable$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10690xea6895c0 implements InterfaceC86007c<AbstractC80849q<Location>> {
    private final InterfaceC83974a<Context> contextProvider;

    public C10690xea6895c0(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static C10690xea6895c0 create(InterfaceC83974a<Context> interfaceC83974a) {
        return new C10690xea6895c0(interfaceC83974a);
    }

    public static AbstractC80849q<Location> provideLocationObservable$project_travelocityRelease(Context context) {
        return (AbstractC80849q) C86010f.m270122e(CarModule.INSTANCE.provideLocationObservable$project_travelocityRelease(context));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC80849q<Location> get() {
        return provideLocationObservable$project_travelocityRelease(this.contextProvider.get());
    }
}
