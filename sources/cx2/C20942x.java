package cx2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ec0.TripsUITopNavMenu;
import ec0.TripsUITopNavMenuItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tv2.AbstractC74249l0;
import wt2.InterfaceC80868c;

/* compiled from: OverviewMenuItems.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001an\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062+\u0010\f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "Lec0/m1$a;", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "Lkotlin/Function0;", "onDismiss", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ljava/util/List;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cx2.x */
/* loaded from: classes2.dex */
public final class C20942x {
    @NotNull
    /* renamed from: a */
    public static final List<Unit> m61319a(@NotNull List<TripsUITopNavMenu.Item> list, @NotNull Function1<? super InterfaceC80868c, Unit> navAction, @NotNull Function0<Unit> onDismiss, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Function1<? super InterfaceC80868c, Unit> function1;
        Function0<Unit> function0;
        Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function12;
        InterfaceC3048a interfaceC3048a2;
        Unit unit;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(-913697126);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-913697126, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.overviewMenuItems (OverviewMenuItems.kt:12)");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            TripsUITopNavMenuItem tripsUITopNavMenuItem = ((TripsUITopNavMenu.Item) it.next()).getTripsUITopNavMenuItem();
            if (tripsUITopNavMenuItem.getTripsUITopNavMenuItemPrint() != null) {
                interfaceC3048a.mo12271u(-653137305);
                C20919a0.m61209c(tripsUITopNavMenuItem.getTripsUITopNavMenuItemPrint(), onDismiss, navAction, interfaceC3048a, ((i14 >> 3) & 112) | ((i14 << 3) & 896));
                interfaceC3048a.mo12262r();
                unit = Unit.f159932a;
                function1 = navAction;
                function0 = onDismiss;
                function12 = onResult;
                interfaceC3048a2 = interfaceC3048a;
            } else if (tripsUITopNavMenuItem.getTripsUITopNavMenuItemDeleteTrip() != null) {
                interfaceC3048a.mo12271u(-653129959);
                function1 = navAction;
                function0 = onDismiss;
                function12 = onResult;
                interfaceC3048a2 = interfaceC3048a;
                C20925g.m61226j(tripsUITopNavMenuItem.getTripsUITopNavMenuItemDeleteTrip(), function0, function12, function1, interfaceC3048a2, ((i14 >> 3) & 1008) | ((i14 << 6) & 7168));
                interfaceC3048a2.mo12262r();
                unit = Unit.f159932a;
            } else {
                function1 = navAction;
                function0 = onDismiss;
                function12 = onResult;
                interfaceC3048a2 = interfaceC3048a;
                if (tripsUITopNavMenuItem.getTripsUITopNavMenuItemEditTrip() != null) {
                    interfaceC3048a2.mo12271u(-653121262);
                    C20939u.m61307w(tripsUITopNavMenuItem.getTripsUITopNavMenuItemEditTrip(), function0, function12, interfaceC3048a2, (i14 >> 3) & 1008);
                    interfaceC3048a2.mo12262r();
                    unit = Unit.f159932a;
                } else {
                    interfaceC3048a2.mo12271u(1228165492);
                    interfaceC3048a2.mo12262r();
                    unit = null;
                }
            }
            if (unit != null) {
                arrayList.add(unit);
            }
            onDismiss = function0;
            onResult = function12;
            navAction = function1;
            interfaceC3048a = interfaceC3048a2;
        }
        InterfaceC3048a interfaceC3048a3 = interfaceC3048a;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a3.mo12262r();
        return arrayList;
    }
}
