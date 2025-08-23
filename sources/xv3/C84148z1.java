package xv3;

import io.ably.lib.transport.Defaults;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B0\u0012'\u0010\t\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002j\u0002`\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\rR5\u0010\t\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002j\u0002`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000b\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¨\u0006\u0016"}, m122960d2 = {"Lxv3/z1;", "Lxv3/f2;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "<init>", "(Lkotlin/jvm/functions/Function1;)V", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Throwable;)V", "h", "Lkotlin/jvm/functions/Function1;", "", "u", "()Z", "onCancelling", "", "_invoked", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.z1 */
/* loaded from: classes11.dex */
public final class C84148z1 extends AbstractC84066f2 {

    /* renamed from: i */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f346833i = AtomicIntegerFieldUpdater.newUpdater(C84148z1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function1<Throwable, Unit> handler;

    /* JADX WARN: Multi-variable type inference failed */
    public C84148z1(@NotNull Function1<? super Throwable, Unit> function1) {
        this.handler = function1;
    }

    @Override // xv3.AbstractC84066f2
    /* renamed from: u */
    public boolean mo264421u() {
        return true;
    }

    @Override // xv3.AbstractC84066f2
    /* renamed from: v */
    public void mo264422v(Throwable cause) {
        if (f346833i.compareAndSet(this, 0, 1)) {
            this.handler.invoke(cause);
        }
    }
}
