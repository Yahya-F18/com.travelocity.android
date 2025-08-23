package xv3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Delay.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lxv3/x0;", "", "", "timeMillis", "Lxv3/n;", "", "continuation", "e", "(JLxv3/n;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lxv3/g1;", "i0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lxv3/g1;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.x0 */
/* loaded from: classes11.dex */
public interface InterfaceC84139x0 {

    /* compiled from: Delay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xv3.x0$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public static InterfaceC84070g1 m264756a(@NotNull InterfaceC84139x0 interfaceC84139x0, long j14, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
            return C84127u0.m264746a().mo61088i0(j14, runnable, coroutineContext);
        }
    }

    /* renamed from: e */
    void mo61087e(long timeMillis, @NotNull InterfaceC84098n<? super Unit> continuation);

    @NotNull
    /* renamed from: i0 */
    InterfaceC84070g1 mo61088i0(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context);
}
