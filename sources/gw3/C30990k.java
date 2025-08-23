package gw3;

import cw3.C20890k;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;

/* compiled from: Dispatcher.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lgw3/k;", "Lxv3/k0;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "t0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "q0", "", "parallelism", "", "name", "z0", "(ILjava/lang/String;)Lxv3/k0;", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw3.k */
/* loaded from: classes11.dex */
public final class C30990k extends AbstractC84087k0 {

    /* renamed from: e */
    @NotNull
    public static final C30990k f115952e = new C30990k();

    @Override // xv3.AbstractC84087k0
    /* renamed from: q0 */
    public void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        C30982c.f115936k.m92379J0(block, true, false);
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: t0 */
    public void mo61089t0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        C30982c.f115936k.m92379J0(block, true, true);
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: toString */
    public String getName() {
        return "Dispatchers.IO";
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: z0 */
    public AbstractC84087k0 mo61090z0(int parallelism, String name) {
        C20890k.m61100a(parallelism);
        return parallelism >= C30989j.f115949d ? C20890k.m61101b(this, name) : super.mo61090z0(parallelism, name);
    }
}
