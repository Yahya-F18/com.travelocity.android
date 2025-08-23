package androidx.work;

import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84098n;

/* compiled from: ListenableFuture.kt */
@Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "R", "run"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 176)
@SourceDebugExtension
/* renamed from: androidx.work.s */
/* loaded from: classes12.dex */
public final class RunnableC4953s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ InterfaceC84098n<Object> f27049d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceFutureC19207o<Object> f27050e;

    public RunnableC4953s(InterfaceC84098n<Object> interfaceC84098n, InterfaceFutureC19207o<Object> interfaceFutureC19207o) {
        this.f27049d = interfaceC84098n;
        this.f27050e = interfaceFutureC19207o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC84098n<Object> interfaceC84098n = this.f27049d;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(this.f27050e.get()));
        } catch (Throwable th4) {
            Throwable cause = th4.getCause();
            if (cause == null) {
                cause = th4;
            }
            if (th4 instanceof CancellationException) {
                this.f27049d.mo106804G(cause);
                return;
            }
            InterfaceC84098n<Object> interfaceC84098n2 = this.f27049d;
            Result.Companion companion2 = Result.INSTANCE;
            interfaceC84098n2.resumeWith(Result.m122974b(ResultKt.m122983a(cause)));
        }
    }
}
