package com.expedia.bookings.engagement.google.workers;

import android.content.Context;
import androidx.work.WorkerParameters;
import xt3.InterfaceC83974a;
import yr3.C86008d;
import yr3.InterfaceC86011g;

/* loaded from: classes4.dex */
public final class GoogleEngageRecommendationWorker_AssistedFactory_Impl implements GoogleEngageRecommendationWorker_AssistedFactory {
    private final GoogleEngageRecommendationWorker_Factory delegateFactory;

    public GoogleEngageRecommendationWorker_AssistedFactory_Impl(GoogleEngageRecommendationWorker_Factory googleEngageRecommendationWorker_Factory) {
        this.delegateFactory = googleEngageRecommendationWorker_Factory;
    }

    public static InterfaceC86011g<GoogleEngageRecommendationWorker_AssistedFactory> createFactoryProvider(GoogleEngageRecommendationWorker_Factory googleEngageRecommendationWorker_Factory) {
        return C86008d.m270113a(new GoogleEngageRecommendationWorker_AssistedFactory_Impl(googleEngageRecommendationWorker_Factory));
    }

    @Override // com.expedia.bookings.engagement.google.workers.GoogleEngageRecommendationWorker_AssistedFactory, p610t4.InterfaceC71610b
    public GoogleEngageRecommendationWorker create(Context context, WorkerParameters workerParameters) {
        return this.delegateFactory.get(context, workerParameters);
    }

    public static InterfaceC83974a<GoogleEngageRecommendationWorker_AssistedFactory> create(GoogleEngageRecommendationWorker_Factory googleEngageRecommendationWorker_Factory) {
        return C86008d.m270113a(new GoogleEngageRecommendationWorker_AssistedFactory_Impl(googleEngageRecommendationWorker_Factory));
    }
}
