package di1;

import android.content.Context;
import android.widget.TextView;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsTextIconListItem;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.uh1;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52075c;
import p369k3.C38633b;
import p707wk.Offers;
import pc3.EnumC59867a;
import qr1.C62959d;
import qr1.C62963h;
import s72.C68036l;

/* compiled from: LXOfferContentCard.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "heading", "", "Lwk/cb$r;", "features", "description", "", "d", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di1.x */
/* loaded from: classes18.dex */
public final class C21957x {
    /* renamed from: d */
    public static final void m64478d(String str, final List<Offers.ListItem> list, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier.Companion companion;
        int i16;
        final String str3;
        InterfaceC3048a interfaceC3048a2;
        int i17;
        int i18;
        int i19;
        int i24;
        int i25;
        int i26;
        EgdsTextIconListItem egdsTextIconListItem;
        EgdsTextIconListItem egdsTextIconListItem2;
        EgdsTextIconListItem.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1651099831);
        int i27 = 2;
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        int i28 = i15;
        if ((i28 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1651099831, i28, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.ContentCardView (LXOfferContentCard.kt:33)");
            }
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1169477570);
            if (str == null) {
                companion = companion2;
                str3 = str;
                i16 = 0;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                companion = companion2;
                i16 = 0;
                str3 = str;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45685a(null, new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null), AbstractC52077e.g.f208213b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 1);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1169484885);
            if (list == null) {
                i17 = i16;
                i18 = i28;
                i19 = 256;
            } else {
                Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048a2, i16);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, i16);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                interfaceC3048a2.mo12271u(-440308273);
                Iterator<Offers.ListItem> it = list.iterator();
                while (it.hasNext()) {
                    Offers.ListItem next = it.next();
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a2, i16);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048a2, i16);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, companion5);
                    InterfaceC3377c.Companion companion6 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a3 = companion6.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion6.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion6.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion6.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion6.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    String text = null;
                    C62959d c62959dM195969j = (next == null || (egdsTextIconListItem2 = next.getEgdsTextIconListItem()) == null || (icon = egdsTextIconListItem2.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : C62963h.m195969j(icon2, uh1.SMALL, null, i27, null);
                    interfaceC3048a2.mo12271u(1286119244);
                    if (c62959dM195969j == null) {
                        i24 = 0;
                    } else {
                        InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                        C18470y.m46500a(C68036l.m213517a((Context) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), c62959dM195969j.getToken()), EnumC59867a.f237975f, null, null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048a3, 48, 12);
                        interfaceC3048a2 = interfaceC3048a3;
                        i24 = 0;
                        C2049t1.m7612a(C2043r1.m7557A(companion5, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                        Unit unit2 = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                    if (next != null && (egdsTextIconListItem = next.getEgdsTextIconListItem()) != null) {
                        text = egdsTextIconListItem.getText();
                    }
                    String str4 = text;
                    interfaceC3048a2.mo12271u(1286138118);
                    if (str4 == null) {
                        i25 = i28;
                        i26 = 2;
                    } else {
                        i25 = i28;
                        i26 = 2;
                        C18465v0.m46468a(str4, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                        Unit unit3 = Unit.f159932a;
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12244l();
                    i28 = i25;
                    i27 = i26;
                    i16 = i24;
                }
                i17 = i16;
                i18 = i28;
                i19 = 256;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(1169524370);
            if (str2 != null && !StringsKt.m130339n0(str2)) {
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null), "content card html description tag");
                interfaceC3048a2.mo12271u(1169531859);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                InterfaceC3048a.Companion companion7 = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion7.m12453a()) {
                    objMo12199O = new Function1() { // from class: di1.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C21957x.m64479e((Context) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12271u(1169533832);
                int i29 = (i18 & 896) == i19 ? 1 : i17;
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (i29 != 0 || objMo12199O2 == companion7.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: di1.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C21957x.m64480f(str2, (TextView) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                C3593e.m15452a(function1, modifierM15206a, (Function1) objMo12199O2, interfaceC3048a2, 6, 0);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21957x.m64481g(str3, list, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final TextView m64479e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new TextView(context);
    }

    /* renamed from: f */
    public static final Unit m64480f(String str, TextView it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(C38633b.m115537a(str, 63));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m64481g(String str, List list, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64478d(str, list, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
