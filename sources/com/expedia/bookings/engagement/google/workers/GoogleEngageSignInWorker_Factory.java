package com.expedia.bookings.engagement.google.workers;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.expedia.bookings.engagement.google.GoogleEngageRepository;
import el3.C25046a;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class GoogleEngageSignInWorker_Factory {
    private final InterfaceC83974a<C25046a> engageTravelClientProvider;
    private final InterfaceC83974a<GoogleEngageErrorHandler> googleEngageErrorHandlerProvider;
    private final InterfaceC83974a<GoogleEngageRepository> googleEngageRepositoryProvider;

    public GoogleEngageSignInWorker_Factory(InterfaceC83974a<C25046a> interfaceC83974a, InterfaceC83974a<GoogleEngageRepository> interfaceC83974a2, InterfaceC83974a<GoogleEngageErrorHandler> interfaceC83974a3) {
        this.engageTravelClientProvider = interfaceC83974a;
        this.googleEngageRepositoryProvider = interfaceC83974a2;
        this.googleEngageErrorHandlerProvider = interfaceC83974a3;
    }

    public static GoogleEngageSignInWorker_Factory create(InterfaceC83974a<C25046a> interfaceC83974a, InterfaceC83974a<GoogleEngageRepository> interfaceC83974a2, InterfaceC83974a<GoogleEngageErrorHandler> interfaceC83974a3) {
        return new GoogleEngageSignInWorker_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static GoogleEngageSignInWorker newInstance(Context context, WorkerParameters workerParameters, C25046a c25046a, GoogleEngageRepository googleEngageRepository, GoogleEngageErrorHandler googleEngageErrorHandler) {
        return new GoogleEngageSignInWorker(context, workerParameters, c25046a, googleEngageRepository, googleEngageErrorHandler);
    }

    public GoogleEngageSignInWorker get(Context context, WorkerParameters workerParameters) {
        return newInstance(context, workerParameters, this.engageTravelClientProvider.get(), this.googleEngageRepositoryProvider.get(), this.googleEngageErrorHandlerProvider.get());
    }
}
