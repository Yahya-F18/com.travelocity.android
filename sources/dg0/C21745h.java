package dg0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: ThreadPoolExecutorExt.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ljava/util/concurrent/ThreadPoolExecutor;", "", "timeoutInMs", "Lbf0/a;", "internalLogger", "", "b", "(Ljava/util/concurrent/ThreadPoolExecutor;JLbf0/a;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/concurrent/ThreadPoolExecutor;)Z", "dd-sdk-android-core_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: dg0.h */
/* loaded from: classes17.dex */
public final class C21745h {
    /* renamed from: a */
    public static final boolean m63851a(@NotNull ThreadPoolExecutor threadPoolExecutor) {
        Intrinsics.checkNotNullParameter(threadPoolExecutor, "<this>");
        return threadPoolExecutor.getTaskCount() - threadPoolExecutor.getCompletedTaskCount() <= 0;
    }

    /* renamed from: b */
    public static final boolean m63852b(@NotNull ThreadPoolExecutor threadPoolExecutor, long j14, @NotNull InterfaceC6448a internalLogger) throws InterruptedException {
        Intrinsics.checkNotNullParameter(threadPoolExecutor, "<this>");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        long jNanoTime = System.nanoTime();
        long nanos = TimeUnit.MILLISECONDS.toNanos(j14);
        long jM123981s = C41123b.m123981s(j14, 0L, 10L);
        while (!m63851a(threadPoolExecutor)) {
            boolean zM63850b = C21744g.m63850b(jM123981s, internalLogger);
            if (System.nanoTime() - jNanoTime >= nanos || zM63850b) {
                return m63851a(threadPoolExecutor);
            }
        }
        return true;
    }
}
