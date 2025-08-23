package com.expedia.analytics.uisprime;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.expedia.analytics.tracking.uisPrime.UISPrimeAPI;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class UISPrimeOfflineWorkManager_Factory {
    private final InterfaceC83974a<UISPrimeEventStorage> eventStorageProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<UISPrimeAPI> uisPrimeAPIProvider;

    public UISPrimeOfflineWorkManager_Factory(InterfaceC83974a<UISPrimeEventStorage> interfaceC83974a, InterfaceC83974a<UISPrimeAPI> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3) {
        this.eventStorageProvider = interfaceC83974a;
        this.uisPrimeAPIProvider = interfaceC83974a2;
        this.gsonProvider = interfaceC83974a3;
    }

    public static UISPrimeOfflineWorkManager_Factory create(InterfaceC83974a<UISPrimeEventStorage> interfaceC83974a, InterfaceC83974a<UISPrimeAPI> interfaceC83974a2, InterfaceC83974a<C19427e> interfaceC83974a3) {
        return new UISPrimeOfflineWorkManager_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static UISPrimeOfflineWorkManager newInstance(Context context, WorkerParameters workerParameters, UISPrimeEventStorage uISPrimeEventStorage, UISPrimeAPI uISPrimeAPI, C19427e c19427e) {
        return new UISPrimeOfflineWorkManager(context, workerParameters, uISPrimeEventStorage, uISPrimeAPI, c19427e);
    }

    public UISPrimeOfflineWorkManager get(Context context, WorkerParameters workerParameters) {
        return newInstance(context, workerParameters, this.eventStorageProvider.get(), this.uisPrimeAPIProvider.get(), this.gsonProvider.get());
    }
}
