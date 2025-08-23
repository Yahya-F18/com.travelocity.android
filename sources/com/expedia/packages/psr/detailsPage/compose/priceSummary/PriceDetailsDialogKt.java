package com.expedia.packages.psr.detailsPage.compose.priceSummary;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import p587rx.PricePresentation;
import p587rx.PricePresentationTitle;
import p607t1.C71327f;
import p658v0.C76975c;
import p755xw.MishopUIFullscreenDialog2;
import qq1.C62931l;
import sy.FreeCancellation;
import wk2.C79984n;
import xk2.C83150h;
import xk2.PriceDetailsData;

/* compiled from: PriceDetailsDialog.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\u0012\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lxw/z0;", "data", "", "PriceDetailsDialog", "(Lxw/z0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "priceDetails", "PriceDetails", "(Landroidx/compose/ui/Modifier;Lxw/z0;Landroidx/compose/runtime/a;II)V", "", "Lxw/z0$c;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PriceDetailsDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void PriceDetails(Modifier modifier, final MishopUIFullscreenDialog2 mishopUIFullscreenDialog2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Iterator it;
        char c14;
        FreeCancellation freeCancellation;
        int i17;
        PricePresentationTitle pricePresentationTitle;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1718175005);
        int i18 = i15 & 1;
        char c15 = 2;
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(mishopUIFullscreenDialog2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i18 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1718175005, i16, -1, "com.expedia.packages.psr.detailsPage.compose.priceSummary.PriceDetails (PriceDetailsDialog.kt:45)");
            }
            int i19 = 0;
            FreeCancellation freeCancellation2 = null;
            int i24 = 1;
            Modifier modifierM7571f = C2043r1.m7571f(C1998d1.m7350m(modifier3, C71327f.m223050a(C18515R.dimen.spacing__4x, interfaceC3048aMo12172C, 0), 0.0f, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            interfaceC3048aMo12172C.mo12271u(574841553);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(mishopUIFullscreenDialog2.getContent().m265143a(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(574845173);
            Iterator it4 = PriceDetails$lambda$7$lambda$3((InterfaceC53449i1) objMo12199O).iterator();
            while (it4.hasNext()) {
                MishopUIFullscreenDialog2.OnMishopUIPricePresentation onMishopUIPricePresentation = ((MishopUIFullscreenDialog2.Element) it4.next()).getOnMishopUIPricePresentation();
                interfaceC3048aMo12172C.mo12271u(574847333);
                if (onMishopUIPricePresentation == null) {
                    it = it4;
                    freeCancellation = freeCancellation2;
                    i17 = i24;
                    c14 = c15;
                } else {
                    PricePresentation pricePresentation = onMishopUIPricePresentation.getPricePresentation().getPricePresentation();
                    PricePresentation.Title title = pricePresentation.getTitle();
                    Object primary = (title == null || (pricePresentationTitle = title.getPricePresentationTitle()) == null) ? freeCancellation2 : pricePresentationTitle.getPrimary();
                    PriceDetailsData priceDetailsDataM262396i = C83150h.m262396i(pricePresentation, freeCancellation2, i24, freeCancellation2);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i25 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c.m48183J4(interfaceC3048aMo12172C, i25), 0.0f, 0.0f, 13, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, i19);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i19);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
                    InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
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
                    it = it4;
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C2044s c2044s2 = C2044s.f10280a;
                    c14 = 2;
                    Modifier modifierM7350m = C1998d1.m7350m(C3519q2.m15206a(companion2, "PriceDetailsHeading"), c18518c.m48128C5(interfaceC3048aMo12172C, i25), 0.0f, 2, null);
                    freeCancellation = null;
                    String str = primary;
                    if (primary == null) {
                        str = "";
                    }
                    i17 = 1;
                    C62931l.m195906b(modifierM7350m, new EgdsHeading(str, um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 28);
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C79984n.m252312v(priceDetailsDataM262396i, true, true, 0.0f, 0.0f, null, interfaceC3048a2, PriceDetailsData.f343254g | 432, 56);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    interfaceC3048aMo12172C.mo12244l();
                }
                interfaceC3048aMo12172C.mo12262r();
                i24 = i17;
                c15 = c14;
                freeCancellation2 = freeCancellation;
                it4 = it;
                i19 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceDetailsDialogKt.PriceDetails$lambda$8(modifier3, mishopUIFullscreenDialog2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<MishopUIFullscreenDialog2.Element> PriceDetails$lambda$7$lambda$3(InterfaceC53449i1<List<MishopUIFullscreenDialog2.Element>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceDetails$lambda$8(Modifier modifier, MishopUIFullscreenDialog2 mishopUIFullscreenDialog2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PriceDetails(modifier, mishopUIFullscreenDialog2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void PriceDetailsDialog(final MishopUIFullscreenDialog2 mishopUIFullscreenDialog2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1937982824);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(mishopUIFullscreenDialog2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1937982824, i15, -1, "com.expedia.packages.psr.detailsPage.compose.priceSummary.PriceDetailsDialog (PriceDetailsDialog.kt:27)");
            }
            if (mishopUIFullscreenDialog2 == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.b
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PriceDetailsDialogKt.PriceDetailsDialog$lambda$0(mishopUIFullscreenDialog2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(null, C2821u2.m11213g(null, null, interfaceC3048aMo12172C, 0, 3), null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(1991854746, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.PriceDetailsDialogKt.PriceDetailsDialog.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a3, int i16) {
                    Intrinsics.checkNotNullParameter(padding, "padding");
                    if ((i16 & 6) == 0) {
                        i16 |= interfaceC3048a3.mo12268t(padding) ? 4 : 2;
                    }
                    if ((i16 & 19) == 18 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1991854746, i16, -1, "com.expedia.packages.psr.detailsPage.compose.priceSummary.PriceDetailsDialog.<anonymous> (PriceDetailsDialog.kt:34)");
                    }
                    Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, padding);
                    MishopUIFullscreenDialog2 mishopUIFullscreenDialog22 = mishopUIFullscreenDialog2;
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a3, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a3.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a3, modifierM7347j);
                    InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                    if (interfaceC3048a3.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a3.mo12250n();
                    if (interfaceC3048a3.getInserting()) {
                        interfaceC3048a3.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a3.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a3);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    PriceDetailsDialogKt.PriceDetails(null, mishopUIFullscreenDialog22, interfaceC3048a3, 0, 1);
                    interfaceC3048a3.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048a2, 0, 12582912, 131069);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceDetailsDialogKt.PriceDetailsDialog$lambda$1(mishopUIFullscreenDialog2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceDetailsDialog$lambda$0(MishopUIFullscreenDialog2 mishopUIFullscreenDialog2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PriceDetailsDialog(mishopUIFullscreenDialog2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceDetailsDialog$lambda$1(MishopUIFullscreenDialog2 mishopUIFullscreenDialog2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        PriceDetailsDialog(mishopUIFullscreenDialog2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
