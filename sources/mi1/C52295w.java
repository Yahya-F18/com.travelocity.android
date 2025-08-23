package mi1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import defpackage.C23729e;
import ge.EgdsPriceLockup;
import java.util.Iterator;
import java.util.List;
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
import li1.LXOverviewPriceModel;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p707wk.ActivityDisclaimerDialogObject;
import sk.ActivityOverviewQuery;

/* compiled from: PriceDisplayComponent.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lli1/h;", "data", "", "b", "(Lli1/h;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mi1.w */
/* loaded from: classes18.dex */
public final class C52295w {
    /* renamed from: b */
    public static final void m164445b(@NotNull final LXOverviewPriceModel data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EgdsPriceLockup egdsPriceLockup;
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(612584503);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(612584503, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.PriceDisplayComponent (PriceDisplayComponent.kt:21)");
            }
            ActivityOverviewQuery.PriceLockup priceLockup = data.getPriceLockup();
            EgdsPriceLockup egdsPriceLockup2 = priceLockup != null ? priceLockup.getEgdsPriceLockup() : null;
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i17));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(companion, 0.0f, 1, null), "priceInfo");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i17)), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String strikeThroughPrice = egdsPriceLockup2 != null ? egdsPriceLockup2.getStrikeThroughPrice() : null;
            interfaceC3048aMo12172C.mo12271u(2136467335);
            if (strikeThroughPrice == null) {
                egdsPriceLockup = egdsPriceLockup2;
                i16 = 0;
            } else {
                egdsPriceLockup = egdsPriceLockup2;
                i16 = 0;
                C18465v0.m46468a(strikeThroughPrice, new AbstractC52073a.d(null, null, 0, C33520k.INSTANCE.m99539b(), 7, null), c2038p1.mo7513c(companion, companion2.m12806i()), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            ActivityOverviewQuery.Disclaimer disclaimer = data.getDisclaimer();
            ActivityDisclaimerDialogObject activityDisclaimerDialogObject = disclaimer != null ? disclaimer.getActivityDisclaimerDialogObject() : null;
            interfaceC3048aMo12172C.mo12271u(2136480181);
            if (activityDisclaimerDialogObject != null) {
                Modifier modifierMo7513c = c2038p1.mo7513c(companion, companion2.m12806i());
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, i16);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7513c);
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
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                C23729e.m69709e(activityDisclaimerDialogObject, interfaceC3048aMo12172C, i16);
                interfaceC3048aMo12172C.mo12244l();
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            String lockupPrice = egdsPriceLockup != null ? egdsPriceLockup.getLockupPrice() : null;
            interfaceC3048aMo12172C.mo12271u(-1170515079);
            if (lockupPrice != null) {
                C18465v0.m46468a(lockupPrice, new AbstractC52073a.f(EnumC52076d.f208150g, EnumC52075c.f208135f, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 60);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<String> listM88148g = egdsPriceLockup != null ? egdsPriceLockup.m88148g() : null;
            interfaceC3048aMo12172C.mo12271u(-1170506437);
            if (listM88148g != null) {
                Iterator<T> it = listM88148g.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.a(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 60);
                }
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<String> listM88149h = egdsPriceLockup != null ? egdsPriceLockup.m88149h() : null;
            interfaceC3048aMo12172C.mo12271u(-1170500613);
            if (listM88149h != null) {
                Iterator<T> it4 = listM88149h.iterator();
                while (it4.hasNext()) {
                    C18465v0.m46468a((String) it4.next(), new AbstractC52073a.a(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.a.f208125f << 3, 60);
                }
                Unit unit5 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mi1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52295w.m164446c(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m164446c(LXOverviewPriceModel lXOverviewPriceModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164445b(lXOverviewPriceModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
