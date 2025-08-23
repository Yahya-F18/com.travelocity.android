package com.expedia.packages.shared.dagger;

import android.content.Context;
import android.location.Location;
import ws3.AbstractC80849q;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSharedLibModule_ProvideLocationObservableFactory implements InterfaceC86007c<AbstractC80849q<Location>> {
    private final InterfaceC83974a<Context> contextProvider;
    private final PackagesSharedLibModule module;

    public PackagesSharedLibModule_ProvideLocationObservableFactory(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<Context> interfaceC83974a) {
        this.module = packagesSharedLibModule;
        this.contextProvider = interfaceC83974a;
    }

    public static PackagesSharedLibModule_ProvideLocationObservableFactory create(PackagesSharedLibModule packagesSharedLibModule, InterfaceC83974a<Context> interfaceC83974a) {
        return new PackagesSharedLibModule_ProvideLocationObservableFactory(packagesSharedLibModule, interfaceC83974a);
    }

    public static AbstractC80849q<Location> provideLocationObservable(PackagesSharedLibModule packagesSharedLibModule, Context context) {
        return (AbstractC80849q) C86010f.m270122e(packagesSharedLibModule.provideLocationObservable(context));
    }

    @Override // xt3.InterfaceC83974a
    public AbstractC80849q<Location> get() {
        return provideLocationObservable(this.module, this.contextProvider.get());
    }
}
