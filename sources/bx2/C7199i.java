package bx2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cx2.C20942x;
import ec0.TripsUITopNavMenu;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv2.AbstractC74249l0;
import wt2.InterfaceC80868c;

/* compiled from: TripsTopNavToolbarMenu.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001an\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062+\u0010\f\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "Lec0/m1$a;", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "Lkotlin/Function0;", "onDismiss", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ljava/util/List;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bx2.i */
/* loaded from: classes2.dex */
public final class C7199i {
    @NotNull
    /* renamed from: a */
    public static final List<Unit> m30472a(@NotNull List<TripsUITopNavMenu.Item> list, @NotNull Function1<? super InterfaceC80868c, Unit> navAction, @NotNull Function0<Unit> onDismiss, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(-2102861263);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2102861263, i14, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.items (TripsTopNavToolbarMenu.kt:16)");
        }
        List<Unit> listM61319a = C20942x.m61319a(list, navAction, onDismiss, onResult, interfaceC3048a, i14 & 8190);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM61319a;
    }
}
