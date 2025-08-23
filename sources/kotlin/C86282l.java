package kotlin;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bb0.SharedUIAndroid_ScheduleTripItemQuery;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.trips.C9483R;
import db0.TripsUISchedulableItemsListContent;
import db0.TripsUISchedulableItemsListSection;
import db0.TripsUIScheduleItemContent;
import db0.TripsUIScheduleItemEmptyStateResponse;
import db0.TripsUIScheduleItemErrorStateResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import uz2.AbstractC76863d;

/* compiled from: ScheduleTripItem.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lbb0/b$b;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "Ldb0/l;", "listContent", "e", "(Ldb0/l;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yw2.l */
/* loaded from: classes2.dex */
public final class C86282l {
    /* renamed from: c */
    public static final void m270796c(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_ScheduleTripItemQuery.Data>> state, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1877941532);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1877941532, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.ScheduleTripItem (ScheduleTripItem.kt:23)");
            }
            AbstractC76863d<SharedUIAndroid_ScheduleTripItemQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1592047307);
                C86300r.m270886j(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(1592131844);
                C86300r.m270888l(C71330i.m223057b(C9483R.string.error_message_try_again, interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Success)) {
                    interfaceC3048aMo12172C.mo12271u(-1749759938);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1592365429);
                AbstractC76863d.Success success = (AbstractC76863d.Success) value;
                TripsUISchedulableItemsListContent tripsUISchedulableItemsListContent = ((SharedUIAndroid_ScheduleTripItemQuery.Data) success.mo240752a()).getTripScheduleItem().getScheduleTripItem().getScheduleTripItem().getTripsUISchedulableItemsListContent();
                interfaceC3048aMo12172C.mo12271u(-1749745237);
                if (tripsUISchedulableItemsListContent != null) {
                    m270798e(tripsUISchedulableItemsListContent, interfaceC3048aMo12172C, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUIScheduleItemContent tripsUIScheduleItemContent = ((SharedUIAndroid_ScheduleTripItemQuery.Data) success.mo240752a()).getTripScheduleItem().getScheduleTripItem().getScheduleTripItem().getTripsUIScheduleItemContent();
                interfaceC3048aMo12172C.mo12271u(-1749739642);
                if (tripsUIScheduleItemContent != null) {
                    C86269g1.m270776p(tripsUIScheduleItemContent, interfaceC3048aMo12172C, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUIScheduleItemEmptyStateResponse tripsUIScheduleItemEmptyStateResponse = ((SharedUIAndroid_ScheduleTripItemQuery.Data) success.mo240752a()).getTripScheduleItem().getScheduleTripItem().getScheduleTripItem().getTripsUIScheduleItemEmptyStateResponse();
                interfaceC3048aMo12172C.mo12271u(-1749733853);
                if (tripsUIScheduleItemEmptyStateResponse != null) {
                    C86300r.m270882f(tripsUIScheduleItemEmptyStateResponse, interfaceC3048aMo12172C, 0);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                TripsUIScheduleItemErrorStateResponse tripsUIScheduleItemErrorStateResponse = ((SharedUIAndroid_ScheduleTripItemQuery.Data) success.mo240752a()).getTripScheduleItem().getScheduleTripItem().getScheduleTripItem().getTripsUIScheduleItemErrorStateResponse();
                if (tripsUIScheduleItemErrorStateResponse != null) {
                    C86300r.m270888l(tripsUIScheduleItemErrorStateResponse.getPrimary(), interfaceC3048aMo12172C, 0);
                    Unit unit4 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86282l.m270797d(state, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m270797d(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270796c(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m270798e(final TripsUISchedulableItemsListContent tripsUISchedulableItemsListContent, InterfaceC3048a interfaceC3048a, final int i14) {
        String title;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1077021315);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(tripsUISchedulableItemsListContent) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1077021315, i15, -1, "com.eg.shareduicomponents.trips.tripScheduling.SelectPlanContentColumn (ScheduleTripItem.kt:58)");
            }
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            interfaceC3048aMo12172C.mo12271u(1264082372);
            for (TripsUISchedulableItemsListContent.Section section : tripsUISchedulableItemsListContent.m63111a()) {
                TripsUISchedulableItemsListSection tripsUISchedulableItemsListSection = section.getTripsUISchedulableItemsSection().getTripsUISchedulableItemsListSection();
                if (tripsUISchedulableItemsListSection == null || (title = tripsUISchedulableItemsListSection.getTitle()) == null) {
                    title = "";
                }
                C18465v0.m46468a(title, new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null), C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "SelectPlanSheetTitle"), 0.0f, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                TripsUISchedulableItemsListSection tripsUISchedulableItemsListSection2 = section.getTripsUISchedulableItemsSection().getTripsUISchedulableItemsListSection();
                List<TripsUISchedulableItemsListSection.Item> listM63145b = tripsUISchedulableItemsListSection2 != null ? tripsUISchedulableItemsListSection2.m63145b() : null;
                interfaceC3048aMo12172C.mo12271u(1264098234);
                if (listM63145b != null) {
                    Iterator<T> it = listM63145b.iterator();
                    while (it.hasNext()) {
                        C90463m0.m270810K(C90463m0.m270835e0(((TripsUISchedulableItemsListSection.Item) it.next()).getTripsUIScheduleItemCard()), null, interfaceC3048aMo12172C, 0, 2);
                    }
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yw2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86282l.m270799f(tripsUISchedulableItemsListContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m270799f(TripsUISchedulableItemsListContent tripsUISchedulableItemsListContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m270798e(tripsUISchedulableItemsListContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
