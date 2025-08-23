package xv3;

import cw3.C20889j0;
import cw3.C20908y;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineContext.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lxv3/d3;", "T", "Lcw3/y;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/coroutines/Continuation;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "", "oldValue", "", "c1", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "", "b1", "()Z", "state", "X0", "(Ljava/lang/Object;)V", "Ljava/lang/ThreadLocal;", "Lkotlin/Pair;", "h", "Ljava/lang/ThreadLocal;", "threadStateToRecover", "threadLocalIsSet", "Z", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.d3 */
/* loaded from: classes11.dex */
public final class C84057d3<T> extends C20908y<T> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ThreadLocal<Pair<CoroutineContext, Object>> threadStateToRecover;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C84057d3(@NotNull CoroutineContext coroutineContext, @NotNull Continuation<? super T> continuation) {
        C84062e3 c84062e3 = C84062e3.f346730d;
        super(coroutineContext.get(c84062e3) == null ? coroutineContext.plus(c84062e3) : coroutineContext, continuation);
        this.threadStateToRecover = new ThreadLocal<>();
        if (continuation.getContext().get(ContinuationInterceptor.INSTANCE) instanceof AbstractC84087k0) {
            return;
        }
        Object objM61099i = C20889j0.m61099i(coroutineContext, null);
        C20889j0.m61096f(coroutineContext, objM61099i);
        m264481c1(coroutineContext, objM61099i);
    }

    @Override // cw3.C20908y, xv3.AbstractC84038a
    /* renamed from: X0 */
    public void mo61175X0(Object state) {
        if (this.threadLocalIsSet) {
            Pair<CoroutineContext, Object> pair = this.threadStateToRecover.get();
            if (pair != null) {
                C20889j0.m61096f(pair.m122967a(), pair.m122968b());
            }
            this.threadStateToRecover.remove();
        }
        Object objM264461a = C84054d0.m264461a(state, this.uCont);
        Continuation<T> continuation = this.uCont;
        CoroutineContext context = continuation.getContext();
        Object objM61099i = C20889j0.m61099i(context, null);
        C84057d3<?> c84057d3M264619m = objM61099i != C20889j0.f71964a ? C84079i0.m264619m(continuation, context, objM61099i) : null;
        try {
            this.uCont.resumeWith(objM264461a);
            Unit unit = Unit.f159932a;
            if (c84057d3M264619m == null || c84057d3M264619m.m264480b1()) {
                C20889j0.m61096f(context, objM61099i);
            }
        } catch (Throwable th4) {
            if (c84057d3M264619m == null || c84057d3M264619m.m264480b1()) {
                C20889j0.m61096f(context, objM61099i);
            }
            throw th4;
        }
    }

    /* renamed from: b1 */
    public final boolean m264480b1() {
        boolean z14 = this.threadLocalIsSet && this.threadStateToRecover.get() == null;
        this.threadStateToRecover.remove();
        return !z14;
    }

    /* renamed from: c1 */
    public final void m264481c1(@NotNull CoroutineContext context, Object oldValue) {
        this.threadLocalIsSet = true;
        this.threadStateToRecover.set(TuplesKt.m122991a(context, oldValue));
    }
}
