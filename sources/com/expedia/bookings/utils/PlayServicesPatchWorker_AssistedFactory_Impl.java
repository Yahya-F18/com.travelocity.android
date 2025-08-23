package com.expedia.bookings.utils;

import android.content.Context;
import androidx.work.WorkerParameters;
import xt3.InterfaceC83974a;
import yr3.C86008d;
import yr3.InterfaceC86011g;

/* loaded from: classes5.dex */
public final class PlayServicesPatchWorker_AssistedFactory_Impl implements PlayServicesPatchWorker_AssistedFactory {
    private final PlayServicesPatchWorker_Factory delegateFactory;

    public PlayServicesPatchWorker_AssistedFactory_Impl(PlayServicesPatchWorker_Factory playServicesPatchWorker_Factory) {
        this.delegateFactory = playServicesPatchWorker_Factory;
    }

    public static InterfaceC86011g<PlayServicesPatchWorker_AssistedFactory> createFactoryProvider(PlayServicesPatchWorker_Factory playServicesPatchWorker_Factory) {
        return C86008d.m270113a(new PlayServicesPatchWorker_AssistedFactory_Impl(playServicesPatchWorker_Factory));
    }

    @Override // com.expedia.bookings.utils.PlayServicesPatchWorker_AssistedFactory, p610t4.InterfaceC71610b
    public PlayServicesPatchWorker create(Context context, WorkerParameters workerParameters) {
        return this.delegateFactory.get(context, workerParameters);
    }

    public static InterfaceC83974a<PlayServicesPatchWorker_AssistedFactory> create(PlayServicesPatchWorker_Factory playServicesPatchWorker_Factory) {
        return C86008d.m270113a(new PlayServicesPatchWorker_AssistedFactory_Impl(playServicesPatchWorker_Factory));
    }
}
