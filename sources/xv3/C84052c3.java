package xv3;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: Unconfined.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lxv3/c3;", "Lxv3/k0;", "<init>", "()V", "", "parallelism", "", "name", "z0", "(ILjava/lang/String;)Lxv3/k0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "w0", "(Lkotlin/coroutines/CoroutineContext;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.c3 */
/* loaded from: classes11.dex */
public final class C84052c3 extends AbstractC84087k0 {

    /* renamed from: e */
    @NotNull
    public static final C84052c3 f346715e = new C84052c3();

    @Override // xv3.AbstractC84087k0
    /* renamed from: q0 */
    public void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        C84072g3 c84072g3 = (C84072g3) context.get(C84072g3.INSTANCE);
        if (c84072g3 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        c84072g3.dispatcherWasUnconfined = true;
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: toString */
    public String getName() {
        return "Dispatchers.Unconfined";
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: w0 */
    public boolean mo61167w0(@NotNull CoroutineContext context) {
        return false;
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: z0 */
    public AbstractC84087k0 mo61090z0(int parallelism, String name) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }
}
