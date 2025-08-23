package dg0;

import bf0.InterfaceC6448a;
import if0.BackPressureStrategy;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoggingScheduledThreadPoolExecutor.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ldg0/e;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "", "corePoolSize", "", "executorContext", "Lbf0/a;", "logger", "Lif0/b;", "backPressureStrategy", "<init>", "(ILjava/lang/String;Lbf0/a;Lif0/b;)V", "Ljava/lang/Runnable;", "r", "", "t", "", "afterExecute", "(Ljava/lang/Runnable;Ljava/lang/Throwable;)V", "d", "Lbf0/a;", "e", "Lif0/b;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: dg0.e */
/* loaded from: classes17.dex */
public final class C21742e extends ScheduledThreadPoolExecutor {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a logger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final BackPressureStrategy backPressureStrategy;

    /* compiled from: LoggingScheduledThreadPoolExecutor.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: dg0.e$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ Runnable f75246d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Runnable runnable) {
            super(0);
            this.f75246d = runnable;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Dropped scheduled item in LoggingScheduledThreadPoolExecutor queue: " + this.f75246d;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21742e(int i14, @NotNull final String executorContext, @NotNull final InterfaceC6448a logger, @NotNull final BackPressureStrategy backPressureStrategy) {
        super(i14, new ThreadFactoryC21740c(executorContext), new RejectedExecutionHandler() { // from class: dg0.d
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                C21742e.m63847b(logger, executorContext, backPressureStrategy, runnable, threadPoolExecutor);
            }
        });
        Intrinsics.checkNotNullParameter(executorContext, "executorContext");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(backPressureStrategy, "backPressureStrategy");
        this.logger = logger;
        this.backPressureStrategy = backPressureStrategy;
    }

    /* renamed from: b */
    public static final void m63847b(InterfaceC6448a logger, String executorContext, BackPressureStrategy backPressureStrategy, Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        Intrinsics.checkNotNullParameter(logger, "$logger");
        Intrinsics.checkNotNullParameter(executorContext, "$executorContext");
        Intrinsics.checkNotNullParameter(backPressureStrategy, "$backPressureStrategy");
        if (runnable != null) {
            logger.mo28023e(InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new a(runnable), null, false, C41076s.m123584f(TuplesKt.m122991a("executor.context", executorContext)));
            backPressureStrategy.m101858c().invoke(runnable);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable r14, Throwable t14) throws ExecutionException, InterruptedException {
        super.afterExecute(r14, t14);
        C21744g.m63849a(r14, t14, this.logger);
    }
}
