package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p461o1.C56809a;

/* compiled from: Layout.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b*\u00020\u0011H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\b*\u00020\tH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u0011*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0013J\u0017\u0010\u001b\u001a\u00020\u0011*\u00020\fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001c\u001a\u00020\u0016*\u00020\u0017H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\f*\u00020\bH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\f*\u00020\u0011H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001eJg\u0010-\u001a\u00020,2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\t2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"2\u0019\u0010)\u001a\u0015\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010%¢\u0006\u0002\b(2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(H\u0016¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u00118\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u00020\u00118\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b6\u00104R\u0014\u0010;\u001a\u0002088VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b9\u0010:\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, m122960d2 = {"Landroidx/compose/ui/layout/d;", "Landroidx/compose/ui/layout/g;", "Landroidx/compose/ui/layout/c;", "intrinsicMeasureScope", "Ll2/t;", "layoutDirection", "<init>", "(Landroidx/compose/ui/layout/c;Ll2/t;)V", "Ll2/h;", "", "S0", "(F)I", "Ll2/v;", "B1", "(J)I", "o", "(J)F", "", "x", "(F)F", "w", "(I)F", "Ld1/m;", "Ll2/k;", "n", "(J)J", "w1", "X0", "A", "B", "(F)J", "q", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/c1$a;", "placementBlock", "Landroidx/compose/ui/layout/l0;", "C1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "d", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "getDensity", "()F", "density", "t1", "fontScale", "", "N0", "()Z", "isLookingAhead", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.layout.d */
/* loaded from: classes.dex */
public final class C3299d implements InterfaceC3308g, InterfaceC3296c {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC42771t layoutDirection;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC3296c f18797e;

    public C3299d(@NotNull InterfaceC3296c interfaceC3296c, @NotNull EnumC42771t enumC42771t) {
        this.layoutDirection = enumC42771t;
        this.f18797e = interfaceC3296c;
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: A */
    public long mo6753A(long j14) {
        return this.f18797e.mo6753A(j14);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: B */
    public long mo6754B(float f14) {
        return this.f18797e.mo6754B(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: B1 */
    public int mo6755B1(long j14) {
        return this.f18797e.mo6755B1(j14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3327m0
    @NotNull
    /* renamed from: C1 */
    public InterfaceC3324l0 mo8219C1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, Function1<? super InterfaceC3310g1, Unit> rulers, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
        boolean z14 = false;
        int iM123969g = C41123b.m123969g(width, 0);
        int iM123969g2 = C41123b.m123969g(height, 0);
        if ((iM123969g & DefaultPolylineConfiguration.color) == 0 && ((-16777216) & iM123969g2) == 0) {
            z14 = true;
        }
        if (!z14) {
            C56809a.m177183b("Size(" + iM123969g + " x " + iM123969g2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new a(iM123969g, iM123969g2, alignmentLines, rulers);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3340s
    /* renamed from: N0 */
    public boolean mo8220N0() {
        return this.f18797e.mo8220N0();
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: S0 */
    public int mo6757S0(float f14) {
        return this.f18797e.mo6757S0(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: X0 */
    public float mo6758X0(long j14) {
        return this.f18797e.mo6758X0(j14);
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return this.f18797e.getDensity();
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3340s
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: n */
    public long mo6760n(long j14) {
        return this.f18797e.mo6760n(j14);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: o */
    public float mo6761o(long j14) {
        return this.f18797e.mo6761o(j14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: q */
    public long mo6762q(float f14) {
        return this.f18797e.mo6762q(f14);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return this.f18797e.getFontScale();
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: w */
    public float mo6764w(int i14) {
        return this.f18797e.mo6764w(i14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: w1 */
    public float mo6765w1(float f14) {
        return this.f18797e.mo6765w1(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: x */
    public float mo6766x(float f14) {
        return this.f18797e.mo6766x(f14);
    }

    /* compiled from: Layout.kt */
    @Metadata(m122959d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"androidx/compose/ui/layout/d$a", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", "getWidth", "()I", OTUXParamsKeys.OT_UX_WIDTH, "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.d$a */
    public static final class a implements InterfaceC3324l0 {

        /* renamed from: a */
        public final /* synthetic */ int f18798a;

        /* renamed from: b */
        public final /* synthetic */ int f18799b;

        /* renamed from: c */
        public final /* synthetic */ Map<AbstractC3290a, Integer> f18800c;

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC3310g1, Unit> f18801d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i14, int i15, Map<AbstractC3290a, Integer> map, Function1<? super InterfaceC3310g1, Unit> function1) {
            this.f18798a = i14;
            this.f18799b = i15;
            this.f18800c = map;
            this.f18801d = function1;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: getHeight, reason: from getter */
        public int getF18799b() {
            return this.f18799b;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: getWidth, reason: from getter */
        public int getF18798a() {
            return this.f18798a;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        @NotNull
        /* renamed from: v */
        public Map<AbstractC3290a, Integer> mo7684v() {
            return this.f18800c;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: w */
        public Function1<InterfaceC3310g1, Unit> mo7685w() {
            return this.f18801d;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
        /* renamed from: x */
        public void mo7686x() {
        }
    }
}
