package androidx.work;

import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p803z8.C86922c;
import xv3.InterfaceC84046b2;

/* compiled from: ListenableFuture.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t2\u000e\u0010\r\u001a\n \n*\u0004\u0018\u00010\f0\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n \n*\u0004\u0018\u00018\u00008\u0000H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0015J0\u0010\u0014\u001a\n \n*\u0004\u0018\u00018\u00008\u00002\u0006\u0010\u000b\u001a\u00020\u00162\u000e\u0010\r\u001a\n \n*\u0004\u0018\u00010\u00170\u0017H\u0096\u0003¢\u0006\u0004\b\u0014\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00028\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Landroidx/work/q;", "R", "Lcom/google/common/util/concurrent/o;", "Lxv3/b2;", "job", "Lz8/c;", "underlying", "<init>", "(Lxv3/b2;Lz8/c;)V", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "p0", "Ljava/util/concurrent/Executor;", "p1", "", "addListener", "(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V", "", "cancel", "(Z)Z", "get", "()Ljava/lang/Object;", "", "Ljava/util/concurrent/TimeUnit;", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "isCancelled", "()Z", "isDone", "result", "b", "(Ljava/lang/Object;)V", "d", "Lxv3/b2;", "e", "Lz8/c;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.q */
/* loaded from: classes12.dex */
public final class C4950q<R> implements InterfaceFutureC19207o<R> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84046b2 job;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C86922c<R> underlying;

    /* compiled from: ListenableFuture.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "R", "throwable", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.work.q$a */
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C4950q<R> f27046d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4950q<R> c4950q) {
            super(1);
            this.f27046d = c4950q;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            if (th4 == null) {
                if (!this.f27046d.underlying.isDone()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            } else {
                if (th4 instanceof CancellationException) {
                    this.f27046d.underlying.cancel(true);
                    return;
                }
                C86922c c86922c = this.f27046d.underlying;
                Throwable cause = th4.getCause();
                if (cause != null) {
                    th4 = cause;
                }
                c86922c.mo272756p(th4);
            }
        }
    }

    public C4950q(@NotNull InterfaceC84046b2 job, @NotNull C86922c<R> underlying) {
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(underlying, "underlying");
        this.job = job;
        this.underlying = underlying;
        job.mo264438x(new a(this));
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC19207o
    public void addListener(Runnable p04, Executor p14) {
        this.underlying.addListener(p04, p14);
    }

    /* renamed from: b */
    public final void m23590b(R result) {
        this.underlying.mo272755o(result);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean p04) {
        return this.underlying.cancel(p04);
    }

    @Override // java.util.concurrent.Future
    public R get() {
        return this.underlying.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.underlying.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.underlying.isDone();
    }

    @Override // java.util.concurrent.Future
    public R get(long p04, TimeUnit p14) {
        return this.underlying.get(p04, p14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C4950q(InterfaceC84046b2 interfaceC84046b2, C86922c c86922c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 2) != 0) {
            c86922c = C86922c.m272766s();
            Intrinsics.checkNotNullExpressionValue(c86922c, "create()");
        }
        this(interfaceC84046b2, c86922c);
    }
}
