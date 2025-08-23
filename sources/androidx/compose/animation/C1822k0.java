package androidx.compose.animation;

import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.InterfaceC53425d2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p396l2.C42770s;

/* compiled from: SharedElement.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002J\u0013\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0019\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R+\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR+\u0010&\u001a\u00020 2\u0006\u0010\f\u001a\u00020 8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u000e\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R+\u0010*\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u000e\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010\u0012R+\u00100\u001a\u00020+2\u0006\u0010\f\u001a\u00020+8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u000e\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R+\u00107\u001a\u0002012\u0006\u0010\f\u001a\u0002018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010\u000e\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010=\u001a\u0004\u0018\u0001088\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u00109\u001a\u0004\b\r\u0010:\"\u0004\b;\u0010<R*\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010J\u001a\u0004\u0018\u00010\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010F\u001a\u0004\b2\u0010G\"\u0004\bH\u0010IR/\u0010O\u001a\u0004\u0018\u00010K2\b\u0010\f\u001a\u0004\u0018\u00010K8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b!\u0010L\"\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0010R\u0017\u0010S\u001a\u00020R8Fø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b'\u0010\u0005R\u0014\u0010U\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\u0010R\u0011\u0010W\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\bV\u0010\u0010\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006X"}, m122960d2 = {"Landroidx/compose/animation/k0;", "", "Ln0/d2;", "Ld1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "", "b", "()V", PhoneLaunchActivity.TAG, "e", "", "<set-?>", "d", "Ln0/i1;", "l", "()Z", "setRenderInOverlayDuringTransition", "(Z)V", "renderInOverlayDuringTransition", "Landroidx/compose/animation/j0;", "n", "()Landroidx/compose/animation/j0;", "setSharedElement", "(Landroidx/compose/animation/j0;)V", "sharedElement", "Landroidx/compose/animation/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/animation/j;", "setBoundsAnimation", "(Landroidx/compose/animation/j;)V", "boundsAnimation", "Landroidx/compose/animation/m0;", "g", "k", "()Landroidx/compose/animation/m0;", "setPlaceHolderSize", "(Landroidx/compose/animation/m0;)V", "placeHolderSize", "h", "m", "setRenderOnlyWhenVisible", "renderOnlyWhenVisible", "Landroidx/compose/animation/l0;", "i", "()Landroidx/compose/animation/l0;", "setOverlayClip", "(Landroidx/compose/animation/l0;)V", "overlayClip", "Landroidx/compose/animation/n0;", "j", "r", "()Landroidx/compose/animation/n0;", "setUserState", "(Landroidx/compose/animation/n0;)V", "userState", "Landroidx/compose/ui/graphics/l1;", "Landroidx/compose/ui/graphics/l1;", "()Landroidx/compose/ui/graphics/l1;", "s", "(Landroidx/compose/ui/graphics/l1;)V", "clipPathInOverlay", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/w;", "Lkotlin/jvm/functions/Function0;", "getLookaheadCoords", "()Lkotlin/jvm/functions/Function0;", "u", "(Lkotlin/jvm/functions/Function0;)V", "lookaheadCoords", "Landroidx/compose/animation/k0;", "()Landroidx/compose/animation/k0;", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/animation/k0;)V", "parentState", "Lg1/c;", "()Lg1/c;", "t", "(Lg1/c;)V", "layer", "o", "shouldRenderBasedOnTarget", "Ld1/m;", "nonNullLookaheadSize", "p", "shouldRenderInOverlay", "q", "shouldRenderInPlace", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.k0 */
/* loaded from: classes.dex */
public final class C1822k0 implements InterfaceC53425d2 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 renderInOverlayDuringTransition;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 sharedElement;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 boundsAnimation;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 placeHolderSize;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 renderOnlyWhenVisible;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 overlayClip;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 userState;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC3195l1 clipPathInOverlay;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public Function0<? extends InterfaceC3348w> lookaheadCoords;

    /* renamed from: m, reason: from kotlin metadata */
    public C1822k0 parentState;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 layer;

    /* renamed from: a */
    public final long m6432a() {
        if (this.lookaheadCoords.invoke() == null) {
            throw new IllegalArgumentException("Error: lookahead coordinates is null.");
        }
        m6445n().m6425d();
        throw null;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: b */
    public void mo6433b() {
        m6445n().m6425d();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: c */
    public final C1819j m6434c() {
        return (C1819j) this.boundsAnimation.getValue();
    }

    /* renamed from: d, reason: from getter */
    public final InterfaceC3195l1 getClipPathInOverlay() {
        return this.clipPathInOverlay;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: f */
    public void mo6437f() {
        m6445n().m6425d();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final C28691c m6438g() {
        return (C28691c) this.layer.getValue();
    }

    /* renamed from: h */
    public final long m6439h() {
        InterfaceC3348w interfaceC3348wInvoke = this.lookaheadCoords.invoke();
        if (interfaceC3348wInvoke != null) {
            return C42770s.m134855e(interfaceC3348wInvoke.mo14052b());
        }
        throw new IllegalArgumentException(("Error: lookahead coordinates is null for " + m6445n().getKey() + '.').toString());
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC1824l0 m6440i() {
        return (InterfaceC1824l0) this.overlayClip.getValue();
    }

    /* renamed from: j, reason: from getter */
    public C1822k0 getParentState() {
        return this.parentState;
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC1826m0 m6442k() {
        return (InterfaceC1826m0) this.placeHolderSize.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final boolean m6443l() {
        return ((Boolean) this.renderInOverlayDuringTransition.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public final boolean m6444m() {
        return ((Boolean) this.renderOnlyWhenVisible.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: n */
    public final C1820j0 m6445n() {
        return (C1820j0) this.sharedElement.getValue();
    }

    /* renamed from: o */
    public final boolean m6446o() {
        return Intrinsics.m123810e(m6445n().getTargetBoundsProvider(), this) || !m6444m();
    }

    /* renamed from: p */
    public final boolean m6447p() {
        return m6446o() && m6445n().m6423b() && m6443l();
    }

    /* renamed from: q */
    public final boolean m6448q() {
        if (m6445n().m6423b()) {
            return !m6447p() && m6446o();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: r */
    public final C1828n0 m6449r() {
        return (C1828n0) this.userState.getValue();
    }

    /* renamed from: s */
    public final void m6450s(InterfaceC3195l1 interfaceC3195l1) {
        this.clipPathInOverlay = interfaceC3195l1;
    }

    /* renamed from: t */
    public final void m6451t(C28691c c28691c) {
        this.layer.setValue(c28691c);
    }

    /* renamed from: u */
    public final void m6452u(@NotNull Function0<? extends InterfaceC3348w> function0) {
        this.lookaheadCoords = function0;
    }

    /* renamed from: v */
    public void m6453v(C1822k0 c1822k0) {
        this.parentState = c1822k0;
    }

    @Override // kotlin.InterfaceC53425d2
    /* renamed from: e */
    public void mo6436e() {
    }
}
