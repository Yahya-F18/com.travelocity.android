package com.expedia.bookings.utils;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.expedia.bookings.services.NonFatalLogger;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class PlayServicesPatchWorker_Factory {
    private final InterfaceC83974a<NonFatalLogger> loggerProvider;

    public PlayServicesPatchWorker_Factory(InterfaceC83974a<NonFatalLogger> interfaceC83974a) {
        this.loggerProvider = interfaceC83974a;
    }

    public static PlayServicesPatchWorker_Factory create(InterfaceC83974a<NonFatalLogger> interfaceC83974a) {
        return new PlayServicesPatchWorker_Factory(interfaceC83974a);
    }

    public static PlayServicesPatchWorker newInstance(Context context, WorkerParameters workerParameters, NonFatalLogger nonFatalLogger) {
        return new PlayServicesPatchWorker(context, workerParameters, nonFatalLogger);
    }

    public PlayServicesPatchWorker get(Context context, WorkerParameters workerParameters) {
        return newInstance(context, workerParameters, this.loggerProvider.get());
    }
}
