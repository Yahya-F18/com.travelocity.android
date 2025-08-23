package com.p063eg.shareduicomponents.affiliate;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.p063eg.shareduicomponents.affiliate.C9028a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p307i2.C33519j;
import p607t1.C71330i;
import pc3.EnumC59867a;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: AffiliatePointOfSaleErrorView.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a+\u0010\u0004\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lkotlin/Function0;", "", "onCancel", "onGoToSetting", "e", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.affiliate.a */
/* loaded from: classes18.dex */
public final class C9028a {
    /* renamed from: e */
    public static final void m35708e(@NotNull final Function0<Unit> onCancel, @NotNull Function0<Unit> onGoToSetting, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        long jM47433am;
        final Function0<Unit> function0;
        final Function0<Unit> function02;
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onGoToSetting, "onGoToSetting");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1957793693);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(onCancel) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onGoToSetting) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = onGoToSetting;
            function0 = onCancel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1957793693, i15, -1, "com.eg.shareduicomponents.affiliate.AffiliatePointOfSaleErrorView (AffiliatePointOfSaleErrorView.kt:54)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18522g c18522g = C18522g.f60324a;
            int i16 = C18522g.f60325b;
            int i17 = i15;
            AbstractC31158c abstractC31158cM48569q = c18522g.m48569q(interfaceC3048aMo12172C, i16);
            EnumC59867a enumC59867a = EnumC59867a.f237976g;
            C18516a c18516a = C18516a.f60310a;
            int i18 = C18516a.f60311b;
            long jM47616hh = c18516a.m47616hh(interfaceC3048aMo12172C, i18);
            interfaceC3048aMo12172C.mo12271u(-62896358);
            int i19 = i17 & 14;
            boolean zMo12203Q = (i19 == 4) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jj1.k2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9028a.m35709f(onCancel, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null), "closeImage");
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            C18470y.m46502c(abstractC31158cM48569q, enumC59867a, jM47616hh, C1998d1.m7348k(C2043r1.m7574i(C2043r1.m7557A(modifierM15206a, c18518c.m48444q4(interfaceC3048aMo12172C, i24)), c18518c.m48444q4(interfaceC3048aMo12172C, i24)), c18518c.m48120B5(interfaceC3048aMo12172C, i24)), null, interfaceC3048aMo12172C, 48, 16);
            Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s, companion, 0.6f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7421b(), companion2.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7546b);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            AbstractC31158c abstractC31158cM48532A = c18522g.m48532A(interfaceC3048aMo12172C, i16);
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(648384085);
                jM47433am = c18516a.m47433am(interfaceC3048aMo12172C, i18);
            } else {
                interfaceC3048aMo12172C.mo12271u(648383157);
                jM47433am = c18516a.m47406Zl(interfaceC3048aMo12172C, i18);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46502c(abstractC31158cM48532A, enumC59867a, jM47433am, C2043r1.m7574i(C2043r1.m7557A(C3519q2.m15206a(companion, "infoImage"), c18518c.m48354f2(interfaceC3048aMo12172C, i24)), c18518c.m48354f2(interfaceC3048aMo12172C, i24)), null, interfaceC3048aMo12172C, 48, 16);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48136D5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            String strM223057b = C71330i.m223057b(C9027R.string.point_of_sale_text_title, interfaceC3048aMo12172C, 0);
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            C18465v0.m46468a(strM223057b, new AbstractC52073a.f(enumC52076d, null, 0, null, 14, null), C3519q2.m15206a(companion, "errorTitleText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.f.f208130f << 3) | 384, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48136D5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            String strM223057b2 = C71330i.m223057b(C9027R.string.point_of_sale_first_text, interfaceC3048aMo12172C, 0);
            EnumC52076d enumC52076d2 = EnumC52076d.f208148e;
            C33519j.Companion companion4 = C33519j.INSTANCE;
            AbstractC52073a.d dVar = new AbstractC52073a.d(enumC52076d2, null, companion4.m99525a(), null, 10, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7350m(companion, c18518c.m48136D5(interfaceC3048aMo12172C, i24), 0.0f, 2, null), "errorFirstText");
            int i25 = AbstractC52073a.d.f208128f;
            C18465v0.m46468a(strM223057b2, dVar, modifierM15206a2, 0, 0, null, interfaceC3048aMo12172C, i25 << 3, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48136D5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(C71330i.m223057b(C9027R.string.point_of_sale_second_text, interfaceC3048aMo12172C, 0), new AbstractC52073a.d(enumC52076d2, null, companion4.m99525a(), null, 10, null), C3519q2.m15206a(C1998d1.m7350m(companion, c18518c.m48136D5(interfaceC3048aMo12172C, i24), 0.0f, 2, null), "errorSecondText"), 0, 0, null, interfaceC3048aMo12172C, i25 << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            BoxKt.m7200a(InterfaceC2039q.m7546b(c2044s, companion, 0.2f, false, 2, null), interfaceC3048aMo12172C, 0);
            Modifier modifierM7546b2 = InterfaceC2039q.m7546b(c2044s, companion, 0.3f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7420a(), companion2.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7546b2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            String strM223057b3 = C71330i.m223057b(C9027R.string.do_it_later, interfaceC3048aMo12172C, 0);
            AbstractC52073a.d dVar2 = new AbstractC52073a.d(enumC52076d, EnumC52075c.f208138i, 0, null, 12, null);
            Modifier modifierM15206a3 = C3519q2.m15206a(companion, "cancelErrorText");
            interfaceC3048aMo12172C.mo12271u(648452173);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | (i19 == 4);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                function0 = onCancel;
                objMo12199O2 = new Function0() { // from class: jj1.l2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9028a.m35710g(function0, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            } else {
                function0 = onCancel;
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(strM223057b3, dVar2, C2258n.m8471d(modifierM15206a3, false, null, null, (Function0) objMo12199O2, 7, null), 0, 0, null, interfaceC3048aMo12172C, i25 << 3, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48136D5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), AbstractC82436f.d.f340245d, C71330i.m223057b(C9027R.string.point_of_sale_go_to_settings, interfaceC3048aMo12172C, 0), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            Modifier modifierM15206a4 = C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), c18518c.m48282W(interfaceC3048aMo12172C, i24)), c18518c.m48136D5(interfaceC3048aMo12172C, i24), 0.0f, 2, null), "goToSettings");
            interfaceC3048aMo12172C.mo12271u(648478760);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i17 & 112) == 32);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                function02 = onGoToSetting;
                objMo12199O3 = new Function0() { // from class: jj1.m2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C9028a.m35711h(function02, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            } else {
                function02 = onGoToSetting;
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O3, modifierM15206a4, null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48136D5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            C75879b.m237847r2(interfaceC74590vM234673a);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jj1.n2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C9028a.m35712i(function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m35709f(Function0 function0, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        C75879b.m237835o2(interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m35710g(Function0 function0, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        C75879b.m237839p2(interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m35711h(Function0 function0, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        C75879b.m237843q2(interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m35712i(Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m35708e(function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
