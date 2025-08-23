package p567r8;

import androidx.work.WorkerParameters;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p011a9.InterfaceC0345b;
import p768y8.RunnableC84973v;
import p768y8.RunnableC84975x;

/* compiled from: WorkLauncher.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lr8/o0;", "Lr8/n0;", "Lr8/u;", "processor", "La9/b;", "workTaskExecutor", "<init>", "(Lr8/u;La9/b;)V", "Lr8/a0;", "workSpecId", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "", "d", "(Lr8/a0;Landroidx/work/WorkerParameters$a;)V", "", "reason", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lr8/a0;I)V", "Lr8/u;", "getProcessor", "()Lr8/u;", "b", "La9/b;", "getWorkTaskExecutor", "()La9/b;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r8.o0 */
/* loaded from: classes12.dex */
public final class C63846o0 implements InterfaceC63844n0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C63857u processor;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0345b workTaskExecutor;

    public C63846o0(@NotNull C63857u processor, @NotNull InterfaceC0345b workTaskExecutor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(workTaskExecutor, "workTaskExecutor");
        this.processor = processor;
        this.workTaskExecutor = workTaskExecutor;
    }

    @Override // p567r8.InterfaceC63844n0
    /* renamed from: a */
    public void mo198593a(@NotNull C63818a0 workSpecId, int reason) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.workTaskExecutor.m953b(new RunnableC84975x(this.processor, workSpecId, false, reason));
    }

    @Override // p567r8.InterfaceC63844n0
    /* renamed from: d */
    public void mo198596d(@NotNull C63818a0 workSpecId, WorkerParameters.C4889a runtimeExtras) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.workTaskExecutor.m953b(new RunnableC84973v(this.processor, workSpecId, runtimeExtras));
    }
}
