package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;
import xv3.AbstractC84045b1;
import xv3.AbstractC84087k0;
import xv3.AbstractC84088k1;
import xv3.C84054d0;
import xv3.C84106p;
import xv3.C84119s0;
import xv3.C84145y2;
import xv3.InterfaceC84098n;

/* compiled from: DispatchedContinuation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005B\u001d\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00028\u0000H\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010-R\u001e\u00100\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b\u000f\u0010.\u0012\u0004\b/\u0010\u0010R\u0014\u00101\u001a\u00020\u001c8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010.R\u001c\u00104\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u001a\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0014R\u0013\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004R\u000b\u0010$\u001a\u00020#8\u0016X\u0096\u0005¨\u0006;"}, m122960d2 = {"Lcw3/g;", "T", "Lxv3/b1;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlin/coroutines/Continuation;", "Lxv3/k0;", "dispatcher", "continuation", "<init>", "(Lxv3/k0;Lkotlin/coroutines/Continuation;)V", "", "n", "()Z", "", "i", "()V", "p", "Lxv3/p;", "j", "()Lxv3/p;", "Lxv3/n;", "", "q", "(Lxv3/n;)Ljava/lang/Throwable;", "cause", "o", "(Ljava/lang/Throwable;)Z", "", "h", "()Ljava/lang/Object;", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "value", "k", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "g", "Lxv3/k0;", "Lkotlin/coroutines/Continuation;", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "_state", "countOrElement", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/coroutines/Continuation;", "delegate", "l", "reusableCancellableContinuation", "_reusableCancellableContinuation", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.g */
/* loaded from: classes11.dex */
public final class C20882g<T> extends AbstractC84045b1<T> implements CoroutineStackFrame, Continuation<T> {

    /* renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f71948k = AtomicReferenceFieldUpdater.newUpdater(C20882g.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: h, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final Continuation<T> continuation;

    /* renamed from: i, reason: from kotlin metadata */
    @JvmField
    public Object _state;

    /* renamed from: j, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final Object countOrElement;

    /* JADX WARN: Multi-variable type inference failed */
    public C20882g(@NotNull AbstractC84087k0 abstractC84087k0, @NotNull Continuation<? super T> continuation) {
        super(-1);
        this.dispatcher = abstractC84087k0;
        this.continuation = continuation;
        this._state = C20884h.f71953a;
        this.countOrElement = C20889j0.m61097g(getContext());
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.continuation;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    public CoroutineContext getContext() {
        return this.continuation.getContext();
    }

    @Override // xv3.AbstractC84045b1
    /* renamed from: h */
    public Object mo61067h() {
        Object obj = this._state;
        this._state = C20884h.f71953a;
        return obj;
    }

    /* renamed from: i */
    public final void m61068i() {
        while (f71948k.get(this) == C20884h.f71954b) {
        }
    }

    /* renamed from: j */
    public final C84106p<T> m61069j() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f71948k;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f71948k.set(this, C20884h.f71954b);
                return null;
            }
            if (obj instanceof C84106p) {
                if (C56828b.m177246a(f71948k, this, obj, C20884h.f71954b)) {
                    return (C84106p) obj;
                }
            } else if (obj != C20884h.f71954b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    /* renamed from: k */
    public final void m61070k(@NotNull CoroutineContext context, T value) {
        this._state = value;
        this.resumeMode = 1;
        this.dispatcher.mo61089t0(context, this);
    }

    /* renamed from: l */
    public final C84106p<?> m61071l() {
        Object obj = f71948k.get(this);
        if (obj instanceof C84106p) {
            return (C84106p) obj;
        }
        return null;
    }

    /* renamed from: n */
    public final boolean m61072n() {
        return f71948k.get(this) != null;
    }

    /* renamed from: o */
    public final boolean m61073o(@NotNull Throwable cause) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f71948k;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C20875c0 c20875c0 = C20884h.f71954b;
            if (Intrinsics.m123810e(obj, c20875c0)) {
                if (C56828b.m177246a(f71948k, this, c20875c0, cause)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (C56828b.m177246a(f71948k, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    /* renamed from: p */
    public final void m61074p() {
        m61068i();
        C84106p<?> c84106pM61071l = m61071l();
        if (c84106pM61071l != null) {
            c84106pM61071l.m264707o();
        }
    }

    /* renamed from: q */
    public final Throwable m61075q(@NotNull InterfaceC84098n<?> continuation) {
        C20875c0 c20875c0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f71948k;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            c20875c0 = C20884h.f71954b;
            if (obj != c20875c0) {
                if (obj instanceof Throwable) {
                    if (C56828b.m177246a(f71948k, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!C56828b.m177246a(f71948k, this, c20875c0, continuation));
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@NotNull Object result) {
        Object objM264462b = C84054d0.m264462b(result);
        if (this.dispatcher.mo61167w0(getContext())) {
            this._state = objM264462b;
            this.resumeMode = 0;
            this.dispatcher.mo15152q0(getContext(), this);
            return;
        }
        AbstractC84088k1 abstractC84088k1M264769b = C84145y2.f346831a.m264769b();
        if (abstractC84088k1M264769b.m264638Z0()) {
            this._state = objM264462b;
            this.resumeMode = 0;
            abstractC84088k1M264769b.m264635L0(this);
            return;
        }
        abstractC84088k1M264769b.m264637V0(true);
        try {
            CoroutineContext context = getContext();
            Object objM61099i = C20889j0.m61099i(context, this.countOrElement);
            try {
                this.continuation.resumeWith(result);
                Unit unit = Unit.f159932a;
                while (abstractC84088k1M264769b.m264641d1()) {
                }
            } finally {
                C20889j0.m61096f(context, objM61099i);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @NotNull
    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + C84119s0.m264735c(this.continuation) + ']';
    }

    @Override // xv3.AbstractC84045b1
    @NotNull
    /* renamed from: c */
    public Continuation<T> mo61066c() {
        return this;
    }
}
