package com.expedia.bookings.engagement.google.workers;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.expedia.bookings.engagement.google.GoogleEngageRepository;
import com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class GoogleEngageRecommendationWorker_Factory {
    private final InterfaceC83974a<GoogleEngageErrorHandler> googleEngageErrorHandlerProvider;
    private final InterfaceC83974a<GoogleEngageRepository> googleEngageRepositoryProvider;
    private final InterfaceC83974a<PublishArticleEntitiesUseCase> publishArticleEntitiesUseCaseProvider;

    public GoogleEngageRecommendationWorker_Factory(InterfaceC83974a<GoogleEngageRepository> interfaceC83974a, InterfaceC83974a<GoogleEngageErrorHandler> interfaceC83974a2, InterfaceC83974a<PublishArticleEntitiesUseCase> interfaceC83974a3) {
        this.googleEngageRepositoryProvider = interfaceC83974a;
        this.googleEngageErrorHandlerProvider = interfaceC83974a2;
        this.publishArticleEntitiesUseCaseProvider = interfaceC83974a3;
    }

    public static GoogleEngageRecommendationWorker_Factory create(InterfaceC83974a<GoogleEngageRepository> interfaceC83974a, InterfaceC83974a<GoogleEngageErrorHandler> interfaceC83974a2, InterfaceC83974a<PublishArticleEntitiesUseCase> interfaceC83974a3) {
        return new GoogleEngageRecommendationWorker_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GoogleEngageRecommendationWorker newInstance(Context context, WorkerParameters workerParameters, GoogleEngageRepository googleEngageRepository, GoogleEngageErrorHandler googleEngageErrorHandler, PublishArticleEntitiesUseCase publishArticleEntitiesUseCase) {
        return new GoogleEngageRecommendationWorker(context, workerParameters, googleEngageRepository, googleEngageErrorHandler, publishArticleEntitiesUseCase);
    }

    public GoogleEngageRecommendationWorker get(Context context, WorkerParameters workerParameters) {
        return newInstance(context, workerParameters, this.googleEngageRepositoryProvider.get(), this.googleEngageErrorHandlerProvider.get(), this.publishArticleEntitiesUseCaseProvider.get());
    }
}
