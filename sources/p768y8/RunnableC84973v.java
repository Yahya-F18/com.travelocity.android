package p768y8;

import androidx.work.WorkerParameters;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p567r8.C63818a0;
import p567r8.C63857u;

/* compiled from: StartWorkRunnable.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ly8/v;", "Ljava/lang/Runnable;", "Lr8/u;", "processor", "Lr8/a0;", "startStopToken", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "<init>", "(Lr8/u;Lr8/a0;Landroidx/work/WorkerParameters$a;)V", "", "run", "()V", "d", "Lr8/u;", "e", "Lr8/a0;", PhoneLaunchActivity.TAG, "Landroidx/work/WorkerParameters$a;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y8.v */
/* loaded from: classes12.dex */
public final class RunnableC84973v implements Runnable {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C63857u processor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C63818a0 startStopToken;

    /* renamed from: f, reason: from kotlin metadata */
    public final WorkerParameters.C4889a runtimeExtras;

    public RunnableC84973v(@NotNull C63857u processor, @NotNull C63818a0 startStopToken, WorkerParameters.C4889a c4889a) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(startStopToken, "startStopToken");
        this.processor = processor;
        this.startStopToken = startStopToken;
        this.runtimeExtras = c4889a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.processor.m198642p(this.startStopToken, this.runtimeExtras);
    }
}
