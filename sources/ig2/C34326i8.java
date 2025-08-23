package ig2;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import p607t1.C71327f;
import qr1.C62959d;
import qr1.C62963h;
import sy.PropertyUnit;
import wg2.AbstractC79450a;
import wg2.C79456g;

/* compiled from: SpaceDetails.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lsy/mp$w;", "spaceDetails", "", "b", "(Landroidx/compose/ui/Modifier;Lsy/mp$w;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.i8 */
/* loaded from: classes19.dex */
public final class C34326i8 {
    /* renamed from: b */
    public static final void m102178b(Modifier modifier, final PropertyUnit.SpaceDetails spaceDetails, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Iterator it;
        int i17;
        PropertyUnit.Icon2 icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-583604882);
        int i18 = i15 & 1;
        int i19 = 2;
        if (i18 != 0) {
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(spaceDetails) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-583604882, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.SpaceDetails (SpaceDetails.kt:29)");
            }
            if (spaceDetails != null) {
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C71327f.m223050a(C18515R.dimen.spacing__one, interfaceC3048aMo12172C, 0)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                int i24 = 3;
                C34335j5.m102182c(spaceDetails.getHeader().getLodgingHeader(), AbstractC52077e.g.f208213b, null, interfaceC3048aMo12172C, AbstractC52077e.g.f208222k << 3, 4);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 0);
                List<String> listM220972c = spaceDetails.m220972c();
                interfaceC3048aMo12172C.mo12271u(581224507);
                if (listM220972c != null) {
                    Iterator<T> it4 = listM220972c.iterator();
                    while (it4.hasNext()) {
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        C79456g.m250578c(null, new EGDSTypographyAttributes((String) it4.next(), null, true, null, null, 0, 58, null), AbstractC79450a.a.f327665a, null, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | 3456, 1);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                    }
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__two, interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 0);
                List<PropertyUnit.Space> listM220971b = spaceDetails.m220971b();
                Object obj = null;
                int i25 = 1;
                List listX1 = listM220971b != null ? CollectionsKt.m123366x1(listM220971b, 2, 2, true) : null;
                interfaceC3048aMo12172C.mo12271u(581243529);
                if (listX1 != null) {
                    Iterator it5 = listX1.iterator();
                    while (it5.hasNext()) {
                        List<PropertyUnit.Space> list = (List) it5.next();
                        Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, i25, obj);
                        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
                        int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                        InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                        Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
                        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                        Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion2.m14361e());
                        C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
                        Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
                        if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                            interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                            interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                        }
                        C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
                        C2038p1 c2038p1 = C2038p1.f10238a;
                        interfaceC3048aMo12172C.mo12271u(-363923939);
                        for (PropertyUnit.Space space : list) {
                            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C71327f.m223050a(C18515R.dimen.spacing__one, interfaceC3048aMo12172C, 0));
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion3, 1.0f / i19, false, 2, null);
                            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
                            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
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
                            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion4.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                            C2044s c2044s2 = C2044s.f10280a;
                            C18465v0.m46468a(space.getName(), new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), FocusableKt.m6657c(companion3, false, null, i24, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << i24) | 384, 56);
                            List<PropertyUnit.Icon2> listM220968b = space.m220968b();
                            Icon icon = (listM220968b == null || (icon2 = (PropertyUnit.Icon2) CollectionsKt.m123365x0(listM220968b, 0)) == null) ? null : icon2.getIcon();
                            interfaceC3048aMo12172C.mo12271u(-1769796035);
                            if (icon == null) {
                                it = it5;
                                i17 = 3;
                            } else {
                                it = it5;
                                i17 = 3;
                                C62963h.m195963d(null, C62963h.m195969j(icon, null, null, 3, null), null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 61);
                                Unit unit2 = Unit.f159932a;
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            List<String> listM220967a = space.m220967a();
                            interfaceC3048aMo12172C.mo12271u(-1769790758);
                            if (listM220967a != null) {
                                Iterator<T> it6 = listM220967a.iterator();
                                while (it6.hasNext()) {
                                    C18465v0.m46468a((String) it6.next(), new AbstractC52073a.c(null, null, 0, null, 15, null), FocusableKt.m6657c(Modifier.INSTANCE, false, null, i17, null), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << i17) | 384, 56);
                                }
                                Unit unit3 = Unit.f159932a;
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            interfaceC3048aMo12172C.mo12244l();
                            i24 = i17;
                            i19 = 2;
                            it5 = it;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12244l();
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__three, interfaceC3048aMo12172C, 0)), interfaceC3048aMo12172C, 0);
                        obj = null;
                        i25 = 1;
                        i19 = 2;
                        it5 = it5;
                    }
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
                Unit unit5 = Unit.f159932a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.h8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C34326i8.m102179c(modifier3, spaceDetails, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m102179c(Modifier modifier, PropertyUnit.SpaceDetails spaceDetails, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102178b(modifier, spaceDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
