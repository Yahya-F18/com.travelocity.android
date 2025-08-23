package sh0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import df0.InterfaceC21725e;
import dh0.RumContext;
import fh0.EnumC27274n;
import gg0.C29924b;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VitalReaderRunnable.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lsh0/p;", "Ljava/lang/Runnable;", "Ldf0/e;", "sdkCore", "Lsh0/o;", "reader", "Lsh0/n;", "observer", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "", "periodMs", "<init>", "(Ldf0/e;Lsh0/o;Lsh0/n;Ljava/util/concurrent/ScheduledExecutorService;J)V", "", "run", "()V", "d", "Ldf0/e;", "getSdkCore", "()Ldf0/e;", "e", "Lsh0/o;", PhoneLaunchActivity.TAG, "Lsh0/n;", "getObserver", "()Lsh0/n;", "g", "Ljava/util/concurrent/ScheduledExecutorService;", "getExecutor", "()Ljava/util/concurrent/ScheduledExecutorService;", "h", "J", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: sh0.p */
/* loaded from: classes17.dex */
public final class RunnableC68727p implements Runnable {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68726o reader;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68725n observer;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ScheduledExecutorService executor;

    /* renamed from: h, reason: from kotlin metadata */
    public final long periodMs;

    public RunnableC68727p(@NotNull InterfaceC21725e sdkCore, @NotNull InterfaceC68726o reader, @NotNull InterfaceC68725n observer, @NotNull ScheduledExecutorService executor, long j14) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.sdkCore = sdkCore;
        this.reader = reader;
        this.observer = observer;
        this.executor = executor;
        this.periodMs = j14;
    }

    @Override // java.lang.Runnable
    public void run() {
        Double dMo214795a;
        if (RumContext.INSTANCE.m64078a(this.sdkCore.mo63810a("rum")).getViewType() == EnumC27274n.FOREGROUND && (dMo214795a = this.reader.mo214795a()) != null) {
            this.observer.mo214792c(dMo214795a.doubleValue());
        }
        C29924b.m89289b(this.executor, "Vitals monitoring", this.periodMs, TimeUnit.MILLISECONDS, this.sdkCore.mo63813g(), this);
    }
}
