package vl2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import qr1.C62959d;
import qr1.C62963h;
import wa3.C79048f;

/* compiled from: ProductCarouselFloatingLabel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aG\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "count", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lqr1/d;", "iconData", "Lkotlin/Function0;", "", "onClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/Integer;Ljava/lang/String;Lqr1/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vl2.c */
/* loaded from: classes2.dex */
public final class C78025c {

    /* compiled from: ProductCarouselFloatingLabel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vl2.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62959d f319644d;

        /* renamed from: e */
        public final /* synthetic */ Integer f319645e;

        public a(C62959d c62959d, Integer num) {
            this.f319644d = c62959d;
            this.f319645e = num;
        }

        /* renamed from: a */
        public final void m245181a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1621763164, i14, -1, "com.eg.shareduicomponents.product.common.carousel.ProductCarouselFloatingLabel.<anonymous> (ProductCarouselFloatingLabel.kt:54)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C62959d c62959d = this.f319644d;
            Integer num = this.f319645e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C62959d c62959d2 = c62959d == null ? new C62959d("icon__photo_library", "icon__photo_library", uh1.MEDIUM, null, null, null, 56, null) : c62959d;
            int i15 = C18515R.color.neutral__white;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C62963h.m195963d(C1998d1.m7352o(C2043r1.m7587v(companion, c18518c.m48455s(interfaceC3048a, i16)), c18518c.m48112A5(interfaceC3048a, i16), c18518c.m48469t5(interfaceC3048a, i16), 0.0f, 0.0f, 12, null), c62959d2, Integer.valueOf(i15), null, "FloatingLabelIcon", null, interfaceC3048a, (C62959d.f251130g << 3) | 24576, 40);
            interfaceC3048a.mo12271u(1815908078);
            if (num != null) {
                int iIntValue = num.intValue();
                interfaceC3048a.mo12271u(1815909643);
                C81400d.a aVar = new C81400d.a(0, 1, null);
                int iM257456o = aVar.m257456o(new SpanStyle(C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                try {
                    aVar.m257448g(String.valueOf(iIntValue));
                    Unit unit = Unit.f159932a;
                    aVar.m257453l(iM257456o);
                    C81400d c81400dM257458q = aVar.m257458q();
                    interfaceC3048a.mo12262r();
                    C18465v0.m46469b(c81400dM257458q, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7349l(companion, c18518c.m48112A5(interfaceC3048a, i16), c18518c.m48112A5(interfaceC3048a, i16)), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                } catch (Throwable th4) {
                    aVar.m257453l(iM257456o);
                    throw th4;
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m245181a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m245178c(Modifier modifier, final Integer num, final String str, final C62959d c62959d, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-849574808);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(num) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(c62959d) : interfaceC3048aMo12172C.mo12203Q(c62959d) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-849574808, i16, -1, "com.eg.shareduicomponents.product.common.carousel.ProductCarouselFloatingLabel (ProductCarouselFloatingLabel.kt:41)");
            }
            long jM47995w2 = C18516a.f60310a.m47995w2(interfaceC3048aMo12172C, C18516a.f60311b);
            Modifier modifierM15206a = C3519q2.m15206a(C79048f.m248150d(C3080h.m12843a(modifier4, C2329e.m8720d(C18518c.f60317a.m48242R(interfaceC3048aMo12172C, C18518c.f60318b))), function0, null, 2, null), "FloatingLabel");
            interfaceC3048aMo12172C.mo12271u(1324568408);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: vl2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C78025c.m245179d(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier5 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2774l3.m10993a(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), null, jM47995w2, 0L, null, 0.0f, C76975c.m241308e(-1621763164, true, new a(c62959d, num), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1572864, 58);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier5;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vl2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78025c.m245180e(modifier3, num, str, c62959d, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m245179d(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m245180e(Modifier modifier, Integer num, String str, C62959d c62959d, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245178c(modifier, num, str, c62959d, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
