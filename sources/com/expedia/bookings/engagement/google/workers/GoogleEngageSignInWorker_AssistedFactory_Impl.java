package com.expedia.bookings.engagement.google.workers;

import android.content.Context;
import androidx.work.WorkerParameters;
import xt3.InterfaceC83974a;
import yr3.C86008d;
import yr3.InterfaceC86011g;

/* loaded from: classes4.dex */
public final class GoogleEngageSignInWorker_AssistedFactory_Impl implements GoogleEngageSignInWorker_AssistedFactory {
    private final GoogleEngageSignInWorker_Factory delegateFactory;

    public GoogleEngageSignInWorker_AssistedFactory_Impl(GoogleEngageSignInWorker_Factory googleEngageSignInWorker_Factory) {
        this.delegateFactory = googleEngageSignInWorker_Factory;
    }

    public static InterfaceC86011g<GoogleEngageSignInWorker_AssistedFactory> createFactoryProvider(GoogleEngageSignInWorker_Factory googleEngageSignInWorker_Factory) {
        return C86008d.m270113a(new GoogleEngageSignInWorker_AssistedFactory_Impl(googleEngageSignInWorker_Factory));
    }

    @Override // com.expedia.bookings.engagement.google.workers.GoogleEngageSignInWorker_AssistedFactory, p610t4.InterfaceC71610b
    public GoogleEngageSignInWorker create(Context context, WorkerParameters workerParameters) {
        return this.delegateFactory.get(context, workerParameters);
    }

    public static InterfaceC83974a<GoogleEngageSignInWorker_AssistedFactory> create(GoogleEngageSignInWorker_Factory googleEngageSignInWorker_Factory) {
        return C86008d.m270113a(new GoogleEngageSignInWorker_AssistedFactory_Impl(googleEngageSignInWorker_Factory));
    }
}
