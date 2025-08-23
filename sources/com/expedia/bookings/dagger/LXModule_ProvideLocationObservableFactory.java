package com.expedia.bookings.dagger;

import android.content.Context;
import android.location.Location;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXModule_ProvideLocationObservableFactory implements InterfaceC86007c<AbstractC80849q<Location>> {
    private final InterfaceC83974a<Context> contextProvider;

    public LXModule_ProvideLocationObservableFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static LXModule_ProvideLocationObservableFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new LXModule_ProvideLocationObservableFactory(interfaceC83974a);
    }

    public static AbstractC80849q<Location> provideLocationObservable(Context context) {
        return (AbstractC80849q) C86010f.m270122e(LXModule.INSTANCE.provideLocationObservable(context));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC80849q<Location> get() {
        return provideLocationObservable(this.contextProvider.get());
    }
}
