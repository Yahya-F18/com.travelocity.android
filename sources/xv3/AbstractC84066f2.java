package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20896n;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lxv3/f2;", "Lcw3/n;", "Lxv3/g1;", "Lxv3/w1;", "<init>", "()V", "", "dispose", "", "toString", "()Ljava/lang/String;", "", "cause", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Throwable;)V", "Lxv3/g2;", "g", "Lxv3/g2;", "t", "()Lxv3/g2;", "w", "(Lxv3/g2;)V", "job", "", "u", "()Z", "onCancelling", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "isActive", "Lxv3/l2;", "getList", "()Lxv3/l2;", "list", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xv3.f2 */
/* loaded from: classes11.dex */
public abstract class AbstractC84066f2 extends C20896n implements InterfaceC84070g1, InterfaceC84136w1 {

    /* renamed from: g, reason: from kotlin metadata */
    public C84071g2 job;

    @Override // xv3.InterfaceC84136w1
    /* renamed from: a */
    public boolean getIsActive() {
        return true;
    }

    @Override // xv3.InterfaceC84070g1
    public void dispose() {
        m264519t().m264542L0(this);
    }

    @Override // xv3.InterfaceC84136w1
    public C84093l2 getList() {
        return null;
    }

    @NotNull
    /* renamed from: t */
    public final C84071g2 m264519t() {
        C84071g2 c84071g2 = this.job;
        if (c84071g2 != null) {
            return c84071g2;
        }
        Intrinsics.m123828w("job");
        return null;
    }

    @Override // cw3.C20896n
    @NotNull
    public String toString() {
        return C84119s0.m264733a(this) + '@' + C84119s0.m264734b(this) + "[job@" + C84119s0.m264734b(m264519t()) + ']';
    }

    /* renamed from: u */
    public abstract boolean mo264421u();

    /* renamed from: v */
    public abstract void mo264422v(Throwable cause);

    /* renamed from: w */
    public final void m264520w(@NotNull C84071g2 c84071g2) {
        this.job = c84071g2;
    }
}
