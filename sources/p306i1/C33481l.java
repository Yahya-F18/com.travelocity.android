package p306i1;

import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.vector.C3234a;
import androidx.compose.p019ui.graphics.vector.C3235b;
import androidx.compose.p019ui.graphics.vector.VectorPainter;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;
import p396l2.InterfaceC42755d;

/* compiled from: VectorPainter.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a&\u0010\n\u001a\u00020\t*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a*\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a$\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001aD\u0010\u001f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010%\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010)\u001a\u00020#*\u00020#2\u0006\u0010(\u001a\u00020'H\u0000¢\u0006\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, m122960d2 = {"Li1/b;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Landroidx/compose/ui/graphics/vector/VectorPainter;", "g", "(Li1/b;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/vector/VectorPainter;", "Ll2/d;", "Ll2/h;", "defaultWidth", "defaultHeight", "Ld1/m;", "e", "(Ll2/d;FF)J", "defaultSize", "", "viewportWidth", "viewportHeight", PhoneLaunchActivity.TAG, "(JFF)J", "Landroidx/compose/ui/graphics/Color;", "tintColor", "Landroidx/compose/ui/graphics/w;", "tintBlendMode", "Landroidx/compose/ui/graphics/j0;", "b", "(JI)Landroidx/compose/ui/graphics/j0;", "viewportSize", "", "name", "intrinsicColorFilter", "", "autoMirror", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/vector/VectorPainter;JJLjava/lang/String;Landroidx/compose/ui/graphics/j0;Z)Landroidx/compose/ui/graphics/vector/VectorPainter;", "density", "imageVector", "Landroidx/compose/ui/graphics/vector/a;", "root", "d", "(Ll2/d;Li1/b;Landroidx/compose/ui/graphics/vector/a;)Landroidx/compose/ui/graphics/vector/VectorPainter;", "Li1/i;", "currentGroup", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/graphics/vector/a;Li1/i;)Landroidx/compose/ui/graphics/vector/a;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i1.l */
/* loaded from: classes.dex */
public final class C33481l {
    @NotNull
    /* renamed from: a */
    public static final VectorPainter m99346a(@NotNull VectorPainter vectorPainter, long j14, long j15, @NotNull String str, C3186j0 c3186j0, boolean z14) {
        vectorPainter.m13641x(j14);
        vectorPainter.m13637t(z14);
        vectorPainter.m13638u(c3186j0);
        vectorPainter.m13642y(j15);
        vectorPainter.m13640w(str);
        return vectorPainter;
    }

    /* renamed from: b */
    public static final C3186j0 m99347b(long j14, int i14) {
        if (j14 != 16) {
            return C3186j0.INSTANCE.m13417b(j14, i14);
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final C3234a m99348c(@NotNull C3234a c3234a, @NotNull C33478i c33478i) {
        int iM99336u = c33478i.m99336u();
        for (int i14 = 0; i14 < iM99336u; i14++) {
            AbstractC33480k abstractC33480kM99328j = c33478i.m99328j(i14);
            if (abstractC33480kM99328j instanceof C33482m) {
                C3235b c3235b = new C3235b();
                C33482m c33482m = (C33482m) abstractC33480kM99328j;
                c3235b.m13675k(c33482m.m99357n());
                c3235b.m13676l(c33482m.getPathFillType());
                c3235b.m13674j(c33482m.getName());
                c3235b.m13672h(c33482m.getFill());
                c3235b.m13673i(c33482m.getFillAlpha());
                c3235b.m13677m(c33482m.getStroke());
                c3235b.m13678n(c33482m.getStrokeAlpha());
                c3235b.m13682r(c33482m.getStrokeLineWidth());
                c3235b.m13679o(c33482m.getStrokeLineCap());
                c3235b.m13680p(c33482m.getStrokeLineJoin());
                c3235b.m13681q(c33482m.getStrokeLineMiter());
                c3235b.m13685u(c33482m.getTrimPathStart());
                c3235b.m13683s(c33482m.getTrimPathEnd());
                c3235b.m13684t(c33482m.getTrimPathOffset());
                c3234a.m13650i(i14, c3235b);
            } else if (abstractC33480kM99328j instanceof C33478i) {
                C3234a c3234a2 = new C3234a();
                C33478i c33478i2 = (C33478i) abstractC33480kM99328j;
                c3234a2.m13659r(c33478i2.getName());
                c3234a2.m13662u(c33478i2.getRotation());
                c3234a2.m13663v(c33478i2.getScaleX());
                c3234a2.m13664w(c33478i2.getScaleY());
                c3234a2.m13665x(c33478i2.getTranslationX());
                c3234a2.m13666y(c33478i2.getTranslationY());
                c3234a2.m13660s(c33478i2.getPivotX());
                c3234a2.m13661t(c33478i2.getPivotY());
                c3234a2.m13658q(c33478i2.m99329k());
                m99348c(c3234a2, c33478i2);
                c3234a.m13650i(i14, c3234a2);
            }
        }
        return c3234a;
    }

    @NotNull
    /* renamed from: d */
    public static final VectorPainter m99349d(@NotNull InterfaceC42755d interfaceC42755d, @NotNull C33471b c33471b, @NotNull C3234a c3234a) {
        long jM99350e = m99350e(interfaceC42755d, c33471b.getDefaultWidth(), c33471b.getDefaultHeight());
        return m99346a(new VectorPainter(c3234a), jM99350e, m99351f(jM99350e, c33471b.getViewportWidth(), c33471b.getViewportHeight()), c33471b.getName(), m99347b(c33471b.getTintColor(), c33471b.getTintBlendMode()), c33471b.getAutoMirror());
    }

    /* renamed from: e */
    public static final long m99350e(InterfaceC42755d interfaceC42755d, float f14, float f15) {
        return C21068n.m61976a(interfaceC42755d.mo6765w1(f14), interfaceC42755d.mo6765w1(f15));
    }

    /* renamed from: f */
    public static final long m99351f(long j14, float f14, float f15) {
        if (Float.isNaN(f14)) {
            f14 = C21067m.m61968i(j14);
        }
        if (Float.isNaN(f15)) {
            f15 = C21067m.m61966g(j14);
        }
        return C21068n.m61976a(f14, f15);
    }

    @NotNull
    /* renamed from: g */
    public static final VectorPainter m99352g(@NotNull C33471b c33471b, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(1413834416, i14, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:171)");
        }
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
        float genId = c33471b.getGenId();
        float density = interfaceC42755d.getDensity();
        boolean zMo12286z = interfaceC3048a.mo12286z((Float.floatToRawIntBits(density) & 4294967295L) | (Float.floatToRawIntBits(genId) << 32));
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            C3234a c3234a = new C3234a();
            m99348c(c3234a, c33471b.getRoot());
            Unit unit = Unit.f159932a;
            objMo12199O = m99349d(interfaceC42755d, c33471b, c3234a);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        VectorPainter vectorPainter = (VectorPainter) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return vectorPainter;
    }
}
