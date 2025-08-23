package com.expedia.bookings.androidcommon.dagger;

import android.content.Context;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlayServicesModule.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/dagger/GooglePlayServicesModule;", "", "<init>", "()V", "providesFusedLocationProviderClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "context", "Landroid/content/Context;", "logger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class GooglePlayServicesModule {
    public static final int $stable = 0;

    @NotNull
    public static final GooglePlayServicesModule INSTANCE = new GooglePlayServicesModule();

    private GooglePlayServicesModule() {
    }

    public final FusedLocationProviderClient providesFusedLocationProviderClient(@NotNull Context context, @NotNull FirebaseCrashlyticsLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        try {
            return LocationServices.getFusedLocationProviderClient(context);
        } catch (Throwable th4) {
            String message = th4.getMessage();
            if (message == null) {
                message = "Google Location Services Error";
            }
            logger.logMessage(message);
            return null;
        }
    }
}
