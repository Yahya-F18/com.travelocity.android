package xv3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompletionState.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B%\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u000b\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¨\u0006\u000e"}, m122960d2 = {"Lxv3/s;", "Lxv3/c0;", "Lkotlin/coroutines/Continuation;", "continuation", "", "cause", "", "handled", "<init>", "(Lkotlin/coroutines/Continuation;Ljava/lang/Throwable;Z)V", "e", "()Z", "", "_resumed", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.s */
/* loaded from: classes11.dex */
public final class C84118s extends C84049c0 {

    /* renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f346813c = AtomicIntegerFieldUpdater.newUpdater(C84118s.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public C84118s(@NotNull Continuation<?> continuation, Throwable th4, boolean z14) {
        if (th4 == null) {
            th4 = new CancellationException("Continuation " + continuation + " was cancelled normally");
        }
        super(th4, z14);
        this._resumed$volatile = 0;
    }

    /* renamed from: e */
    public final boolean m264732e() {
        return f346813c.compareAndSet(this, 0, 1);
    }
}
