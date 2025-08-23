package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.graphics.InterfaceC3247z0;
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

/* compiled from: LayoutModifier.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001:\u0004\u0011\u0010\u000f\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rJ-\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\rJ-\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\r¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/layout/o0;", "", "<init>", "()V", "Landroidx/compose/ui/layout/LayoutModifier;", "modifier", "Landroidx/compose/ui/layout/s;", "intrinsicMeasureScope", "Landroidx/compose/ui/layout/r;", "intrinsicMeasurable", "", "h", "d", "(Landroidx/compose/ui/layout/LayoutModifier;Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", "w", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.o0 */
/* loaded from: classes.dex */
public final class C3333o0 {

    /* renamed from: a */
    @NotNull
    public static final C3333o0 f18884a = new C3333o0();

    /* compiled from: LayoutModifier.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010&\u001a\u0004\u0018\u00010#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, m122960d2 = {"Landroidx/compose/ui/layout/o0$a;", "Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/layout/r;", "measurable", "Landroidx/compose/ui/layout/o0$c;", "minMax", "Landroidx/compose/ui/layout/o0$d;", "widthHeight", "<init>", "(Landroidx/compose/ui/layout/r;Landroidx/compose/ui/layout/o0$c;Landroidx/compose/ui/layout/o0$d;)V", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/c1;", "Y0", "(J)Landroidx/compose/ui/layout/c1;", "", OTUXParamsKeys.OT_UX_HEIGHT, "R0", "(I)I", "W0", OTUXParamsKeys.OT_UX_WIDTH, "I0", "o0", "d", "Landroidx/compose/ui/layout/r;", "getMeasurable", "()Landroidx/compose/ui/layout/r;", "e", "Landroidx/compose/ui/layout/o0$c;", "getMinMax", "()Landroidx/compose/ui/layout/o0$c;", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/layout/o0$d;", "getWidthHeight", "()Landroidx/compose/ui/layout/o0$d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "parentData", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.o0$a */
    public static final class a implements InterfaceC3318j0 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC3338r measurable;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final c minMax;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final d widthHeight;

        public a(@NotNull InterfaceC3338r interfaceC3338r, @NotNull c cVar, @NotNull d dVar) {
            this.measurable = interfaceC3338r;
            this.minMax = cVar;
            this.widthHeight = dVar;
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
            if (this.widthHeight == d.Width) {
                return new b(this.minMax == c.Max ? this.measurable.mo14134W0(C42753b.m134726k(constraints)) : this.measurable.mo14133R0(C42753b.m134726k(constraints)), C42753b.m134722g(constraints) ? C42753b.m134726k(constraints) : 32767);
            }
            return new b(C42753b.m134723h(constraints) ? C42753b.m134727l(constraints) : 32767, this.minMax == c.Max ? this.measurable.mo14136o0(C42753b.m134727l(constraints)) : this.measurable.mo14132I0(C42753b.m134727l(constraints)));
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

    /* compiled from: LayoutModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/layout/o0$c;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.o0$c */
    public enum c {
        Min,
        Max
    }

    /* compiled from: LayoutModifier.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Landroidx/compose/ui/layout/o0$d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.o0$d */
    public enum d {
        Width,
        Height
    }

    /* renamed from: a */
    public final int m14140a(@NotNull LayoutModifier modifier, @NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int w14) {
        return modifier.mo279705measure3p2s80s(new C3346v(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Max, d.Height), C42754c.m134740b(0, w14, 0, 0, 13, null)).getF18908b();
    }

    /* renamed from: b */
    public final int m14141b(@NotNull LayoutModifier modifier, @NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int h14) {
        return modifier.mo279705measure3p2s80s(new C3346v(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Max, d.Width), C42754c.m134740b(0, 0, 0, h14, 7, null)).getF18907a();
    }

    /* renamed from: c */
    public final int m14142c(@NotNull LayoutModifier modifier, @NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int w14) {
        return modifier.mo279705measure3p2s80s(new C3346v(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Min, d.Height), C42754c.m134740b(0, w14, 0, 0, 13, null)).getF18908b();
    }

    /* renamed from: d */
    public final int m14143d(@NotNull LayoutModifier modifier, @NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r intrinsicMeasurable, int h14) {
        return modifier.mo279705measure3p2s80s(new C3346v(intrinsicMeasureScope, intrinsicMeasureScope.getLayoutDirection()), new a(intrinsicMeasurable, c.Min, d.Width), C42754c.m134740b(0, 0, 0, h14, 7, null)).getF18907a();
    }

    /* compiled from: LayoutModifier.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0019\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f¢\u0006\u0002\b\u0012H\u0014ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/layout/o0$b;", "Landroidx/compose/ui/layout/c1;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(II)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "Z0", "(Landroidx/compose/ui/layout/a;)I", "Ll2/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "", "Lkotlin/ExtensionFunctionType;", "layerBlock", "z1", "(JFLkotlin/jvm/functions/Function1;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.o0$b */
    public static final class b extends AbstractC3298c1 {
        public b(int i14, int i15) {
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
