package com.expedia.bookings.engagement.google.workers;

import android.content.Context;
import androidx.work.WorkerParameters;
import xt3.InterfaceC83974a;
import yr3.C86008d;
import yr3.InterfaceC86011g;

/* loaded from: classes4.dex */
public final class GoogleEngageFeaturedWorker_AssistedFactory_Impl implements GoogleEngageFeaturedWorker_AssistedFactory {
    private final GoogleEngageFeaturedWorker_Factory delegateFactory;

    public GoogleEngageFeaturedWorker_AssistedFactory_Impl(GoogleEngageFeaturedWorker_Factory googleEngageFeaturedWorker_Factory) {
        this.delegateFactory = googleEngageFeaturedWorker_Factory;
    }

    public static InterfaceC86011g<GoogleEngageFeaturedWorker_AssistedFactory> createFactoryProvider(GoogleEngageFeaturedWorker_Factory googleEngageFeaturedWorker_Factory) {
        return C86008d.m270113a(new GoogleEngageFeaturedWorker_AssistedFactory_Impl(googleEngageFeaturedWorker_Factory));
    }

    @Override // com.expedia.bookings.engagement.google.workers.GoogleEngageFeaturedWorker_AssistedFactory, p610t4.InterfaceC71610b
    public GoogleEngageFeaturedWorker create(Context context, WorkerParameters workerParameters) {
        return this.delegateFactory.get(context, workerParameters);
    }

    public static InterfaceC83974a<GoogleEngageFeaturedWorker_AssistedFactory> create(GoogleEngageFeaturedWorker_Factory googleEngageFeaturedWorker_Factory) {
        return C86008d.m270113a(new GoogleEngageFeaturedWorker_AssistedFactory_Impl(googleEngageFeaturedWorker_Factory));
    }
}
