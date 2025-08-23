package nw2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import cw2.C20847d0;
import cw2.C20868y;
import ew2.C25871e;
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
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tv2.AbstractC74249l0;
import ub0.TripsItemsSection;
import ub0.TripsUIBulkChangeDatesButton;
import ub0.TripsUIBulkFlexibleChangeDatesButton;
import ub0.TripsUICompareItemsButton;
import ub0.TripsUIItemsSectionActionArea;
import ub0.TripsUINavigateToTabButton;
import vj0.InterfaceC77835d;

/* compiled from: SectionActionArea.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lub0/g$a;", "actionArea", "", "d", "(Lub0/g$a;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nw2.d */
/* loaded from: classes2.dex */
public final class C56333d {
    /* renamed from: d */
    public static final void m175521d(@NotNull final TripsItemsSection.ActionArea actionArea, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(actionArea, "actionArea");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1729972586);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(actionArea) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1729972586, i15, -1, "com.eg.shareduicomponents.trips.tripItems.sectionarea.TripsItemsSectionActionArea (SectionActionArea.kt:15)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1086668455);
            for (TripsUIItemsSectionActionArea.Content content : actionArea.getTripsUIItemsSectionActionArea().m236444a()) {
                TripsUIBulkChangeDatesButton tripsUIBulkChangeDatesButton = content.getTripsUIBulkChangeDatesButton();
                interfaceC3048aMo12172C.mo12271u(-1086667010);
                if (tripsUIBulkChangeDatesButton != null) {
                    interfaceC3048aMo12172C.mo12271u(-93977404);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: nw2.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C56333d.m175522e(interfaceC77835d, (List) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C20868y.m61014d(null, tripsUIBulkChangeDatesButton, (Function1) objMo12199O, null, interfaceC3048aMo12172C, 0, 9);
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUIBulkFlexibleChangeDatesButton tripsUIBulkFlexibleChangeDatesButton = content.getTripsUIBulkFlexibleChangeDatesButton();
                interfaceC3048aMo12172C.mo12271u(-1086654036);
                if (tripsUIBulkFlexibleChangeDatesButton != null) {
                    interfaceC3048aMo12172C.mo12271u(-93963004);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: nw2.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C56333d.m175523f(interfaceC77835d, (List) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C20847d0.m60945g(null, tripsUIBulkFlexibleChangeDatesButton, (Function1) objMo12199O2, null, interfaceC3048aMo12172C, 0, 9);
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUICompareItemsButton tripsUICompareItemsButton = content.getTripsUICompareItemsButton();
                interfaceC3048aMo12172C.mo12271u(-1086640290);
                if (tripsUICompareItemsButton != null) {
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    C25871e.m76677c(tripsUICompareItemsButton, null, null, null, null, null, interfaceC3048a2, 0, 62);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUINavigateToTabButton tripsUINavigateToTabButton = content.getTripsUINavigateToTabButton();
                interfaceC3048aMo12172C.mo12271u(-1086635853);
                if (tripsUINavigateToTabButton != null) {
                    C56336g.m175527c(tripsUINavigateToTabButton, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nw2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56333d.m175524g(actionArea, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m175522e(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m175523f(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m175524g(TripsItemsSection.ActionArea actionArea, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m175521d(actionArea, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
