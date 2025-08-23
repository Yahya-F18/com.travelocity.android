package kotlin;

import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41399e;
import org.jetbrains.annotations.NotNull;
import xv3.C84056d2;

/* compiled from: SafeCollector.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00182\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010'R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00106\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lbw3/t;", "T", "Law3/j;", "Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "collector", "Lkotlin/coroutines/CoroutineContext;", "collectContext", "<init>", "(Law3/j;Lkotlin/coroutines/CoroutineContext;)V", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Lkotlin/Result;", "", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "releaseIntercepted", "()V", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/Continuation;", "uCont", "x", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)Ljava/lang/Object;", "currentContext", "previousContext", "n", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "Lbw3/k;", "exception", "y", "(Lbw3/k;Ljava/lang/Object;)V", "d", "Law3/j;", "e", "Lkotlin/coroutines/CoroutineContext;", "", PhoneLaunchActivity.TAG, "I", "collectContextSize", "g", "lastEmissionContext", "h", "Lkotlin/coroutines/Continuation;", "completion_", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw3.t */
/* loaded from: classes11.dex */
public final class C7176t<T> extends ContinuationImpl implements InterfaceC5606j<T>, CoroutineStackFrame {

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final InterfaceC5606j<T> collector;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final CoroutineContext collectContext;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    public final int collectContextSize;

    /* renamed from: g, reason: from kotlin metadata */
    public CoroutineContext lastEmissionContext;

    /* renamed from: h, reason: from kotlin metadata */
    public Continuation<? super Unit> completion_;

    /* JADX WARN: Multi-variable type inference failed */
    public C7176t(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull CoroutineContext coroutineContext) {
        super(C7172p.f37365d, EmptyCoroutineContext.f160155d);
        this.collector = interfaceC5606j;
        this.collectContext = coroutineContext;
        this.collectContextSize = ((Number) coroutineContext.fold(0, new Function2() { // from class: bw3.s
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C7176t.m30404w(((Integer) obj).intValue(), (CoroutineContext.Element) obj2));
            }
        })).intValue();
    }

    /* renamed from: w */
    public static final int m30404w(int i14, CoroutineContext.Element element) {
        return i14 + 1;
    }

    @Override // aw3.InterfaceC5606j
    public Object emit(T t14, @NotNull Continuation<? super Unit> continuation) {
        try {
            Object objM30406x = m30406x(continuation, t14);
            if (objM30406x == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM30406x == C23268a.m68194g() ? objM30406x : Unit.f159932a;
        } catch (Throwable th4) {
            this.lastEmissionContext = new C7167k(th4, continuation.getContext());
            throw th4;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation<? super Unit> continuation = this.completion_;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.Continuation
    @NotNull
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this.lastEmissionContext;
        return coroutineContext == null ? EmptyCoroutineContext.f160155d : coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public Object invokeSuspend(@NotNull Object result) {
        Throwable thM122977e = Result.m122977e(result);
        if (thM122977e != null) {
            this.lastEmissionContext = new C7167k(thM122977e, getContext());
        }
        Continuation<? super Unit> continuation = this.completion_;
        if (continuation != null) {
            continuation.resumeWith(result);
        }
        return C23268a.m68194g();
    }

    /* renamed from: n */
    public final void m30405n(CoroutineContext currentContext, CoroutineContext previousContext, T value) {
        if (previousContext instanceof C7167k) {
            m30407y((C7167k) previousContext, value);
        }
        C7179w.m30411b(this, currentContext);
    }

    @Override // kotlin.coroutines.jvm.internal.ContinuationImpl, kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }

    /* renamed from: x */
    public final Object m30406x(Continuation<? super Unit> uCont, T value) {
        CoroutineContext f160152d = uCont.getContext();
        C84056d2.m264474k(f160152d);
        CoroutineContext coroutineContext = this.lastEmissionContext;
        if (coroutineContext != f160152d) {
            m30405n(f160152d, coroutineContext, value);
            this.lastEmissionContext = f160152d;
        }
        this.completion_ = uCont;
        Function3 function3 = Function3.f37376a;
        InterfaceC5606j<T> interfaceC5606j = this.collector;
        Intrinsics.m123813h(interfaceC5606j, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Intrinsics.m123813h(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = function3.invoke(interfaceC5606j, value, this);
        if (!Intrinsics.m123810e(objInvoke, C23268a.m68194g())) {
            this.completion_ = null;
        }
        return objInvoke;
    }

    /* renamed from: y */
    public final void m30407y(C7167k exception, Object value) {
        throw new IllegalStateException(C41399e.m130387f("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + exception.e + ", but then emission attempt of value '" + value + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }
}
