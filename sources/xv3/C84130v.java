package xv3;

import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lxv3/v;", "Lxv3/f2;", "Lxv3/u;", "Lxv3/w;", "childJob", "<init>", "(Lxv3/w;)V", "", "cause", "", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Throwable;)V", "", "b", "(Ljava/lang/Throwable;)Z", "h", "Lxv3/w;", "Lxv3/b2;", "getParent", "()Lxv3/b2;", LocalState.JSON_PROPERTY_PARENT, "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.v */
/* loaded from: classes11.dex */
public final class C84130v extends AbstractC84066f2 implements InterfaceC84126u {

    /* renamed from: h, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final InterfaceC84134w childJob;

    public C84130v(@NotNull InterfaceC84134w interfaceC84134w) {
        this.childJob = interfaceC84134w;
    }

    @Override // xv3.InterfaceC84126u
    /* renamed from: b */
    public boolean mo264677b(@NotNull Throwable cause) {
        return m264519t().mo30398S(cause);
    }

    @Override // xv3.InterfaceC84126u
    @NotNull
    public InterfaceC84046b2 getParent() {
        return m264519t();
    }

    @Override // xv3.AbstractC84066f2
    /* renamed from: u */
    public boolean mo264421u() {
        return true;
    }

    @Override // xv3.AbstractC84066f2
    /* renamed from: v */
    public void mo264422v(Throwable cause) {
        this.childJob.mo264566n0(m264519t());
    }
}
