package p768y8;

import androidx.work.AbstractC4957v;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p567r8.C63818a0;
import p567r8.C63857u;

/* compiled from: StopWorkRunnable.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ly8/x;", "Ljava/lang/Runnable;", "Lr8/u;", "processor", "Lr8/a0;", "token", "", "stopInForeground", "", "reason", "<init>", "(Lr8/u;Lr8/a0;ZI)V", "(Lr8/u;Lr8/a0;Z)V", "", "run", "()V", "d", "Lr8/u;", "e", "Lr8/a0;", PhoneLaunchActivity.TAG, "Z", "g", "I", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y8.x */
/* loaded from: classes12.dex */
public final class RunnableC84975x implements Runnable {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C63857u processor;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C63818a0 token;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean stopInForeground;

    /* renamed from: g, reason: from kotlin metadata */
    public final int reason;

    public RunnableC84975x(@NotNull C63857u processor, @NotNull C63818a0 token, boolean z14, int i14) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(token, "token");
        this.processor = processor;
        this.token = token;
        this.stopInForeground = z14;
        this.reason = i14;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM198645s = this.stopInForeground ? this.processor.m198645s(this.token, this.reason) : this.processor.m198646t(this.token, this.reason);
        AbstractC4957v.m23598e().mo23601a(AbstractC4957v.m23600i("StopWorkRunnable"), "StopWorkRunnable for " + this.token.getId().getWorkSpecId() + "; Processor.stopWork = " + zM198645s);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RunnableC84975x(@NotNull C63857u processor, @NotNull C63818a0 token, boolean z14) {
        this(processor, token, z14, -512);
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(token, "token");
    }
}
