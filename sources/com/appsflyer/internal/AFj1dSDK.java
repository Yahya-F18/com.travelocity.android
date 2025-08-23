package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e"}, m122960d2 = {"Lcom/appsflyer/internal/AFj1dSDK;", "", "<init>", "()V", "Ljava/util/concurrent/ScheduledExecutorService;", "p0", "Ljava/lang/Runnable;", "p1", "", "p2", "Ljava/util/concurrent/TimeUnit;", "p3", "", "getMediationNetwork", "(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class AFj1dSDK {

    @NotNull
    public static final AFj1dSDK INSTANCE = new AFj1dSDK();

    private AFj1dSDK() {
    }

    @JvmStatic
    public static final void getMediationNetwork(@NotNull ScheduledExecutorService p04, @NotNull Runnable p14, long p24, @NotNull TimeUnit p34) {
        Intrinsics.checkNotNullParameter(p04, "");
        Intrinsics.checkNotNullParameter(p14, "");
        Intrinsics.checkNotNullParameter(p34, "");
        try {
            p04.schedule(p14, p24, p34);
        } catch (RejectedExecutionException e14) {
            AFLogger.afErrorLog("scheduleJob failed with RejectedExecutionException Exception", e14);
        } catch (Throwable th4) {
            AFLogger.afErrorLog("scheduleJob failed with Exception", th4);
        }
    }
}
