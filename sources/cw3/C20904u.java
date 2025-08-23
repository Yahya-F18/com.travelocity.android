package cw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84127u0;
import xv3.InterfaceC84070g1;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84139x0;

/* compiled from: NamedDispatcher.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\u0011\u001a\u00060\u000fj\u0002`\u0010H\u0017¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\bH\u0097A¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcw3/u;", "Lxv3/k0;", "Lxv3/x0;", "dispatcher", "", "name", "<init>", "(Lxv3/k0;Ljava/lang/String;)V", "", "timeMillis", "Lxv3/n;", "", "continuation", "e", "(JLxv3/n;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lxv3/g1;", "i0", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lxv3/g1;", "", "w0", "(Lkotlin/coroutines/CoroutineContext;)Z", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "t0", "toString", "()Ljava/lang/String;", "time", "delay", "(J)V", PhoneLaunchActivity.TAG, "Lxv3/k0;", "g", "Ljava/lang/String;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cw3.u */
/* loaded from: classes11.dex */
public final class C20904u extends AbstractC84087k0 implements InterfaceC84139x0 {

    /* renamed from: e */
    public final /* synthetic */ InterfaceC84139x0 f71990e;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX WARN: Multi-variable type inference failed */
    public C20904u(@NotNull AbstractC84087k0 abstractC84087k0, @NotNull String str) {
        InterfaceC84139x0 interfaceC84139x0 = abstractC84087k0 instanceof InterfaceC84139x0 ? (InterfaceC84139x0) abstractC84087k0 : null;
        this.f71990e = interfaceC84139x0 == null ? C84127u0.m264746a() : interfaceC84139x0;
        this.dispatcher = abstractC84087k0;
        this.name = str;
    }

    @Override // xv3.InterfaceC84139x0
    /* renamed from: e */
    public void mo61087e(long timeMillis, @NotNull InterfaceC84098n<? super Unit> continuation) {
        this.f71990e.mo61087e(timeMillis, continuation);
    }

    @Override // xv3.InterfaceC84139x0
    @NotNull
    /* renamed from: i0 */
    public InterfaceC84070g1 mo61088i0(long timeMillis, @NotNull Runnable block, @NotNull CoroutineContext context) {
        return this.f71990e.mo61088i0(timeMillis, block, context);
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: q0 */
    public void mo15152q0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        this.dispatcher.mo15152q0(context, block);
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: t0 */
    public void mo61089t0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        this.dispatcher.mo61089t0(context, block);
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: toString, reason: from getter */
    public String getName() {
        return this.name;
    }

    @Override // xv3.AbstractC84087k0
    /* renamed from: w0 */
    public boolean mo61167w0(@NotNull CoroutineContext context) {
        return this.dispatcher.mo61167w0(context);
    }
}
