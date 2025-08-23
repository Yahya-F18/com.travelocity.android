package p306i1;

import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p306i1.AbstractC33474e;

/* compiled from: PathParser.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a_\u0010\r\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0013\u001a_\u0010\f\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\u001a\"\u001a\u0010\u001f\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"", "Li1/e;", "Landroidx/compose/ui/graphics/l1;", "target", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Landroidx/compose/ui/graphics/l1;)Landroidx/compose/ui/graphics/l1;", "p", "", "x0", "y0", "x1", "y1", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "theta", "", "isMoreThanHalf", "isPositiveArc", "", "(Landroidx/compose/ui/graphics/l1;DDDDDDDZZ)V", "cx", "cy", "e1x", "e1y", "start", "sweep", "(Landroidx/compose/ui/graphics/l1;DDDDDDDDD)V", "", "[F", "getEmptyArray", "()[F", "EmptyArray", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i1.h */
/* loaded from: classes.dex */
public final class C33477h {

    /* renamed from: a */
    @NotNull
    public static final float[] f126439a = new float[0];

    /* renamed from: a */
    public static final void m99324a(InterfaceC3195l1 interfaceC3195l1, double d14, double d15, double d16, double d17, double d18, double d19, double d24, double d25, double d26) {
        double d27 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d26 * d27) / 3.141592653589793d));
        double dCos = Math.cos(d24);
        double dSin = Math.sin(d24);
        double dCos2 = Math.cos(d25);
        double dSin2 = Math.sin(d25);
        double d28 = -d16;
        double d29 = d28 * dCos;
        double d34 = d17 * dSin;
        double d35 = (d29 * dSin2) - (d34 * dCos2);
        double d36 = d28 * dSin;
        double d37 = d17 * dCos;
        double d38 = (dSin2 * d36) + (dCos2 * d37);
        double d39 = d26 / iCeil;
        double d44 = d38;
        double d45 = d35;
        int i14 = 0;
        double d46 = d18;
        double d47 = d19;
        double d48 = d25;
        while (i14 < iCeil) {
            double d49 = d48 + d39;
            double dSin3 = Math.sin(d49);
            double dCos3 = Math.cos(d49);
            int i15 = i14;
            double d54 = (d14 + ((d16 * dCos) * dCos3)) - (d34 * dSin3);
            double d55 = d27;
            double d56 = d15 + (d16 * dSin * dCos3) + (d37 * dSin3);
            double d57 = (d29 * dSin3) - (d34 * dCos3);
            double d58 = (dSin3 * d36) + (dCos3 * d37);
            double d59 = d49 - d48;
            int i16 = iCeil;
            double dTan = Math.tan(d59 / 2);
            double dSin4 = (Math.sin(d59) * (Math.sqrt(d55 + ((3.0d * dTan) * dTan)) - 1)) / 3;
            interfaceC3195l1.mo13466c((float) (d46 + (d45 * dSin4)), (float) (d47 + (d44 * dSin4)), (float) (d54 - (dSin4 * d57)), (float) (d56 - (dSin4 * d58)), (float) d54, (float) d56);
            dSin = dSin;
            d39 = d39;
            d46 = d54;
            d47 = d56;
            i14 = i15 + 1;
            d48 = d49;
            d44 = d58;
            iCeil = i16;
            d45 = d57;
            dCos = dCos;
            d27 = d55;
        }
    }

    /* renamed from: b */
    public static final void m99325b(InterfaceC3195l1 interfaceC3195l1, double d14, double d15, double d16, double d17, double d18, double d19, double d24, boolean z14, boolean z15) {
        double d25;
        double d26;
        double d27 = (d24 / 180) * 3.141592653589793d;
        double dCos = Math.cos(d27);
        double dSin = Math.sin(d27);
        double d28 = ((d14 * dCos) + (d15 * dSin)) / d18;
        double d29 = (((-d14) * dSin) + (d15 * dCos)) / d19;
        double d34 = ((d16 * dCos) + (d17 * dSin)) / d18;
        double d35 = (((-d16) * dSin) + (d17 * dCos)) / d19;
        double d36 = d28 - d34;
        double d37 = d29 - d35;
        double d38 = 2;
        double d39 = (d28 + d34) / d38;
        double d44 = (d29 + d35) / d38;
        double d45 = (d36 * d36) + (d37 * d37);
        if (d45 == MapConstants.DEFAULT_COORDINATE) {
            return;
        }
        double d46 = (1.0d / d45) - 0.25d;
        if (d46 < MapConstants.DEFAULT_COORDINATE) {
            double dSqrt = (float) (Math.sqrt(d45) / 1.99999d);
            m99325b(interfaceC3195l1, d14, d15, d16, d17, d18 * dSqrt, d19 * dSqrt, d24, z14, z15);
            return;
        }
        double dSqrt2 = Math.sqrt(d46);
        double d47 = d36 * dSqrt2;
        double d48 = dSqrt2 * d37;
        if (z14 == z15) {
            d25 = d39 - d48;
            d26 = d44 + d47;
        } else {
            d25 = d39 + d48;
            d26 = d44 - d47;
        }
        double dAtan2 = Math.atan2(d29 - d26, d28 - d25);
        double dAtan22 = Math.atan2(d35 - d26, d34 - d25) - dAtan2;
        if (z15 != (dAtan22 >= MapConstants.DEFAULT_COORDINATE)) {
            dAtan22 = dAtan22 > MapConstants.DEFAULT_COORDINATE ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d49 = d25 * d18;
        double d54 = d26 * d19;
        m99324a(interfaceC3195l1, (d49 * dCos) - (d54 * dSin), (d49 * dSin) + (d54 * dCos), d18, d19, d14, d15, d27, dAtan2, dAtan22);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC3195l1 m99326c(@NotNull List<? extends AbstractC33474e> list, @NotNull InterfaceC3195l1 interfaceC3195l1) {
        int i14;
        float f14;
        int i15;
        AbstractC33474e abstractC33474e;
        float f15;
        float f16;
        float x14;
        float x24;
        float y24;
        float dy22;
        float f17;
        float f18;
        float dx12;
        float dy12;
        float dy23;
        List<? extends AbstractC33474e> list2 = list;
        InterfaceC3195l1 interfaceC3195l12 = interfaceC3195l1;
        int iMo13473k = interfaceC3195l12.mo13473k();
        interfaceC3195l12.rewind();
        interfaceC3195l12.mo13477p(iMo13473k);
        AbstractC33474e abstractC33474e2 = list2.isEmpty() ? AbstractC33474e.b.f126386c : list2.get(0);
        int size = list2.size();
        float f19 = 0.0f;
        int i16 = 0;
        float arcStartX = 0.0f;
        float arcStartY = 0.0f;
        float x15 = 0.0f;
        float y14 = 0.0f;
        float f24 = 0.0f;
        float f25 = 0.0f;
        while (i16 < size) {
            AbstractC33474e abstractC33474e3 = list2.get(i16);
            if (abstractC33474e3 instanceof AbstractC33474e.b) {
                interfaceC3195l12.close();
                i14 = size;
                f14 = f19;
                i15 = i16;
                abstractC33474e = abstractC33474e3;
                arcStartX = f24;
                x15 = arcStartX;
                arcStartY = f25;
            } else {
                if (abstractC33474e3 instanceof AbstractC33474e.RelativeMoveTo) {
                    AbstractC33474e.RelativeMoveTo relativeMoveTo = (AbstractC33474e.RelativeMoveTo) abstractC33474e3;
                    x15 += relativeMoveTo.getDx();
                    y14 += relativeMoveTo.getDy();
                    interfaceC3195l12.mo13467d(relativeMoveTo.getDx(), relativeMoveTo.getDy());
                    i14 = size;
                    f14 = f19;
                    i15 = i16;
                    f24 = x15;
                    f25 = y14;
                } else {
                    if (abstractC33474e3 instanceof AbstractC33474e.MoveTo) {
                        AbstractC33474e.MoveTo moveTo = (AbstractC33474e.MoveTo) abstractC33474e3;
                        float x16 = moveTo.getX();
                        float y15 = moveTo.getY();
                        interfaceC3195l12.mo13464a(moveTo.getX(), moveTo.getY());
                        x15 = x16;
                        f24 = x15;
                        y14 = y15;
                        f25 = y14;
                    } else {
                        if (abstractC33474e3 instanceof AbstractC33474e.RelativeLineTo) {
                            AbstractC33474e.RelativeLineTo relativeLineTo = (AbstractC33474e.RelativeLineTo) abstractC33474e3;
                            interfaceC3195l12.mo13481u(relativeLineTo.getDx(), relativeLineTo.getDy());
                            x15 += relativeLineTo.getDx();
                            dy22 = relativeLineTo.getDy();
                        } else {
                            if (abstractC33474e3 instanceof AbstractC33474e.LineTo) {
                                AbstractC33474e.LineTo lineTo = (AbstractC33474e.LineTo) abstractC33474e3;
                                interfaceC3195l12.mo13465b(lineTo.getX(), lineTo.getY());
                                x24 = lineTo.getX();
                                y24 = lineTo.getY();
                            } else if (abstractC33474e3 instanceof AbstractC33474e.RelativeHorizontalTo) {
                                AbstractC33474e.RelativeHorizontalTo relativeHorizontalTo = (AbstractC33474e.RelativeHorizontalTo) abstractC33474e3;
                                interfaceC3195l12.mo13481u(relativeHorizontalTo.getDx(), f19);
                                x15 += relativeHorizontalTo.getDx();
                            } else if (abstractC33474e3 instanceof AbstractC33474e.HorizontalTo) {
                                AbstractC33474e.HorizontalTo horizontalTo = (AbstractC33474e.HorizontalTo) abstractC33474e3;
                                interfaceC3195l12.mo13465b(horizontalTo.getX(), y14);
                                x15 = horizontalTo.getX();
                            } else if (abstractC33474e3 instanceof AbstractC33474e.RelativeVerticalTo) {
                                AbstractC33474e.RelativeVerticalTo relativeVerticalTo = (AbstractC33474e.RelativeVerticalTo) abstractC33474e3;
                                interfaceC3195l12.mo13481u(f19, relativeVerticalTo.getDy());
                                dy22 = relativeVerticalTo.getDy();
                            } else if (abstractC33474e3 instanceof AbstractC33474e.VerticalTo) {
                                AbstractC33474e.VerticalTo verticalTo = (AbstractC33474e.VerticalTo) abstractC33474e3;
                                interfaceC3195l12.mo13465b(x15, verticalTo.getY());
                                y14 = verticalTo.getY();
                            } else {
                                if (abstractC33474e3 instanceof AbstractC33474e.RelativeCurveTo) {
                                    AbstractC33474e.RelativeCurveTo relativeCurveTo = (AbstractC33474e.RelativeCurveTo) abstractC33474e3;
                                    interfaceC3195l12.mo13468e(relativeCurveTo.getDx1(), relativeCurveTo.getDy1(), relativeCurveTo.getDx2(), relativeCurveTo.getDy2(), relativeCurveTo.getDx3(), relativeCurveTo.getDy3());
                                    dx12 = relativeCurveTo.getDx2() + x15;
                                    dy12 = relativeCurveTo.getDy2() + y14;
                                    x15 += relativeCurveTo.getDx3();
                                    dy23 = relativeCurveTo.getDy3();
                                } else {
                                    if (abstractC33474e3 instanceof AbstractC33474e.CurveTo) {
                                        AbstractC33474e.CurveTo curveTo = (AbstractC33474e.CurveTo) abstractC33474e3;
                                        interfaceC3195l1.mo13466c(curveTo.getX1(), curveTo.getY1(), curveTo.getX2(), curveTo.getY2(), curveTo.getX3(), curveTo.getY3());
                                        float x25 = curveTo.getX2();
                                        float y25 = curveTo.getY2();
                                        float x34 = curveTo.getX3();
                                        float y34 = curveTo.getY3();
                                        x15 = x34;
                                        y14 = y34;
                                        i14 = size;
                                        f14 = f19;
                                        i15 = i16;
                                        abstractC33474e = abstractC33474e3;
                                        arcStartX = x25;
                                        arcStartY = y25;
                                    } else if (abstractC33474e3 instanceof AbstractC33474e.RelativeReflectiveCurveTo) {
                                        if (abstractC33474e2.getIsCurve()) {
                                            float f26 = x15 - arcStartX;
                                            f18 = y14 - arcStartY;
                                            f17 = f26;
                                        } else {
                                            f17 = f19;
                                            f18 = f17;
                                        }
                                        AbstractC33474e.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (AbstractC33474e.RelativeReflectiveCurveTo) abstractC33474e3;
                                        interfaceC3195l1.mo13468e(f17, f18, relativeReflectiveCurveTo.getDx1(), relativeReflectiveCurveTo.getDy1(), relativeReflectiveCurveTo.getDx2(), relativeReflectiveCurveTo.getDy2());
                                        dx12 = relativeReflectiveCurveTo.getDx1() + x15;
                                        dy12 = relativeReflectiveCurveTo.getDy1() + y14;
                                        x15 += relativeReflectiveCurveTo.getDx2();
                                        dy23 = relativeReflectiveCurveTo.getDy2();
                                    } else {
                                        if (abstractC33474e3 instanceof AbstractC33474e.ReflectiveCurveTo) {
                                            if (abstractC33474e2.getIsCurve()) {
                                                float f27 = 2;
                                                x15 = (x15 * f27) - arcStartX;
                                                y14 = (f27 * y14) - arcStartY;
                                            }
                                            AbstractC33474e.ReflectiveCurveTo reflectiveCurveTo = (AbstractC33474e.ReflectiveCurveTo) abstractC33474e3;
                                            interfaceC3195l1.mo13466c(x15, y14, reflectiveCurveTo.getX1(), reflectiveCurveTo.getY1(), reflectiveCurveTo.getX2(), reflectiveCurveTo.getY2());
                                            x14 = reflectiveCurveTo.getX1();
                                            float y16 = reflectiveCurveTo.getY1();
                                            float x26 = reflectiveCurveTo.getX2();
                                            float y26 = reflectiveCurveTo.getY2();
                                            x15 = x26;
                                            y14 = y26;
                                            i14 = size;
                                            f14 = f19;
                                            i15 = i16;
                                            abstractC33474e = abstractC33474e3;
                                            arcStartY = y16;
                                        } else if (abstractC33474e3 instanceof AbstractC33474e.RelativeQuadTo) {
                                            AbstractC33474e.RelativeQuadTo relativeQuadTo = (AbstractC33474e.RelativeQuadTo) abstractC33474e3;
                                            interfaceC3195l1.mo13471i(relativeQuadTo.getDx1(), relativeQuadTo.getDy1(), relativeQuadTo.getDx2(), relativeQuadTo.getDy2());
                                            arcStartX = relativeQuadTo.getDx1() + x15;
                                            arcStartY = relativeQuadTo.getDy1() + y14;
                                            x15 += relativeQuadTo.getDx2();
                                            dy22 = relativeQuadTo.getDy2();
                                        } else if (abstractC33474e3 instanceof AbstractC33474e.QuadTo) {
                                            AbstractC33474e.QuadTo quadTo = (AbstractC33474e.QuadTo) abstractC33474e3;
                                            interfaceC3195l1.mo13478q(quadTo.getX1(), quadTo.getY1(), quadTo.getX2(), quadTo.getY2());
                                            arcStartX = quadTo.getX1();
                                            arcStartY = quadTo.getY1();
                                            x24 = quadTo.getX2();
                                            y24 = quadTo.getY2();
                                        } else if (abstractC33474e3 instanceof AbstractC33474e.RelativeReflectiveQuadTo) {
                                            if (abstractC33474e2.getIsQuad()) {
                                                f15 = x15 - arcStartX;
                                                f16 = y14 - arcStartY;
                                            } else {
                                                f15 = f19;
                                                f16 = f15;
                                            }
                                            AbstractC33474e.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (AbstractC33474e.RelativeReflectiveQuadTo) abstractC33474e3;
                                            interfaceC3195l1.mo13471i(f15, f16, relativeReflectiveQuadTo.getDx(), relativeReflectiveQuadTo.getDy());
                                            x14 = f15 + x15;
                                            float f28 = f16 + y14;
                                            x15 += relativeReflectiveQuadTo.getDx();
                                            y14 += relativeReflectiveQuadTo.getDy();
                                            arcStartY = f28;
                                            i14 = size;
                                            f14 = f19;
                                            i15 = i16;
                                            abstractC33474e = abstractC33474e3;
                                        } else if (abstractC33474e3 instanceof AbstractC33474e.ReflectiveQuadTo) {
                                            if (abstractC33474e2.getIsQuad()) {
                                                float f29 = 2;
                                                x15 = (x15 * f29) - arcStartX;
                                                y14 = (f29 * y14) - arcStartY;
                                            }
                                            AbstractC33474e.ReflectiveQuadTo reflectiveQuadTo = (AbstractC33474e.ReflectiveQuadTo) abstractC33474e3;
                                            interfaceC3195l1.mo13478q(x15, y14, reflectiveQuadTo.getX(), reflectiveQuadTo.getY());
                                            float f34 = x15;
                                            x15 = reflectiveQuadTo.getX();
                                            arcStartX = f34;
                                            i14 = size;
                                            f14 = f19;
                                            i15 = i16;
                                            arcStartY = y14;
                                            abstractC33474e = abstractC33474e3;
                                            y14 = reflectiveQuadTo.getY();
                                        } else if (abstractC33474e3 instanceof AbstractC33474e.RelativeArcTo) {
                                            AbstractC33474e.RelativeArcTo relativeArcTo = (AbstractC33474e.RelativeArcTo) abstractC33474e3;
                                            float arcStartDx = relativeArcTo.getArcStartDx() + x15;
                                            float arcStartDy = relativeArcTo.getArcStartDy() + y14;
                                            f14 = f19;
                                            abstractC33474e = abstractC33474e3;
                                            i14 = size;
                                            i15 = i16;
                                            m99325b(interfaceC3195l1, x15, y14, arcStartDx, arcStartDy, relativeArcTo.getHorizontalEllipseRadius(), relativeArcTo.getVerticalEllipseRadius(), relativeArcTo.getTheta(), relativeArcTo.getIsMoreThanHalf(), relativeArcTo.getIsPositiveArc());
                                            arcStartX = arcStartDx;
                                            x15 = arcStartX;
                                            arcStartY = arcStartDy;
                                        } else {
                                            i14 = size;
                                            f14 = f19;
                                            i15 = i16;
                                            abstractC33474e = abstractC33474e3;
                                            if (abstractC33474e instanceof AbstractC33474e.ArcTo) {
                                                AbstractC33474e.ArcTo arcTo = (AbstractC33474e.ArcTo) abstractC33474e;
                                                m99325b(interfaceC3195l1, x15, y14, arcTo.getArcStartX(), arcTo.getArcStartY(), arcTo.getHorizontalEllipseRadius(), arcTo.getVerticalEllipseRadius(), arcTo.getTheta(), arcTo.getIsMoreThanHalf(), arcTo.getIsPositiveArc());
                                                arcStartX = arcTo.getArcStartX();
                                                x15 = arcStartX;
                                                arcStartY = arcTo.getArcStartY();
                                            }
                                        }
                                        arcStartX = x14;
                                    }
                                    i16 = i15 + 1;
                                    interfaceC3195l12 = interfaceC3195l1;
                                    abstractC33474e2 = abstractC33474e;
                                    size = i14;
                                    f19 = f14;
                                    list2 = list;
                                }
                                y14 += dy23;
                                arcStartX = dx12;
                                arcStartY = dy12;
                            }
                            y14 = y24;
                            x15 = x24;
                        }
                        y14 += dy22;
                    }
                    i14 = size;
                    f14 = f19;
                    i15 = i16;
                }
                abstractC33474e = abstractC33474e3;
                i16 = i15 + 1;
                interfaceC3195l12 = interfaceC3195l1;
                abstractC33474e2 = abstractC33474e;
                size = i14;
                f19 = f14;
                list2 = list;
            }
            y14 = arcStartY;
            i16 = i15 + 1;
            interfaceC3195l12 = interfaceC3195l1;
            abstractC33474e2 = abstractC33474e;
            size = i14;
            f19 = f14;
            list2 = list;
        }
        return interfaceC3195l1;
    }
}
