package com.expedia.analytics.uisprime;

import android.content.Context;
import androidx.work.WorkerParameters;
import xt3.InterfaceC83974a;
import yr3.C86008d;
import yr3.InterfaceC86011g;

/* loaded from: classes3.dex */
public final class UISPrimeOfflineWorkManager_AssistedFactory_Impl implements UISPrimeOfflineWorkManager_AssistedFactory {
    private final UISPrimeOfflineWorkManager_Factory delegateFactory;

    public UISPrimeOfflineWorkManager_AssistedFactory_Impl(UISPrimeOfflineWorkManager_Factory uISPrimeOfflineWorkManager_Factory) {
        this.delegateFactory = uISPrimeOfflineWorkManager_Factory;
    }

    public static InterfaceC86011g<UISPrimeOfflineWorkManager_AssistedFactory> createFactoryProvider(UISPrimeOfflineWorkManager_Factory uISPrimeOfflineWorkManager_Factory) {
        return C86008d.m270113a(new UISPrimeOfflineWorkManager_AssistedFactory_Impl(uISPrimeOfflineWorkManager_Factory));
    }

    @Override // com.expedia.analytics.uisprime.UISPrimeOfflineWorkManager_AssistedFactory, p610t4.InterfaceC71610b
    public UISPrimeOfflineWorkManager create(Context context, WorkerParameters workerParameters) {
        return this.delegateFactory.get(context, workerParameters);
    }

    public static InterfaceC83974a<UISPrimeOfflineWorkManager_AssistedFactory> create(UISPrimeOfflineWorkManager_Factory uISPrimeOfflineWorkManager_Factory) {
        return C86008d.m270113a(new UISPrimeOfflineWorkManager_AssistedFactory_Impl(uISPrimeOfflineWorkManager_Factory));
    }
}
