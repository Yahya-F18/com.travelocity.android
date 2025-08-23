package xv3;

import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Job.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lxv3/i1;", "Lxv3/f2;", "Lxv3/g1;", "handle", "<init>", "(Lxv3/g1;)V", "", "cause", "", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Throwable;)V", "h", "Lxv3/g1;", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.i1 */
/* loaded from: classes11.dex */
public final class C84080i1 extends AbstractC84066f2 {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84070g1 handle;

    public C84080i1(@NotNull InterfaceC84070g1 interfaceC84070g1) {
        this.handle = interfaceC84070g1;
    }

    @Override // xv3.AbstractC84066f2
    /* renamed from: u */
    public boolean mo264421u() {
        return false;
    }

    @Override // xv3.AbstractC84066f2
    /* renamed from: v */
    public void mo264422v(Throwable cause) {
        this.handle.dispose();
    }
}
