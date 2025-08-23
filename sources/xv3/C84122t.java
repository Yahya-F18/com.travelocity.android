package xv3;

import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* compiled from: CancellableContinuationImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lxv3/t;", "Lxv3/f2;", "Lxv3/p;", "child", "<init>", "(Lxv3/p;)V", "", "cause", "", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Throwable;)V", "h", "Lxv3/p;", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.t */
/* loaded from: classes11.dex */
public final class C84122t extends AbstractC84066f2 {

    /* renamed from: h, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final C84106p<?> child;

    public C84122t(@NotNull C84106p<?> c84106p) {
        this.child = c84106p;
    }

    @Override // xv3.AbstractC84066f2
    /* renamed from: u */
    public boolean mo264421u() {
        return true;
    }

    @Override // xv3.AbstractC84066f2
    /* renamed from: v */
    public void mo264422v(Throwable cause) {
        C84106p<?> c84106p = this.child;
        c84106p.m264695J(c84106p.mo264575s(m264519t()));
    }
}
