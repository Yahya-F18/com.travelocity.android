package com.p063eg.clickstream;

import android.content.Context;
import androidx.work.WorkerParameters;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class CachedEventWorker_Factory implements InterfaceC86007c<CachedEventWorker> {
    private final InterfaceC83974a<Context> appContextProvider;
    private final InterfaceC83974a<CachedWorkerDelegate> cachedWorkerDelegateProvider;
    private final InterfaceC83974a<WorkerParameters> paramsProvider;

    public CachedEventWorker_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<WorkerParameters> interfaceC83974a2, InterfaceC83974a<CachedWorkerDelegate> interfaceC83974a3) {
        this.appContextProvider = interfaceC83974a;
        this.paramsProvider = interfaceC83974a2;
        this.cachedWorkerDelegateProvider = interfaceC83974a3;
    }

    public static CachedEventWorker_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<WorkerParameters> interfaceC83974a2, InterfaceC83974a<CachedWorkerDelegate> interfaceC83974a3) {
        return new CachedEventWorker_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CachedEventWorker newInstance(Context context, WorkerParameters workerParameters, CachedWorkerDelegate cachedWorkerDelegate) {
        return new CachedEventWorker(context, workerParameters, cachedWorkerDelegate);
    }

    @Override // xt3.InterfaceC83974a
    public CachedEventWorker get() {
        return newInstance(this.appContextProvider.get(), this.paramsProvider.get(), this.cachedWorkerDelegateProvider.get());
    }
}
