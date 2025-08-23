package androidx.compose.p019ui.node;

import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.C3309g0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.C3380f;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p501p1.InterfaceC59251b;

/* compiled from: LookaheadDelegate.kt */
@Metadata(m122959d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u0019\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\u0015¢\u0006\u0002\b\u0017H\u0004ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001c\u0010\u0012J\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010\u001fJ%\u0010'\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R(\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u0010\u000bR$\u00105\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0017\u0010;\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R(\u0010B\u001a\u0004\u0018\u00010<2\b\u0010=\u001a\u0004\u0018\u00010<8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b>\u0010?\"\u0004\b@\u0010AR&\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e028\u0004X\u0084\u0004¢\u0006\f\n\u0004\bC\u00104\u001a\u0004\bD\u0010ER\u0016\u0010I\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010L\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020<8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010KR\u0014\u0010U\u001a\u00020R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010X\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010WR\u0016\u0010\\\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b[\u0010HR\u0014\u0010`\u001a\u00020]8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0014\u0010d\u001a\u00020a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u001a\u0010g\u001a\u00020e8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bf\u00100R\u001a\u0010j\u001a\u00020h8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bi\u00100R\u0014\u0010n\u001a\u00020k8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0016\u0010r\u001a\u0004\u0018\u00010o8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010q\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006s"}, m122960d2 = {"Landroidx/compose/ui/node/i;", "Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/l;", "coordinator", "<init>", "(Landroidx/compose/ui/node/l;)V", "Ll2/n;", "position", "", "l2", "(J)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "e2", "(Landroidx/compose/ui/layout/a;)I", "Y1", "()V", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "z1", "(JFLkotlin/jvm/functions/Function1;)V", "m2", "k2", OTUXParamsKeys.OT_UX_HEIGHT, "R0", "(I)I", "W0", OTUXParamsKeys.OT_UX_WIDTH, "I0", "o0", "ancestor", "", "excludingAgnosticOffset", "n2", "(Landroidx/compose/ui/node/i;Z)J", "s", "Landroidx/compose/ui/node/l;", "h2", "()Landroidx/compose/ui/node/l;", "t", "J", "Q1", "()J", "o2", "", "u", "Ljava/util/Map;", "oldAlignmentLines", "Landroidx/compose/ui/layout/g0;", Defaults.ABLY_VERSION_PARAM, "Landroidx/compose/ui/layout/g0;", "i2", "()Landroidx/compose/ui/layout/g0;", "lookaheadLayoutCoordinates", "Landroidx/compose/ui/layout/l0;", "result", "w", "Landroidx/compose/ui/layout/l0;", "p2", "(Landroidx/compose/ui/layout/l0;)V", "_measureResult", "x", "f2", "()Ljava/util/Map;", "cachedAlignmentLinesMap", "K1", "()Landroidx/compose/ui/node/h;", "child", "M1", "()Z", "hasMeasureResult", "N1", "()Landroidx/compose/ui/layout/l0;", "measureResult", "N0", "isLookingAhead", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "getDensity", "()F", "density", "t1", "fontScale", "O1", LocalState.JSON_PROPERTY_PARENT, "Landroidx/compose/ui/node/LayoutNode;", "w0", "()Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "Landroidx/compose/ui/layout/w;", "L1", "()Landroidx/compose/ui/layout/w;", "coordinates", "Ll2/r;", "j2", "size", "Ll2/b;", "g2", "constraints", "Lp1/b;", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "()Lp1/b;", "alignmentLinesOwner", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "parentData", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.node.i */
/* loaded from: classes.dex */
public abstract class AbstractC3383i extends AbstractC3382h implements InterfaceC3318j0 {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3386l coordinator;

    /* renamed from: u, reason: from kotlin metadata */
    public Map<AbstractC3290a, Integer> oldAlignmentLines;

    /* renamed from: w, reason: from kotlin metadata */
    public InterfaceC3324l0 _measureResult;

    /* renamed from: t, reason: from kotlin metadata */
    public long position = C42765n.INSTANCE.m134818a();

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final C3309g0 lookaheadLayoutCoordinates = new C3309g0(this);

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Map<AbstractC3290a, Integer> cachedAlignmentLinesMap = new LinkedHashMap();

    public AbstractC3383i(@NotNull AbstractC3386l abstractC3386l) {
        this.coordinator = abstractC3386l;
    }

    /* renamed from: I0 */
    public abstract int mo14132I0(int width);

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: K1 */
    public AbstractC3382h mo14534K1() {
        AbstractC3386l wrapped = this.coordinator.getWrapped();
        if (wrapped != null) {
            return wrapped.getLookaheadDelegate();
        }
        return null;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    @NotNull
    /* renamed from: L1 */
    public InterfaceC3348w mo14535L1() {
        return this.lookaheadLayoutCoordinates;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: M1 */
    public boolean mo14536M1() {
        return this._measureResult != null;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h, androidx.compose.p019ui.layout.InterfaceC3340s
    /* renamed from: N0 */
    public boolean mo8220N0() {
        return true;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    @NotNull
    /* renamed from: N1 */
    public InterfaceC3324l0 mo14537N1() {
        InterfaceC3324l0 interfaceC3324l0 = this._measureResult;
        if (interfaceC3324l0 != null) {
            return interfaceC3324l0;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: O1 */
    public AbstractC3382h mo14538O1() {
        AbstractC3386l wrappedBy = this.coordinator.getWrappedBy();
        if (wrappedBy != null) {
            return wrappedBy.getLookaheadDelegate();
        }
        return null;
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: Q1, reason: from getter */
    public long getPosition() {
        return this.position;
    }

    /* renamed from: R0 */
    public abstract int mo14133R0(int height);

    /* renamed from: W0 */
    public abstract int mo14134W0(int height);

    @Override // androidx.compose.p019ui.node.AbstractC3382h
    /* renamed from: Y1 */
    public void mo14548Y1() {
        mo13999z1(getPosition(), 0.0f, null);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3330n0, androidx.compose.p019ui.layout.InterfaceC3338r
    /* renamed from: a */
    public Object getParentData() {
        return this.coordinator.getParentData();
    }

    @NotNull
    /* renamed from: d2 */
    public InterfaceC59251b m14555d2() {
        InterfaceC59251b interfaceC59251bM14410C = this.coordinator.getLayoutNode().getLayoutDelegate().m14410C();
        Intrinsics.m123812g(interfaceC59251bM14410C);
        return interfaceC59251bM14410C;
    }

    /* renamed from: e2 */
    public final int m14556e2(@NotNull AbstractC3290a alignmentLine) {
        Integer num = this.cachedAlignmentLinesMap.get(alignmentLine);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @NotNull
    /* renamed from: f2 */
    public final Map<AbstractC3290a, Integer> m14557f2() {
        return this.cachedAlignmentLinesMap;
    }

    /* renamed from: g2 */
    public final long m14558g2() {
        return getMeasurementConstraints();
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return this.coordinator.getDensity();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3340s
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return this.coordinator.getLayoutDirection();
    }

    @NotNull
    /* renamed from: h2, reason: from getter */
    public final AbstractC3386l getCoordinator() {
        return this.coordinator;
    }

    @NotNull
    /* renamed from: i2, reason: from getter */
    public final C3309g0 getLookaheadLayoutCoordinates() {
        return this.lookaheadLayoutCoordinates;
    }

    /* renamed from: j2 */
    public final long m14561j2() {
        return C42770s.m134851a(getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
    }

    /* renamed from: k2 */
    public void mo14383k2() {
        mo14537N1().mo7686x();
    }

    /* renamed from: l2 */
    public final void m14562l2(long position) {
        if (!C42765n.m134809i(getPosition(), position)) {
            m14565o2(position);
            C3380f.a aVarM14415H = getLayoutNode().getLayoutDelegate().getLookaheadPassDelegate();
            if (aVarM14415H != null) {
                aVarM14415H.m14466T1();
            }
            m14542S1(this.coordinator);
        }
        if (getIsPlacingForAlignment()) {
            return;
        }
        m14532I1(mo14537N1());
    }

    /* renamed from: m2 */
    public final void m14563m2(long position) {
        m14562l2(C42765n.m134814n(position, getApparentToRealOffset()));
    }

    /* renamed from: n2 */
    public final long m14564n2(@NotNull AbstractC3383i ancestor, boolean excludingAgnosticOffset) {
        long jM134818a = C42765n.INSTANCE.m134818a();
        while (!Intrinsics.m123810e(this, ancestor)) {
            if (!this.getIsPlacedUnderMotionFrameOfReference() || !excludingAgnosticOffset) {
                jM134818a = C42765n.m134814n(jM134818a, this.getPosition());
            }
            AbstractC3386l wrappedBy = this.coordinator.getWrappedBy();
            Intrinsics.m123812g(wrappedBy);
            this = wrappedBy.getLookaheadDelegate();
            Intrinsics.m123812g(this);
        }
        return jM134818a;
    }

    /* renamed from: o0 */
    public abstract int mo14136o0(int width);

    /* renamed from: o2 */
    public void m14565o2(long j14) {
        this.position = j14;
    }

    /* renamed from: p2 */
    public final void m14566p2(InterfaceC3324l0 interfaceC3324l0) {
        Unit unit;
        Map<AbstractC3290a, Integer> map;
        if (interfaceC3324l0 != null) {
            m13988D1(C42770s.m134851a(interfaceC3324l0.getF18798a(), interfaceC3324l0.getF18799b()));
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m13988D1(C42769r.INSTANCE.m134850a());
        }
        if (!Intrinsics.m123810e(this._measureResult, interfaceC3324l0) && interfaceC3324l0 != null && ((((map = this.oldAlignmentLines) != null && !map.isEmpty()) || !interfaceC3324l0.mo7684v().isEmpty()) && !Intrinsics.m123810e(interfaceC3324l0.mo7684v(), this.oldAlignmentLines))) {
            m14555d2().getAlignmentLines().m185228m();
            Map linkedHashMap = this.oldAlignmentLines;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.oldAlignmentLines = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(interfaceC3324l0.mo7684v());
        }
        this._measureResult = interfaceC3324l0;
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return this.coordinator.getFontScale();
    }

    @Override // androidx.compose.p019ui.node.AbstractC3382h, p501p1.InterfaceC59270h0
    @NotNull
    /* renamed from: w0 */
    public LayoutNode getLayoutNode() {
        return this.coordinator.getLayoutNode();
    }

    @Override // androidx.compose.p019ui.layout.AbstractC3298c1
    /* renamed from: z1 */
    public final void mo13999z1(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock) {
        m14562l2(position);
        if (getIsShallowPlacing()) {
            return;
        }
        mo14383k2();
    }
}
