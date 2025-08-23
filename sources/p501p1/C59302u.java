package p501p1;

import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: IntrinsicsPolicy.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000fJ\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000fJ\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000fJ\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR+\u0010 \u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e\"\u0004\b\u001f\u0010\u000b¨\u0006!"}, m122960d2 = {"Lp1/u;", "", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Landroidx/compose/ui/layout/k0;", "policy", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/k0;)V", "measurePolicy", "", "k", "(Landroidx/compose/ui/layout/k0;)V", "", OTUXParamsKeys.OT_UX_HEIGHT, "g", "(I)I", OTUXParamsKeys.OT_UX_WIDTH, PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "i", "h", "e", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/node/LayoutNode;", "getLayoutNode", "()Landroidx/compose/ui/node/LayoutNode;", "<set-?>", "Ln0/i1;", "()Landroidx/compose/ui/layout/k0;", "j", "measurePolicyState", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.u */
/* loaded from: classes.dex */
public final class C59302u {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode layoutNode;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 measurePolicyState;

    public C59302u(@NotNull LayoutNode layoutNode, @NotNull InterfaceC3321k0 interfaceC3321k0) {
        this.layoutNode = layoutNode;
        this.measurePolicyState = C53513x2.m167685f(interfaceC3321k0, null, 2, null);
    }

    /* renamed from: a */
    public final InterfaceC3321k0 m185448a() {
        return (InterfaceC3321k0) this.measurePolicyState.getValue();
    }

    /* renamed from: b */
    public final int m185449b(int width) {
        return m185448a().mo6309f(this.layoutNode.m14297o0(), this.layoutNode.m14212E(), width);
    }

    /* renamed from: c */
    public final int m185450c(int height) {
        return m185448a().mo6310h(this.layoutNode.m14297o0(), this.layoutNode.m14212E(), height);
    }

    /* renamed from: d */
    public final int m185451d(int width) {
        return m185448a().mo6309f(this.layoutNode.m14297o0(), this.layoutNode.m14209D(), width);
    }

    /* renamed from: e */
    public final int m185452e(int height) {
        return m185448a().mo6310h(this.layoutNode.m14297o0(), this.layoutNode.m14209D(), height);
    }

    /* renamed from: f */
    public final int m185453f(int width) {
        return m185448a().mo6307d(this.layoutNode.m14297o0(), this.layoutNode.m14212E(), width);
    }

    /* renamed from: g */
    public final int m185454g(int height) {
        return m185448a().mo6308e(this.layoutNode.m14297o0(), this.layoutNode.m14212E(), height);
    }

    /* renamed from: h */
    public final int m185455h(int width) {
        return m185448a().mo6307d(this.layoutNode.m14297o0(), this.layoutNode.m14209D(), width);
    }

    /* renamed from: i */
    public final int m185456i(int height) {
        return m185448a().mo6308e(this.layoutNode.m14297o0(), this.layoutNode.m14209D(), height);
    }

    /* renamed from: j */
    public final void m185457j(InterfaceC3321k0 interfaceC3321k0) {
        this.measurePolicyState.setValue(interfaceC3321k0);
    }

    /* renamed from: k */
    public final void m185458k(@NotNull InterfaceC3321k0 measurePolicy) {
        m185457j(measurePolicy);
    }
}
