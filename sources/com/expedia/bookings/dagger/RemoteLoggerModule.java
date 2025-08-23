package com.expedia.bookings.dagger;

import android.content.pm.PackageManager;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.bookings.activity.RemoteLoggerInitializer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RemoteLoggerModule.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/RemoteLoggerModule;", "", "<init>", "()V", "provideRemoteLogger", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "initializer", "Lcom/expedia/bookings/activity/RemoteLoggerInitializer;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RemoteLoggerModule {
    public static final int $stable = 0;

    @NotNull
    public final RemoteLogger provideRemoteLogger(@NotNull RemoteLoggerInitializer initializer) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        initializer.initRemoteLogger();
        return RemoteLogger.Companion.getInstance$default(RemoteLogger.INSTANCE, null, 1, null);
    }
}
