package xv3;

import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import cw3.C20884h;
import cw3.C20908y;
import du3.C23268a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: Builders.common.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013R\u000b\u0010\u0015\u001a\u00020\t8\u0002X\u0082\u0004¨\u0006\u0016"}, m122960d2 = {"Lxv3/a1;", "T", "Lcw3/y;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/coroutines/Continuation;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "", "state", "", "C", "(Ljava/lang/Object;)V", "X0", "b1", "()Ljava/lang/Object;", "", "e1", "()Z", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "_decision", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.a1 */
/* loaded from: classes11.dex */
public final class C84040a1<T> extends C20908y<T> {

    /* renamed from: h */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f346696h = AtomicIntegerFieldUpdater.newUpdater(C84040a1.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public C84040a1(@NotNull CoroutineContext coroutineContext, @NotNull Continuation<? super T> continuation) {
        super(coroutineContext, continuation);
    }

    @Override // cw3.C20908y, xv3.C84071g2
    /* renamed from: C */
    public void mo61174C(Object state) {
        mo61175X0(state);
    }

    @Override // cw3.C20908y, xv3.AbstractC84038a
    /* renamed from: X0 */
    public void mo61175X0(Object state) {
        if (m264419d1()) {
            return;
        }
        C20884h.m61077b(IntrinsicsKt__IntrinsicsJvmKt.m123666d(this.uCont), C84054d0.m264461a(state, this.uCont));
    }

    /* renamed from: b1 */
    public final Object m264418b1() {
        if (m264420e1()) {
            return C23268a.m68194g();
        }
        Object objM264598h = C84076h2.m264598h(m264567p0());
        if (objM264598h instanceof C84049c0) {
            throw ((C84049c0) objM264598h).cause;
        }
        return objM264598h;
    }

    /* renamed from: d1 */
    public final boolean m264419d1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f346696h;
        do {
            int i14 = atomicIntegerFieldUpdater.get(this);
            if (i14 != 0) {
                if (i14 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f346696h.compareAndSet(this, 0, 2));
        return true;
    }

    /* renamed from: e1 */
    public final boolean m264420e1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f346696h;
        do {
            int i14 = atomicIntegerFieldUpdater.get(this);
            if (i14 != 0) {
                if (i14 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f346696h.compareAndSet(this, 0, 1));
        return true;
    }
}
