package androidx.compose.p019ui.graphics;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p196e1.AbstractC23811c;
import p196e1.C23815g;
import p196e1.C23832x;
import p196e1.InterfaceC23818j;
import p196e1.TransferParameters;
import p196e1.WhitePoint;

/* compiled from: AndroidColorSpace.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/graphics/s0;", "", "<init>", "()V", "Le1/c;", "Landroid/graphics/ColorSpace;", "e", "(Le1/c;)Landroid/graphics/ColorSpace;", "h", "(Landroid/graphics/ColorSpace;)Le1/c;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.s0 */
/* loaded from: classes.dex */
public final class C3219s0 {

    /* renamed from: a */
    @NotNull
    public static final C3219s0 f18221a = new C3219s0();

    @JvmStatic
    @NotNull
    /* renamed from: e */
    public static final ColorSpace m13568e(@NotNull AbstractC23811c abstractC23811c) {
        C23815g c23815g = C23815g.f83478a;
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m70011w())) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m69993e())) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m69994f())) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m69995g())) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m69996h())) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m69997i())) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m69998j())) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m69999k())) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m70001m())) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m70002n())) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m70003o())) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m70004p())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m70005q())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m70006r())) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m70009u())) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (Intrinsics.m123810e(abstractC23811c, c23815g.m70010v())) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(abstractC23811c instanceof C23832x)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        C23832x c23832x = (C23832x) abstractC23811c;
        float[] fArrM70087c = c23832x.getWhitePoint().m70087c();
        TransferParameters transferParameters = c23832x.getTransferParameters();
        ColorSpace.Rgb.TransferParameters transferParameters2 = transferParameters != null ? new ColorSpace.Rgb.TransferParameters(transferParameters.getA(), transferParameters.getB(), transferParameters.getC(), transferParameters.getD(), transferParameters.getE(), transferParameters.getF(), transferParameters.getGamma()) : null;
        if (transferParameters2 != null) {
            return new ColorSpace.Rgb(abstractC23811c.getName(), c23832x.getPrimaries(), fArrM70087c, transferParameters2);
        }
        String name = abstractC23811c.getName();
        float[] primaries = c23832x.getPrimaries();
        final Function1<Double, Double> function1M70057L = c23832x.m70057L();
        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.o0
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d14) {
                return C3219s0.m13569f(function1M70057L, d14);
            }
        };
        final Function1<Double, Double> function1M70053H = c23832x.m70053H();
        return new ColorSpace.Rgb(name, primaries, fArrM70087c, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.p0
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d14) {
                return C3219s0.m13570g(function1M70053H, d14);
            }
        }, abstractC23811c.mo69948f(0), abstractC23811c.mo69947e(0));
    }

    /* renamed from: f */
    public static final double m13569f(Function1 function1, double d14) {
        return ((Number) function1.invoke(Double.valueOf(d14))).doubleValue();
    }

    /* renamed from: g */
    public static final double m13570g(Function1 function1, double d14) {
        return ((Number) function1.invoke(Double.valueOf(d14))).doubleValue();
    }

    @JvmStatic
    @NotNull
    /* renamed from: h */
    public static final AbstractC23811c m13571h(@NotNull final ColorSpace colorSpace) {
        int id4 = colorSpace.getId();
        if (id4 == ColorSpace.Named.SRGB.ordinal()) {
            return C23815g.f83478a.m70011w();
        }
        if (id4 == ColorSpace.Named.ACES.ordinal()) {
            return C23815g.f83478a.m69993e();
        }
        if (id4 == ColorSpace.Named.ACESCG.ordinal()) {
            return C23815g.f83478a.m69994f();
        }
        if (id4 == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return C23815g.f83478a.m69995g();
        }
        if (id4 == ColorSpace.Named.BT2020.ordinal()) {
            return C23815g.f83478a.m69996h();
        }
        if (id4 == ColorSpace.Named.BT709.ordinal()) {
            return C23815g.f83478a.m69997i();
        }
        if (id4 == ColorSpace.Named.CIE_LAB.ordinal()) {
            return C23815g.f83478a.m69998j();
        }
        if (id4 == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return C23815g.f83478a.m69999k();
        }
        if (id4 == ColorSpace.Named.DCI_P3.ordinal()) {
            return C23815g.f83478a.m70001m();
        }
        if (id4 == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return C23815g.f83478a.m70002n();
        }
        if (id4 == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return C23815g.f83478a.m70003o();
        }
        if (id4 == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return C23815g.f83478a.m70004p();
        }
        if (id4 == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return C23815g.f83478a.m70005q();
        }
        if (id4 == ColorSpace.Named.NTSC_1953.ordinal()) {
            return C23815g.f83478a.m70006r();
        }
        if (id4 == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return C23815g.f83478a.m70009u();
        }
        if (id4 == ColorSpace.Named.SMPTE_C.ordinal()) {
            return C23815g.f83478a.m70010v();
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return C23815g.f83478a.m70011w();
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        return new C23832x(rgb.getName(), rgb.getPrimaries(), rgb.getWhitePoint().length == 3 ? new WhitePoint(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1], rgb.getWhitePoint()[2]) : new WhitePoint(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]), rgb.getTransform(), new InterfaceC23818j() { // from class: androidx.compose.ui.graphics.q0
            @Override // p196e1.InterfaceC23818j
            /* renamed from: a */
            public final double mo13542a(double d14) {
                return C3219s0.m13572i(colorSpace, d14);
            }
        }, new InterfaceC23818j() { // from class: androidx.compose.ui.graphics.r0
            @Override // p196e1.InterfaceC23818j
            /* renamed from: a */
            public final double mo13542a(double d14) {
                return C3219s0.m13573j(colorSpace, d14);
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), transferParameters != null ? new TransferParameters(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null, rgb.getId());
    }

    /* renamed from: i */
    public static final double m13572i(ColorSpace colorSpace, double d14) {
        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d14);
    }

    /* renamed from: j */
    public static final double m13573j(ColorSpace colorSpace, double d14) {
        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d14);
    }
}
