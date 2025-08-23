package eo2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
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
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18523h;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p433mj.LoyaltyRewardsActivityQuery;
import p479oj.LoyaltyNoRecentActivity;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import qr1.C62963h;
import re.IconFragment;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;

/* compiled from: RewardsActivity.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0005\u0010\u0004*.\u0010\t\"\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u00062\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\u0006¨\u0006\r²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\f\u001a\u0004\u0018\u00010\u00078\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lmj/a$b;", "fragments", "", "g", "(Lmj/a$b;Landroidx/compose/runtime/a;I)V", "d", "Lkotlin/Function2;", "", "", "OnFilterValueChanged", "", "isListExpanded", "visibleItemsCount", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eo2.h0 */
/* loaded from: classes2.dex */
public final class C25320h0 {

    /* compiled from: RewardsActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eo2.h0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyRewardsActivityQuery.Content f91284d;

        public a(LoyaltyRewardsActivityQuery.Content content) {
            this.f91284d = content;
        }

        /* renamed from: a */
        public final void m75174a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1417300416, i14, -1, "com.eg.shareduicomponents.rewardsactivity.RewardsActivityNoInfo.<anonymous> (RewardsActivity.kt:164)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
            LoyaltyRewardsActivityQuery.Content content = this.f91284d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C25320h0.m75168d(content, interfaceC3048a, 0);
            LoyaltyNoRecentActivity loyaltyNoRecentActivity = content.getLoyaltyNoRecentActivity();
            String header = loyaltyNoRecentActivity != null ? loyaltyNoRecentActivity.getHeader() : null;
            if (header == null) {
                header = "";
            }
            C33519j.Companion companion2 = C33519j.INSTANCE;
            int iM99530f = companion2.m99530f();
            EnumC52076d enumC52076d = EnumC52076d.f208149f;
            EnumC52075c enumC52075c = EnumC52075c.f208142m;
            C18465v0.m46468a(header, new AbstractC52073a.e(enumC52076d, enumC52075c, iM99530f, null, 8, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.e.f208129f << 3, 60);
            LoyaltyNoRecentActivity loyaltyNoRecentActivity2 = content.getLoyaltyNoRecentActivity();
            String description = loyaltyNoRecentActivity2 != null ? loyaltyNoRecentActivity2.getDescription() : null;
            C18465v0.m46468a(description == null ? "" : description, new AbstractC52073a.c(EnumC52076d.f208148e, enumC52075c, companion2.m99530f(), null, 8, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m75174a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m75168d(final LoyaltyRewardsActivityQuery.Content content, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        LoyaltyNoRecentActivity.OnIcon onIcon;
        IconFragment iconFragment;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(893941081);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(893941081, i15, -1, "com.eg.shareduicomponents.rewardsactivity.ImageForNoActivity (RewardsActivity.kt:193)");
            }
            LoyaltyNoRecentActivity loyaltyNoRecentActivity = content.getLoyaltyNoRecentActivity();
            LoyaltyNoRecentActivity.Graphic graphic = loyaltyNoRecentActivity != null ? loyaltyNoRecentActivity.getGraphic() : null;
            if ((graphic != null ? graphic.getOnIllustration() : null) != null) {
                interfaceC3048aMo12172C.mo12271u(1727997751);
                LoyaltyNoRecentActivity loyaltyNoRecentActivity2 = content.getLoyaltyNoRecentActivity();
                String header = loyaltyNoRecentActivity2 != null ? loyaltyNoRecentActivity2.getHeader() : null;
                if (header == null) {
                    header = "";
                }
                LoyaltyNoRecentActivity.OnIllustration onIllustration = graphic.getOnIllustration();
                String url = onIllustration != null ? onIllustration.getUrl() : null;
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(url == null ? "" : url, false, null, false, 14, null);
                AbstractC62205g.FillMaxHeight fillMaxHeight = new AbstractC62205g.FillMaxHeight(1.0f);
                EnumC62199a enumC62199a = EnumC62199a.f247569f;
                EGDSImageRoundCorner eGDSImageRoundCorner = new EGDSImageRoundCorner(EnumC62203e.f247605f, C41062e.m123518e(EnumC62202d.f247599j));
                EnumC62201c enumC62201c = EnumC62201c.f247587e;
                int iM48587i = C18523h.f60326a.m48587i(interfaceC3048aMo12172C, C18523h.f60327b);
                interfaceC3048aMo12172C.mo12271u(194307963);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: eo2.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C25320h0.m75169e();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18399a0.m45666b(remote, null, header, fillMaxHeight, enumC62199a, eGDSImageRoundCorner, enumC62201c, iM48587i, false, (Function0) objMo12199O, null, null, C25313e.f91268a.m75161a(), interfaceC3048aMo12172C, 807100416, 384, 3330);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1728703559);
                String token = (graphic == null || (onIcon = graphic.getOnIcon()) == null || (iconFragment = onIcon.getIconFragment()) == null) ? null : iconFragment.getToken();
                interfaceC3048aMo12172C.mo12271u(194313319);
                Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
                interfaceC3048aMo12172C.mo12262r();
                if (numM195972m != null) {
                    C18470y.m46500a(numM195972m.intValue(), EnumC59867a.f237979j, null, null, null, interfaceC3048aMo12172C, 48, 28);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25320h0.m75170f(content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m75169e() {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m75170f(LoyaltyRewardsActivityQuery.Content content, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m75168d(content, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m75171g(@NotNull final LoyaltyRewardsActivityQuery.Content fragments, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(fragments, "fragments");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(202446641);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(fragments) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(202446641, i15, -1, "com.eg.shareduicomponents.rewardsactivity.RewardsActivityNoInfo (RewardsActivity.kt:156)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, C76975c.m241308e(1417300416, true, new a(fragments), interfaceC3048aMo12172C, 54), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C3519q2.m15206a(Modifier.INSTANCE, "RewardsActivityNoInfo"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eo2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25320h0.m75172h(fragments, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m75172h(LoyaltyRewardsActivityQuery.Content content, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75171g(content, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
