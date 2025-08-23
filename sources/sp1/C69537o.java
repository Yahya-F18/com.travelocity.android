package sp1;

import android.content.res.Configuration;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C1965l;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material.Colors;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.draw.C3091s;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import db3.C21585p;
import kotlin.AbstractC53500u1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.EGDSShadow;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p165d1.C21068n;
import p226f1.InterfaceC26244f;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import sp1.C69537o;

/* compiled from: CoachMarkView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\u0010\u0010\r\u001a\u0004\u0018\u00010\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsp1/e;", "position", "Lkotlin/Function0;", "", "content", "g", "(Landroidx/compose/ui/Modifier;Lsp1/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "coachMarkPosition", "d", "(Landroidx/compose/ui/Modifier;Lsp1/e;Landroidx/compose/runtime/a;II)V", "Ll2/r;", "coachMarkSize", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sp1.o */
/* loaded from: classes18.dex */
public final class C69537o {

    /* compiled from: CoachMarkView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sp1.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f278702d;

        /* renamed from: e */
        public final /* synthetic */ float f278703e;

        /* renamed from: f */
        public final /* synthetic */ EGDSShadow f278704f;

        /* renamed from: g */
        public final /* synthetic */ RoundedCornerShape f278705g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f278706h;

        /* renamed from: i */
        public final /* synthetic */ float f278707i;

        /* renamed from: j */
        public final /* synthetic */ EnumC69527e f278708j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, float f14, EGDSShadow eGDSShadow, RoundedCornerShape roundedCornerShape, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, float f15, EnumC69527e enumC69527e) {
            this.f278702d = modifier;
            this.f278703e = f14;
            this.f278704f = eGDSShadow;
            this.f278705g = roundedCornerShape;
            this.f278706h = function2;
            this.f278707i = f15;
            this.f278708j = enumC69527e;
        }

        /* renamed from: h */
        public static final C42769r m217173h(InterfaceC53449i1<C42769r> interfaceC53449i1) {
            return interfaceC53449i1.getValue();
        }

        /* renamed from: i */
        public static final void m217174i(InterfaceC53449i1<C42769r> interfaceC53449i1, C42769r c42769r) {
            interfaceC53449i1.setValue(c42769r);
        }

        /* renamed from: k */
        public static final Unit m217175k(InterfaceC53449i1 interfaceC53449i1, C42769r c42769r) {
            m217174i(interfaceC53449i1, c42769r);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m217176g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(829562925, i14, -1, "com.eg.shareduicomponents.coachmark.CoachMarkView.<anonymous> (CoachMarkView.kt:48)");
            }
            Modifier modifier = this.f278702d;
            float f14 = this.f278703e;
            Modifier modifierM7352o = C1998d1.m7352o(modifier, 0.0f, f14, 0.0f, f14, 5, null);
            EGDSShadow eGDSShadow = this.f278704f;
            RoundedCornerShape roundedCornerShape = this.f278705g;
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f278706h;
            float f15 = this.f278707i;
            float f16 = this.f278703e;
            EnumC69527e enumC69527e = this.f278708j;
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-909247570);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7583r(C3080h.m12843a(C3091s.m12877b(companion4, eGDSShadow.getElevation(), roundedCornerShape, false, 0L, 0L, 28, null), roundedCornerShape), ((AbstractC69523a) interfaceC3048a.mo12231e(C69525c.m217148c())).mo217142d(interfaceC3048a, 0), ((AbstractC69523a) interfaceC3048a.mo12231e(C69525c.m217148c())).mo217141c(interfaceC3048a, 0), C42759h.m134762p(C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp) * 0.85f), 0.0f, 8, null), ((Colors) interfaceC3048a.mo12231e(C21585p.m63421b())).m11277c(), null, 2, null);
            interfaceC3048a.mo12271u(-909223687);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sp1.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69537o.a.m217175k(interfaceC53449i1, (C42769r) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14163a = C3351x0.m14163a(modifierM6778d, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM14163a);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            function2.invoke(interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            C42769r c42769rM217173h = m217173h(interfaceC53449i1);
            interfaceC3048a.mo12271u(-909219765);
            if (c42769rM217173h != null) {
                C69537o.m217166d(C3091s.m12877b(C69532j.m217159c(C2043r1.m7589x(companion4, f15, f16), C69532j.m217158b(enumC69527e, C69532j.m217162f(c42769rM217173h.getPackedValue(), interfaceC3048a, 0), interfaceC3048a, 0)), eGDSShadow.getElevation(), new C69541s(enumC69527e), false, 0L, 0L, 24, null), enumC69527e, interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m217176g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m217166d(final Modifier modifier, final EnumC69527e enumC69527e, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1124107247);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC69527e) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1124107247, i16, -1, "com.eg.shareduicomponents.coachmark.CoachMarkTriangle (CoachMarkView.kt:93)");
            }
            final long jM11277c = ((Colors) interfaceC3048aMo12172C.mo12231e(C21585p.m63421b())).m11277c();
            Modifier modifierM7571f = C2043r1.m7571f(modifier, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(1458843256);
            boolean zMo12286z = interfaceC3048aMo12172C.mo12286z(jM11277c) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12286z || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sp1.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C69537o.m217167e(enumC69527e, jM11277c, (InterfaceC26244f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1965l.m7193a(modifierM7571f, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sp1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69537o.m217168f(modifier, enumC69527e, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m217167e(EnumC69527e enumC69527e, long j14, InterfaceC26244f Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        InterfaceC26244f.m77891r1(Canvas, C69541s.INSTANCE.m217188a(C21068n.m61976a(C21067m.m61968i(Canvas.mo77893d()), C21067m.m61966g(Canvas.mo77893d())), enumC69527e), j14, 0.0f, null, null, 0, 60, null);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m217168f(Modifier modifier, EnumC69527e enumC69527e, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217166d(modifier, enumC69527e, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m217169g(Modifier modifier, @NotNull final EnumC69527e position, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(710679405);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(position) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(710679405, i16, -1, "com.eg.shareduicomponents.coachmark.CoachMarkView (CoachMarkView.kt:36)");
            }
            EGDSShadow eGDSShadowMo217143e = ((AbstractC69523a) interfaceC3048aMo12172C.mo12231e(C69525c.m217148c())).mo217143e(interfaceC3048aMo12172C, 0);
            float fMo217140b = ((AbstractC69523a) interfaceC3048aMo12172C.mo12231e(C69525c.m217148c())).mo217140b(interfaceC3048aMo12172C, 0);
            float fMo217145g = ((AbstractC69523a) interfaceC3048aMo12172C.mo12231e(C69525c.m217148c())).mo217145g(interfaceC3048aMo12172C, 0);
            float fMo217144f = ((AbstractC69523a) interfaceC3048aMo12172C.mo12231e(C69525c.m217148c())).mo217144f(interfaceC3048aMo12172C, 0);
            RoundedCornerShape roundedCornerShapeM8720d = C2329e.m8720d(fMo217140b);
            AbstractC53500u1<Colors> abstractC53500u1M63421b = C21585p.m63421b();
            Colors colors = (Colors) interfaceC3048aMo12172C.mo12231e(C21585p.m63421b());
            C53482q.m167585a(abstractC53500u1M63421b.m167645d(colors.m11276a((8191 & 1) != 0 ? colors.m11284j() : 0L, (8191 & 2) != 0 ? colors.m11285k() : 0L, (8191 & 4) != 0 ? colors.m11286l() : 0L, (8191 & 8) != 0 ? colors.m11287m() : 0L, (8191 & 16) != 0 ? colors.m11277c() : ((AbstractC69523a) interfaceC3048aMo12172C.mo12231e(C69525c.m217148c())).mo217139a(interfaceC3048aMo12172C, 0), (8191 & 32) != 0 ? colors.m11288n() : 0L, (8191 & 64) != 0 ? colors.m11278d() : 0L, (8191 & 128) != 0 ? colors.m11281g() : 0L, (8191 & 256) != 0 ? colors.m11282h() : 0L, (8191 & 512) != 0 ? colors.m11279e() : 0L, (8191 & 1024) != 0 ? colors.m11283i() : 0L, (8191 & 2048) != 0 ? colors.m11280f() : 0L, (8191 & 4096) != 0 ? colors.m11289o() : false)), C76975c.m241308e(829562925, true, new a(modifier3, fMo217145g, eGDSShadowMo217143e, roundedCornerShapeM8720d, content, fMo217144f, position), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sp1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69537o.m217170h(modifier3, position, content, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m217170h(Modifier modifier, EnumC69527e enumC69527e, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217169g(modifier, enumC69527e, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
