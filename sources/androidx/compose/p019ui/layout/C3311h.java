package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.node.AbstractC3383i;
import androidx.compose.p019ui.node.C3379e;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p461o1.C56809a;

/* compiled from: ApproachMeasureScope.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJO\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r2\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\n*\u00020\u0018H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n*\u00020\u001bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u0018*\u00020\u001bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u0018*\u00020 H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\u001a\u0010#\u001a\u00020\u0018*\u00020\nH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&*\u00020%H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020 *\u00020\u0018H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b)\u0010\"J\u0017\u0010*\u001a\u00020 *\u00020\u001bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b*\u0010\u001fJ\u0017\u0010+\u001a\u00020%*\u00020&H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010(J\u0017\u0010,\u001a\u00020\u001b*\u00020\u0018H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\u001a\u0010.\u001a\u00020\u001b*\u00020 H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010-Jg\u00101\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\r2\u0019\u00100\u001a\u0015\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0002\b\u00132\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0004\b1\u00102R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010D\u001a\u00020=8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020 8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bH\u0010FR\u0014\u0010M\u001a\u00020J8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bK\u0010LR\u001a\u0010Q\u001a\u00020N8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010A\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006T"}, m122960d2 = {"Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/g;", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/node/e;", "coordinator", "Landroidx/compose/ui/layout/e;", "approachNode", "<init>", "(Landroidx/compose/ui/node/e;Landroidx/compose/ui/layout/e;)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/c1$a;", "", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/l0;", "e1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "Ll2/h;", "S0", "(F)I", "Ll2/v;", "B1", "(J)I", "o", "(J)F", "", "x", "(F)F", "w", "(I)F", "Ld1/m;", "Ll2/k;", "n", "(J)J", "w1", "X0", "A", "B", "(F)J", "q", "Landroidx/compose/ui/layout/g1;", "rulers", "C1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "d", "Landroidx/compose/ui/node/e;", Defaults.ABLY_VERSION_PARAM, "()Landroidx/compose/ui/node/e;", "e", "Landroidx/compose/ui/layout/e;", "r", "()Landroidx/compose/ui/layout/e;", "M", "(Landroidx/compose/ui/layout/e;)V", "", PhoneLaunchActivity.TAG, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "L", "(Z)V", "approachMeasureRequired", "getDensity", "()F", "density", "t1", "fontScale", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "Ll2/r;", "G", "()J", "lookaheadSize", "N0", "isLookingAhead", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.layout.h */
/* loaded from: classes.dex */
public final class C3311h implements InterfaceC3308g, InterfaceC3327m0 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C3379e coordinator;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3302e approachNode;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean approachMeasureRequired;

    /* compiled from: ApproachMeasureScope.kt */
    @Metadata(m122959d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013R-\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016¢\u0006\u0002\b\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"androidx/compose/ui/layout/h$a", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getWidth", "()I", OTUXParamsKeys.OT_UX_WIDTH, "b", "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "getAlignmentLines$annotations", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function1;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.h$a */
    public static final class a implements InterfaceC3324l0 {

        /* renamed from: a, reason: from kotlin metadata */
        public final int width;

        /* renamed from: b, reason: from kotlin metadata */
        public final int height;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final Map<AbstractC3290a, Integer> alignmentLines;

        /* renamed from: d, reason: from kotlin metadata */
        public final Function1<InterfaceC3310g1, Unit> rulers;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC3298c1.a, Unit> f18823e;

        /* renamed from: f */
        public final /* synthetic */ C3311h f18824f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i14, int i15, Map<AbstractC3290a, Integer> map, Function1<? super InterfaceC3310g1, Unit> function1, Function1<? super AbstractC3298c1.a, Unit> function12, C3311h c3311h) {
            this.f18823e = function12;
            this.f18824f = c3311h;
            this.width = i14;
            this.height = i15;
            this.alignmentLines = map;
            this.rulers = function1;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        public int getHeight() {
            return this.height;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: getWidth, reason: from getter */
        public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() {
            return this.width;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        @NotNull
        /* renamed from: v */
        public Map<AbstractC3290a, Integer> mo7684v() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: w */
        public Function1<InterfaceC3310g1, Unit> mo7685w() {
            return this.rulers;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: x */
        public void mo7686x() {
            this.f18823e.invoke(this.f18824f.getCoordinator().getPlacementScope());
        }
    }

    public C3311h(@NotNull C3379e c3379e, @NotNull InterfaceC3302e interfaceC3302e) {
        this.coordinator = c3379e;
        this.approachNode = interfaceC3302e;
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: A */
    public long mo6753A(long j14) {
        return this.coordinator.mo6753A(j14);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: B */
    public long mo6754B(float f14) {
        return this.coordinator.mo6754B(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: B1 */
    public int mo6755B1(long j14) {
        return this.coordinator.mo6755B1(j14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3327m0
    @NotNull
    /* renamed from: C1 */
    public InterfaceC3324l0 mo8219C1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, Function1<? super InterfaceC3310g1, Unit> rulers, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
        if (!((width & DefaultPolylineConfiguration.color) == 0 && ((-16777216) & height) == 0)) {
            C56809a.m177183b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(width, height, alignmentLines, rulers, placementBlock, this);
    }

    /* renamed from: G */
    public long m14059G() {
        AbstractC3383i lookaheadDelegate = this.coordinator.getLookaheadDelegate();
        Intrinsics.m123812g(lookaheadDelegate);
        InterfaceC3324l0 interfaceC3324l0Mo14537N1 = lookaheadDelegate.mo14537N1();
        return C42770s.m134851a(interfaceC3324l0Mo14537N1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), interfaceC3324l0Mo14537N1.getHeight());
    }

    /* renamed from: L */
    public final void m14060L(boolean z14) {
        this.approachMeasureRequired = z14;
    }

    /* renamed from: M */
    public final void m14061M(@NotNull InterfaceC3302e interfaceC3302e) {
        this.approachNode = interfaceC3302e;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3340s
    /* renamed from: N0 */
    public boolean mo8220N0() {
        return false;
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: S0 */
    public int mo6757S0(float f14) {
        return this.coordinator.mo6757S0(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: X0 */
    public float mo6758X0(long j14) {
        return this.coordinator.mo6758X0(j14);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getApproachMeasureRequired() {
        return this.approachMeasureRequired;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3327m0
    @NotNull
    /* renamed from: e1 */
    public InterfaceC3324l0 mo8221e1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
        return this.coordinator.mo8221e1(width, height, alignmentLines, placementBlock);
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

    @Override // p396l2.InterfaceC42755d
    /* renamed from: n */
    public long mo6760n(long j14) {
        return this.coordinator.mo6760n(j14);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: o */
    public float mo6761o(long j14) {
        return this.coordinator.mo6761o(j14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: q */
    public long mo6762q(float f14) {
        return this.coordinator.mo6762q(f14);
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final InterfaceC3302e getApproachNode() {
        return this.approachNode;
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return this.coordinator.getFontScale();
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final C3379e getCoordinator() {
        return this.coordinator;
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: w */
    public float mo6764w(int i14) {
        return this.coordinator.mo6764w(i14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: w1 */
    public float mo6765w1(float f14) {
        return this.coordinator.mo6765w1(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: x */
    public float mo6766x(float f14) {
        return this.coordinator.mo6766x(f14);
    }
}
