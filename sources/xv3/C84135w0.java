package xv3;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: Builders.common.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lxv3/w0;", "T", "Lxv3/a;", "Lxv3/v0;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "<init>", "(Lkotlin/coroutines/CoroutineContext;Z)V", "g", "()Ljava/lang/Object;", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.w0 */
/* loaded from: classes11.dex */
public class C84135w0<T> extends AbstractC84038a<T> implements InterfaceC84131v0<T> {
    public C84135w0(@NotNull CoroutineContext coroutineContext, boolean z14) {
        super(coroutineContext, true, z14);
    }

    /* renamed from: b1 */
    public static /* synthetic */ <T> Object m264750b1(C84135w0<T> c84135w0, Continuation<? super T> continuation) throws Throwable {
        Object objM264530D = c84135w0.m264530D(continuation);
        C23268a.m68194g();
        return objM264530D;
    }

    @Override // xv3.InterfaceC84131v0
    /* renamed from: g */
    public T mo264748g() {
        return (T) m264559X();
    }

    @Override // xv3.InterfaceC84131v0
    /* renamed from: l */
    public Object mo264749l(@NotNull Continuation<? super T> continuation) {
        return m264750b1(this, continuation);
    }
}
