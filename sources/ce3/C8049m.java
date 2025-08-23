package ce3;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.lodging.C18500R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Arrays;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C76927m0;
import kotlin.C76956u0;
import kotlin.C76959v0;
import kotlin.C76962w0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ob3.C57259a;
import p396l2.C42759h;
import p396l2.C42769r;
import p607t1.C71327f;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: EGDSTeamDayTemplateLoadingBar.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\r\u001a\u00020\n8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "semanticsTestTag", "", "d", "(Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ll2/r;", "size", "Landroidx/compose/ui/graphics/b0;", "j", "(JLandroidx/compose/runtime/a;I)Landroidx/compose/ui/graphics/b0;", "", "i", "(Landroidx/compose/runtime/a;I)F", "startX", "lodging_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ce3.m */
/* loaded from: classes8.dex */
public final class C8049m {
    /* renamed from: d */
    public static final void m33113d(String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final String str2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1166938184);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            str2 = str;
        } else if ((i14 & 6) == 0) {
            str2 = str;
            i16 = (interfaceC3048aMo12172C.mo12268t(str2) ? 4 : 2) | i14;
        } else {
            str2 = str;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                str2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1166938184, i16, -1, "com.expediagroup.egds.components.lodging.composables.EGDSTeamDayTemplateLoadingBar (EGDSTeamDayTemplateLoadingBar.kt:41)");
            }
            interfaceC3048aMo12172C.mo12271u(-946055671);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(C42769r.m134841b(C42769r.INSTANCE.m134850a()), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            float fM134762p = C42759h.m134762p(c18518c.m48325b5(interfaceC3048aMo12172C, i18) * m33118i(interfaceC3048aMo12172C, 0));
            float fM134762p2 = C42759h.m134762p(c18518c.m48349e5(interfaceC3048aMo12172C, i18) * m33118i(interfaceC3048aMo12172C, 0));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM12843a = C3080h.m12843a(C2043r1.m7577l(C2043r1.m7573h(C1998d1.m7350m(companion2, c18518c.m48517z5(interfaceC3048aMo12172C, i18), 0.0f, 2, null), 0.0f, 1, null), fM134762p2), C2329e.m8720d(fM134762p));
            interfaceC3048aMo12172C.mo12271u(-946039962);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ce3.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8049m.m33115f(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6778d = C1882e.m6778d(C3343t0.m14150a(modifierM12843a, (Function1) objMo12199O2), C18516a.f60310a.m47226Sn(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-946034401);
            boolean z14 = (i16 & 14) == 4;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ce3.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8049m.m33116g(str2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6778d, false, (Function1) objMo12199O3, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            BoxKt.m7200a(C1882e.m6776b(C3080h.m12843a(C2043r1.m7577l(C2043r1.m7573h(companion2, 0.0f, 1, null), fM134762p2), C2329e.m8720d(fM134762p)), m33119j(C42769r.INSTANCE.m134850a(), interfaceC3048aMo12172C, 0), null, 0.0f, 6, null), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ce3.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8049m.m33117h(str2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final void m33114e(InterfaceC53449i1<C42769r> interfaceC53449i1, long j14) {
        interfaceC53449i1.setValue(C42769r.m134841b(j14));
    }

    /* renamed from: f */
    public static final Unit m33115f(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m33114e(interfaceC53449i1, layoutCoordinates.mo14052b());
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m33116g(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str != null) {
            C77035t.m241666u0(semantics, str);
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m33117h(String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m33113d(str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final float m33118i(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-657152106);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-657152106, i14, -1, "com.expediagroup.egds.components.lodging.composables.getSystemFontScale (EGDSTeamDayTemplateLoadingBar.kt:101)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }

    /* renamed from: j */
    public static final AbstractC3154b0 m33119j(long j14, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-1231422922);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1231422922, i14, -1, "com.expediagroup.egds.components.lodging.composables.gradient (EGDSTeamDayTemplateLoadingBar.kt:73)");
        }
        C76959v0 c76959v0M241254c = C76962w0.m241254c("InfiniteTransition", interfaceC3048a, 6, 0);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        InterfaceC53426d3<Float> interfaceC53426d3M241252a = C76962w0.m241252a(c76959v0M241254c, c18518c.m48357f5(interfaceC3048a, i15) * (-1), C42769r.m134846g(j14) + c18518c.m48365g5(interfaceC3048a, i15), C76914j.m240965e(C76914j.m240974n(C71327f.m223052c(C18500R.integer.skeleton__shimmer__duration, interfaceC3048a, 0), 0, C76927m0.m241043e(), 2, null), null, 0L, 6, null), "FloatAnimation", interfaceC3048a, (C76956u0.f312377d << 9) | C76959v0.f312392f | 24576, 0);
        Pair<Float, Color>[] pairArrM178524e = C57259a.m178524e(C18500R.array.skeleton__shimmer__gradient_colors, C18500R.array.skeleton__shimmer__gradient_stops, interfaceC3048a, 0);
        AbstractC3154b0 abstractC3154b0M13217d = AbstractC3154b0.Companion.m13217d(AbstractC3154b0.INSTANCE, (Pair[]) Arrays.copyOf(pairArrM178524e, pairArrM178524e.length), m33120k(interfaceC53426d3M241252a), c18518c.m48373h5(interfaceC3048a, i15) + m33120k(interfaceC53426d3M241252a), 0, 8, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return abstractC3154b0M13217d;
    }

    /* renamed from: k */
    public static final float m33120k(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }
}
