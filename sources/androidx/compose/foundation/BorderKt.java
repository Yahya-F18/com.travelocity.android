package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3079g;
import androidx.compose.p019ui.draw.C3083k;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3211p1;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.SolidColor;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p165d1.C21055a;
import p165d1.C21056b;
import p165d1.C21061g;
import p165d1.C21065k;
import p226f1.AbstractC26245g;
import p226f1.C26248j;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;

/* compiled from: Border.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a0\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a.\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a>\u0010\u001d\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010'\u001a\u00020!2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001e\u0010+\u001a\u00020)*\u00020)2\u0006\u0010*\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/j;", "border", "Landroidx/compose/ui/graphics/f2;", "shape", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/j;Landroidx/compose/ui/graphics/f2;)Landroidx/compose/ui/Modifier;", "Ll2/h;", OTUXParamsKeys.OT_UX_WIDTH, "Landroidx/compose/ui/graphics/Color;", "color", "g", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/ui/graphics/f2;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/b0;", "brush", "i", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/b0;Landroidx/compose/ui/graphics/f2;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/draw/g;", "Landroidx/compose/ui/draw/k;", "l", "(Landroidx/compose/ui/draw/g;)Landroidx/compose/ui/draw/k;", "Ld1/g;", "topLeft", "Ld1/m;", "borderSize", "", "fillArea", "", "strokeWidthPx", "m", "(Landroidx/compose/ui/draw/g;Landroidx/compose/ui/graphics/b0;JJZF)Landroidx/compose/ui/draw/k;", "Landroidx/compose/ui/graphics/l1;", "targetPath", "Ld1/k;", "roundedRect", "strokeWidth", "k", "(Landroidx/compose/ui/graphics/l1;Ld1/k;FZ)Landroidx/compose/ui/graphics/l1;", "widthPx", "j", "(FLd1/k;)Ld1/k;", "Ld1/a;", "value", "n", "(JF)J", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class BorderKt {
    @NotNull
    /* renamed from: e */
    public static final Modifier m6643e(@NotNull Modifier modifier, @NotNull BorderStroke borderStroke, @NotNull InterfaceC3172f2 interfaceC3172f2) {
        return m6647i(modifier, borderStroke.getWidth(), borderStroke.getBrush(), interfaceC3172f2);
    }

    /* renamed from: f */
    public static /* synthetic */ Modifier m6644f(Modifier modifier, BorderStroke borderStroke, InterfaceC3172f2 interfaceC3172f2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC3172f2 = C3220s1.m13574a();
        }
        return m6643e(modifier, borderStroke, interfaceC3172f2);
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m6645g(@NotNull Modifier modifier, float f14, long j14, @NotNull InterfaceC3172f2 interfaceC3172f2) {
        return m6647i(modifier, f14, new SolidColor(j14, null), interfaceC3172f2);
    }

    /* renamed from: h */
    public static /* synthetic */ Modifier m6646h(Modifier modifier, float f14, long j14, InterfaceC3172f2 interfaceC3172f2, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            interfaceC3172f2 = C3220s1.m13574a();
        }
        return m6645g(modifier, f14, j14, interfaceC3172f2);
    }

    @NotNull
    /* renamed from: i */
    public static final Modifier m6647i(@NotNull Modifier modifier, float f14, @NotNull AbstractC3154b0 abstractC3154b0, @NotNull InterfaceC3172f2 interfaceC3172f2) {
        return modifier.then(new BorderModifierNodeElement(f14, abstractC3154b0, interfaceC3172f2, null));
    }

    /* renamed from: j */
    public static final C21065k m6648j(float f14, C21065k c21065k) {
        return new C21065k(f14, f14, c21065k.m61954j() - f14, c21065k.m61948d() - f14, m6652n(c21065k.getTopLeftCornerRadius(), f14), m6652n(c21065k.getTopRightCornerRadius(), f14), m6652n(c21065k.getBottomRightCornerRadius(), f14), m6652n(c21065k.getBottomLeftCornerRadius(), f14), null);
    }

    /* renamed from: k */
    public static final InterfaceC3195l1 m6649k(InterfaceC3195l1 interfaceC3195l1, C21065k c21065k, float f14, boolean z14) {
        interfaceC3195l1.reset();
        InterfaceC3195l1.m13487r(interfaceC3195l1, c21065k, null, 2, null);
        if (!z14) {
            InterfaceC3195l1 interfaceC3195l1M13537a = C3213q.m13537a();
            InterfaceC3195l1.m13487r(interfaceC3195l1M13537a, m6648j(f14, c21065k), null, 2, null);
            interfaceC3195l1.mo13480t(interfaceC3195l1, interfaceC3195l1M13537a, C3211p1.INSTANCE.m13526a());
        }
        return interfaceC3195l1;
    }

    /* renamed from: l */
    public static final C3083k m6650l(C3079g c3079g) {
        return c3079g.m12841r(new Function1<InterfaceC26241c, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawContentWithoutBorder$1
            /* renamed from: a */
            public final void m6653a(@NotNull InterfaceC26241c interfaceC26241c) {
                interfaceC26241c.mo77875z0();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
                m6653a(interfaceC26241c);
                return Unit.f159932a;
            }
        });
    }

    /* renamed from: m */
    public static final C3083k m6651m(C3079g c3079g, final AbstractC3154b0 abstractC3154b0, long j14, long j15, boolean z14, float f14) {
        final long jM61908c = z14 ? C21061g.INSTANCE.m61908c() : j14;
        final long jM12840d = z14 ? c3079g.m12840d() : j15;
        final AbstractC26245g stroke = z14 ? C26248j.f95199a : new Stroke(f14, 0.0f, 0, 0, null, 30, null);
        return c3079g.m12841r(new Function1<InterfaceC26241c, Unit>() { // from class: androidx.compose.foundation.BorderKt$drawRectBorder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: a */
            public final void m6654a(@NotNull InterfaceC26241c interfaceC26241c) {
                interfaceC26241c.mo77875z0();
                InterfaceC26244f.m77878K0(interfaceC26241c, abstractC3154b0, jM61908c, jM12840d, 0.0f, stroke, null, 0, 104, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26241c interfaceC26241c) {
                m6654a(interfaceC26241c);
                return Unit.f159932a;
            }
        });
    }

    /* renamed from: n */
    public static final long m6652n(long j14, float f14) {
        return C21056b.m61868a(Math.max(0.0f, C21055a.m61862f(j14) - f14), Math.max(0.0f, C21055a.m61863g(j14) - f14));
    }
}
