package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.node.AbstractC3383i;
import androidx.compose.p019ui.node.AbstractC3386l;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;
import p165d1.C21063i;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42770s;
import p461o1.C56809a;

/* compiled from: LookaheadLayoutCoordinates.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\tJ\u001a\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\tJ\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\tJ\"\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010 \u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0011\u0010)\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010-\u001a\u00020*8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0016\u00100\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u001a\u00104\u001a\u00020\u00068BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b3\u0010,\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00065"}, m122960d2 = {"Landroidx/compose/ui/layout/g0;", "Landroidx/compose/ui/layout/w;", "Landroidx/compose/ui/node/i;", "lookaheadDelegate", "<init>", "(Landroidx/compose/ui/node/i;)V", "Ld1/g;", "relativeToScreen", "r", "(J)J", "relativeToWindow", "A0", "relativeToLocal", "Z", "l0", "sourceCoordinates", "relativeToSource", "s0", "(Landroidx/compose/ui/layout/w;J)J", "", "includeMotionFrameOfReference", "M", "(Landroidx/compose/ui/layout/w;JZ)J", "clipBounds", "Ld1/i;", "i0", "(Landroidx/compose/ui/layout/w;Z)Ld1/i;", "Landroidx/compose/ui/graphics/f1;", "matrix", "", "B0", "(Landroidx/compose/ui/layout/w;[F)V", "P0", "([F)V", "d", "Landroidx/compose/ui/node/i;", "getLookaheadDelegate", "()Landroidx/compose/ui/node/i;", "Landroidx/compose/ui/node/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/node/l;", "coordinator", "Ll2/r;", "b", "()J", "size", "k0", "()Landroidx/compose/ui/layout/w;", "parentLayoutCoordinates", "isAttached", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lookaheadOffset", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.layout.g0 */
/* loaded from: classes.dex */
public final class C3309g0 implements InterfaceC3348w {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3383i lookaheadDelegate;

    public C3309g0(@NotNull AbstractC3383i abstractC3383i) {
        this.lookaheadDelegate = abstractC3383i;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: A0 */
    public long mo14046A0(long relativeToWindow) {
        return C21061g.m61901r(m14051a().mo14046A0(relativeToWindow), m14053c());
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: B0 */
    public void mo14047B0(@NotNull InterfaceC3348w sourceCoordinates, @NotNull float[] matrix) {
        m14051a().mo14047B0(sourceCoordinates, matrix);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: M */
    public long mo14048M(@NotNull InterfaceC3348w sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference) {
        if (!(sourceCoordinates instanceof C3309g0)) {
            AbstractC3383i abstractC3383iM14065a = C3312h0.m14065a(this.lookaheadDelegate);
            return C21061g.m61901r(mo14048M(abstractC3383iM14065a.getLookaheadLayoutCoordinates(), relativeToSource, includeMotionFrameOfReference), abstractC3383iM14065a.getCoordinator().mo14535L1().mo14048M(sourceCoordinates, C21061g.INSTANCE.m61908c(), includeMotionFrameOfReference));
        }
        AbstractC3383i abstractC3383i = ((C3309g0) sourceCoordinates).lookaheadDelegate;
        abstractC3383i.getCoordinator().m14651Z2();
        AbstractC3383i lookaheadDelegate = m14051a().m14679x2(abstractC3383i.getCoordinator()).getLookaheadDelegate();
        if (lookaheadDelegate != null) {
            long jM134813m = C42765n.m134813m(C42765n.m134814n(abstractC3383i.m14564n2(lookaheadDelegate, !includeMotionFrameOfReference), C42766o.m134822d(relativeToSource)), this.lookaheadDelegate.m14564n2(lookaheadDelegate, !includeMotionFrameOfReference));
            return C21062h.m61909a(C42765n.m134810j(jM134813m), C42765n.m134811k(jM134813m));
        }
        AbstractC3383i abstractC3383iM14065a2 = C3312h0.m14065a(abstractC3383i);
        long jM134814n = C42765n.m134814n(C42765n.m134814n(abstractC3383i.m14564n2(abstractC3383iM14065a2, !includeMotionFrameOfReference), abstractC3383iM14065a2.getPosition()), C42766o.m134822d(relativeToSource));
        AbstractC3383i abstractC3383iM14065a3 = C3312h0.m14065a(this.lookaheadDelegate);
        long jM134813m2 = C42765n.m134813m(jM134814n, C42765n.m134814n(this.lookaheadDelegate.m14564n2(abstractC3383iM14065a3, !includeMotionFrameOfReference), abstractC3383iM14065a3.getPosition()));
        long jM61909a = C21062h.m61909a(C42765n.m134810j(jM134813m2), C42765n.m134811k(jM134813m2));
        AbstractC3386l wrappedBy = abstractC3383iM14065a3.getCoordinator().getWrappedBy();
        Intrinsics.m123812g(wrappedBy);
        AbstractC3386l wrappedBy2 = abstractC3383iM14065a2.getCoordinator().getWrappedBy();
        Intrinsics.m123812g(wrappedBy2);
        return wrappedBy.mo14048M(wrappedBy2, jM61909a, includeMotionFrameOfReference);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: P0 */
    public void mo14049P0(@NotNull float[] matrix) {
        m14051a().mo14049P0(matrix);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: Z */
    public long mo14050Z(long relativeToLocal) {
        return m14051a().mo14050Z(C21061g.m61901r(relativeToLocal, m14053c()));
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC3386l m14051a() {
        return this.lookaheadDelegate.getCoordinator();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: b */
    public long mo14052b() {
        AbstractC3383i abstractC3383i = this.lookaheadDelegate;
        return C42770s.m134851a(abstractC3383i.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3383i.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
    }

    /* renamed from: c */
    public final long m14053c() {
        AbstractC3383i abstractC3383iM14065a = C3312h0.m14065a(this.lookaheadDelegate);
        InterfaceC3348w interfaceC3348wMo14535L1 = abstractC3383iM14065a.mo14535L1();
        C21061g.Companion companion = C21061g.INSTANCE;
        return C21061g.m61900q(mo14058s0(interfaceC3348wMo14535L1, companion.m61908c()), m14051a().mo14058s0(abstractC3383iM14065a.getCoordinator(), companion.m61908c()));
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    @NotNull
    /* renamed from: i0 */
    public C21063i mo14054i0(@NotNull InterfaceC3348w sourceCoordinates, boolean clipBounds) {
        return m14051a().mo14054i0(sourceCoordinates, clipBounds);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    public boolean isAttached() {
        return m14051a().isAttached();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: k0 */
    public InterfaceC3348w mo14055k0() {
        AbstractC3383i lookaheadDelegate;
        if (!isAttached()) {
            C56809a.m177183b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        AbstractC3386l wrappedBy = m14051a().getLayoutNode().m14297o0().getWrappedBy();
        if (wrappedBy == null || (lookaheadDelegate = wrappedBy.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.mo14535L1();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: l0 */
    public long mo14056l0(long relativeToLocal) {
        return m14051a().mo14056l0(C21061g.m61901r(relativeToLocal, m14053c()));
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: r */
    public long mo14057r(long relativeToScreen) {
        return C21061g.m61901r(m14051a().mo14057r(relativeToScreen), m14053c());
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3348w
    /* renamed from: s0 */
    public long mo14058s0(@NotNull InterfaceC3348w sourceCoordinates, long relativeToSource) {
        return mo14048M(sourceCoordinates, relativeToSource, true);
    }
}
