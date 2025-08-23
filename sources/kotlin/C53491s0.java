package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.C84061e2;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: Effects.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B8\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000eR5\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Ln0/s0;", "Ln0/d2;", "Lkotlin/coroutines/CoroutineContext;", "parentCoroutineContext", "Lkotlin/Function2;", "Lxv3/o0;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "task", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V", "b", "()V", PhoneLaunchActivity.TAG, "e", "d", "Lkotlin/jvm/functions/Function2;", "Lxv3/o0;", "scope", "Lxv3/b2;", "Lxv3/b2;", "job", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: n0.s0 */
/* loaded from: classes.dex */
public final class C53491s0 implements InterfaceC53425d2 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> task;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC84046b2 job;

    /* JADX WARN: Multi-variable type inference failed */
    public C53491s0(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.task = function2;
        this.scope = C84107p0.m264714a(coroutineContext);
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: b */
    public void mo6433b() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            C84061e2.m264503f(interfaceC84046b2, "Old job was still running!", null, 2, null);
        }
        this.job = C84086k.m264625d(this.scope, null, null, this.task, 3, null);
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: e */
    public void mo6436e() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            interfaceC84046b2.mo264434d(new C53499u0());
        }
        this.job = null;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: f */
    public void mo6437f() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            interfaceC84046b2.mo264434d(new C53499u0());
        }
        this.job = null;
    }
}
