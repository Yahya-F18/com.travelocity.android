package p501p1;

import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3299d;
import androidx.compose.p019ui.layout.C3346v;
import androidx.compose.p019ui.layout.InterfaceC3296c;
import androidx.compose.p019ui.layout.InterfaceC3308g;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42770s;

/* compiled from: LayoutModifierNode.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0006\u0011\u0017\u0010\u0016\u000f\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000f\u0010\rJ/\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0010\u0010\rJ/\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\rJ/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\u0014J/\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0014J/\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0016\u0010\u0014J/\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Lp1/r0;", "", "<init>", "()V", "Lp1/r0$a;", "measureBlock", "Landroidx/compose/ui/layout/c;", "intrinsicMeasureScope", "Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "h", "g", "(Lp1/r0$a;Landroidx/compose/ui/layout/c;Landroidx/compose/ui/layout/r;I)I", "w", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp1/r0$f;", "Landroidx/compose/ui/layout/s;", "(Lp1/r0$f;Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", PhoneLaunchActivity.TAG, "d", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p1.r0 */
/* loaded from: classes.dex */
public final class C59297r0 {

    /* renamed from: a */
    @NotNull
    public static final C59297r0 f235597a = new C59297r0();

    /* compiled from: LayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, m122960d2 = {"Lp1/r0$a;", "", "Landroidx/compose/ui/layout/g;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/g;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.r0$a */
    public interface a {
        @NotNull
        /* renamed from: a */
        InterfaceC3324l0 mo14039a(@NotNull InterfaceC3308g interfaceC3308g, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14);
    }

    /* compiled from: LayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010&\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, m122960d2 = {"Lp1/r0$b;", "Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/layout/r;", "measurable", "Lp1/r0$d;", "minMax", "Lp1/r0$e;", "widthHeight", "<init>", "(Landroidx/compose/ui/layout/r;Lp1/r0$d;Lp1/r0$e;)V", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/c1;", "Y0", "(J)Landroidx/compose/ui/layout/c1;", "", OTUXParamsKeys.OT_UX_HEIGHT, "R0", "(I)I", "W0", OTUXParamsKeys.OT_UX_WIDTH, "I0", "o0", "d", "Landroidx/compose/ui/layout/r;", "getMeasurable", "()Landroidx/compose/ui/layout/r;", "e", "Lp1/r0$d;", "getMinMax", "()Lp1/r0$d;", PhoneLaunchActivity.TAG, "Lp1/r0$e;", "getWidthHeight", "()Lp1/r0$e;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "parentData", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.r0$b */
    public static final class b implements InterfaceC3318j0 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC3338r measurable;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final d minMax;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final e widthHeight;

        public b(@NotNull InterfaceC3338r interfaceC3338r, @NotNull d dVar, @NotNull e eVar) {
            this.measurable = interfaceC3338r;
            this.minMax = dVar;
            this.widthHeight = eVar;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: I0 */
        public int mo14132I0(int width) {
            return this.measurable.mo14132I0(width);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: R0 */
        public int mo14133R0(int height) {
            return this.measurable.mo14133R0(height);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: W0 */
        public int mo14134W0(int height) {
            return this.measurable.mo14134W0(height);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3318j0
        @NotNull
        /* renamed from: Y0 */
        public AbstractC3298c1 mo14089Y0(long constraints) {
            if (this.widthHeight == e.Width) {
                return new c(this.minMax == d.Max ? this.measurable.mo14134W0(C42753b.m134726k(constraints)) : this.measurable.mo14133R0(C42753b.m134726k(constraints)), C42753b.m134722g(constraints) ? C42753b.m134726k(constraints) : 32767);
            }
            return new c(C42753b.m134723h(constraints) ? C42753b.m134727l(constraints) : 32767, this.minMax == d.Max ? this.measurable.mo14136o0(C42753b.m134727l(constraints)) : this.measurable.mo14132I0(C42753b.m134727l(constraints)));
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: a */
        public Object getParentData() {
            return this.measurable.getParentData();
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: o0 */
        public int mo14136o0(int width) {
            return this.measurable.mo14136o0(width);
        }
    }

    /* compiled from: LayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lp1/r0$d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.r0$d */
    public enum d {
        Min,
        Max
    }

    /* compiled from: LayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lp1/r0$e;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.r0$e */
    public enum e {
        Width,
        Height
    }

    /* compiled from: LayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bà\u0080\u0001\u0018\u00002\u00020\u0001J&\u0010\n\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m122960d2 = {"Lp1/r0$f;", "", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.r0$f */
    public interface f {
        @NotNull
        /* renamed from: measure-3p2s80s, reason: not valid java name */
        InterfaceC3324l0 mo280459measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14);
    }

    /* renamed from: a */
    public final int m185424a(@NotNull a measureBlock, @NotNull InterfaceC3296c intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int w14) {
        return measureBlock.mo14039a(new C3299d(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Max, e.Height), C42754c.m134740b(0, w14, 0, 0, 13, null)).getF18799b();
    }

    /* renamed from: b */
    public final int m185425b(@NotNull f measureBlock, @NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int w14) {
        return measureBlock.mo280459measure3p2s80s(new C3346v(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Max, e.Height), C42754c.m134740b(0, w14, 0, 0, 13, null)).getF18799b();
    }

    /* renamed from: c */
    public final int m185426c(@NotNull a measureBlock, @NotNull InterfaceC3296c intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int h14) {
        return measureBlock.mo14039a(new C3299d(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Max, e.Width), C42754c.m134740b(0, 0, 0, h14, 7, null)).getF18798a();
    }

    /* renamed from: d */
    public final int m185427d(@NotNull f measureBlock, @NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int h14) {
        return measureBlock.mo280459measure3p2s80s(new C3346v(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Max, e.Width), C42754c.m134740b(0, 0, 0, h14, 7, null)).getF18798a();
    }

    /* renamed from: e */
    public final int m185428e(@NotNull a measureBlock, @NotNull InterfaceC3296c intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int w14) {
        return measureBlock.mo14039a(new C3299d(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Min, e.Height), C42754c.m134740b(0, w14, 0, 0, 13, null)).getF18799b();
    }

    /* renamed from: f */
    public final int m185429f(@NotNull f measureBlock, @NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int w14) {
        return measureBlock.mo280459measure3p2s80s(new C3346v(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Min, e.Height), C42754c.m134740b(0, w14, 0, 0, 13, null)).getF18799b();
    }

    /* renamed from: g */
    public final int m185430g(@NotNull a measureBlock, @NotNull InterfaceC3296c intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int h14) {
        return measureBlock.mo14039a(new C3299d(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Min, e.Width), C42754c.m134740b(0, 0, 0, h14, 7, null)).getF18798a();
    }

    /* renamed from: h */
    public final int m185431h(@NotNull f measureBlock, @NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int h14) {
        return measureBlock.mo280459measure3p2s80s(new C3346v(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new b(intrinsicMeasurable, d.Min, e.Width), C42754c.m134740b(0, 0, 0, h14, 7, null)).getF18798a();
    }

    /* compiled from: LayoutModifierNode.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0019\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f¢\u0006\u0002\b\u0012H\u0014ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"Lp1/r0$c;", "Landroidx/compose/ui/layout/c1;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(II)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "Z0", "(Landroidx/compose/ui/layout/a;)I", "Ll2/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "z1", "(JFLkotlin/jvm/functions/Function1;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p1.r0$c */
    public static final class c extends AbstractC3298c1 {
        public c(int i14, int i15) {
            m13988D1(C42770s.m134851a(i14, i15));
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3330n0
        /* renamed from: Z0 */
        public int mo14137Z0(@NotNull AbstractC3290a alignmentLine) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.compose.p019ui.layout.AbstractC3298c1
        /* renamed from: z1 */
        public void mo13999z1(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock) {
        }
    }
}
