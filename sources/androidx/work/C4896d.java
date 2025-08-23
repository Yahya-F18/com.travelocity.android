package androidx.work;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Configuration.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00058\u0000X\u0080D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"", "isTaskExecutor", "Ljava/util/concurrent/Executor;", "b", "(Z)Ljava/util/concurrent/Executor;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "DEFAULT_CONTENT_URI_TRIGGERS_WORKERS_LIMIT", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.d */
/* loaded from: classes12.dex */
public final class C4896d {

    /* renamed from: a */
    public static final int f26836a = 8;

    /* compiled from: Configuration.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"androidx/work/d$a", "Ljava/util/concurrent/ThreadFactory;", "Ljava/lang/Runnable;", "runnable", "Ljava/lang/Thread;", "newThread", "(Ljava/lang/Runnable;)Ljava/lang/Thread;", "Ljava/util/concurrent/atomic/AtomicInteger;", "d", "Ljava/util/concurrent/atomic/AtomicInteger;", "threadCount", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.work.d$a */
    public static final class a implements ThreadFactory {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final AtomicInteger threadCount = new AtomicInteger(0);

        /* renamed from: e */
        public final /* synthetic */ boolean f26838e;

        public a(boolean z14) {
            this.f26838e = z14;
        }

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public Thread newThread(@NotNull Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            return new Thread(runnable, (this.f26838e ? "WM.task-" : "androidx.work-") + this.threadCount.incrementAndGet());
        }
    }

    /* renamed from: b */
    public static final Executor m23364b(boolean z14) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new a(z14));
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return executorServiceNewFixedThreadPool;
    }

    /* renamed from: c */
    public static final int m23365c() {
        return f26836a;
    }
}
