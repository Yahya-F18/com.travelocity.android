package androidx.compose.foundation.layout;

import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: Intrinsic.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m122960d2 = {"Landroidx/compose/foundation/layout/q0;", "Landroidx/compose/foundation/layout/u0;", "Landroidx/compose/foundation/layout/t0;", OTUXParamsKeys.OT_UX_HEIGHT, "", "enforceIncoming", "<init>", "(Landroidx/compose/foundation/layout/t0;Z)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "H1", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)J", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", "maxIntrinsicHeight", "d", "Landroidx/compose/foundation/layout/t0;", "getHeight", "()Landroidx/compose/foundation/layout/t0;", "K1", "(Landroidx/compose/foundation/layout/t0;)V", "e", "Z", "I1", "()Z", "J1", "(Z)V", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.q0 */
/* loaded from: classes.dex */
public final class C2040q0 extends AbstractC2051u0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public EnumC2048t0 height;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean enforceIncoming;

    public C2040q0(@NotNull EnumC2048t0 enumC2048t0, boolean z14) {
        this.height = enumC2048t0;
        this.enforceIncoming = z14;
    }

    @Override // androidx.compose.foundation.layout.AbstractC2051u0
    /* renamed from: H1 */
    public long mo7549H1(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        int iMo14132I0 = this.height == EnumC2048t0.Min ? interfaceC3318j0.mo14132I0(C42753b.m134727l(j14)) : interfaceC3318j0.mo14136o0(C42753b.m134727l(j14));
        if (iMo14132I0 < 0) {
            iMo14132I0 = 0;
        }
        return C42753b.INSTANCE.m134737d(iMo14132I0);
    }

    @Override // androidx.compose.foundation.layout.AbstractC2051u0
    /* renamed from: I1, reason: from getter */
    public boolean getEnforceIncoming() {
        return this.enforceIncoming;
    }

    /* renamed from: J1 */
    public void m7551J1(boolean z14) {
        this.enforceIncoming = z14;
    }

    /* renamed from: K1 */
    public final void m7552K1(@NotNull EnumC2048t0 enumC2048t0) {
        this.height = enumC2048t0;
    }

    @Override // androidx.compose.foundation.layout.AbstractC2051u0, p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return this.height == EnumC2048t0.Min ? interfaceC3338r.mo14132I0(i14) : interfaceC3338r.mo14136o0(i14);
    }

    @Override // androidx.compose.foundation.layout.AbstractC2051u0, p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return this.height == EnumC2048t0.Min ? interfaceC3338r.mo14132I0(i14) : interfaceC3338r.mo14136o0(i14);
    }
}
