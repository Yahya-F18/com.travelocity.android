package kb2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import eb2.C24460r;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62963h;
import s30.TripsAction;
import s30.TripsActionOrActionContainerAction;
import s30.TripsCardIcon;

/* compiled from: TripsIconVM.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ls30/a4;", "Lkb2/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/a4;)Lkb2/w0;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.x0 */
/* loaded from: classes19.dex */
public final class C39125x0 {
    @NotNull
    /* renamed from: a */
    public static final TripsIconVM m116888a(@NotNull TripsCardIcon tripsCardIcon) {
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        Icon icon;
        Intrinsics.checkNotNullParameter(tripsCardIcon, "<this>");
        TripsCardIcon.Icon icon2 = tripsCardIcon.getIcon();
        TripsAction tripsAction = null;
        C62959d c62959dM195969j = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null);
        C24460r c24460r = C24460r.f87075a;
        TripsCardIcon.Action action = tripsCardIcon.getAction();
        if (action != null && (tripsActionOrActionContainerAction = action.getTripsActionOrActionContainerAction()) != null) {
            tripsAction = tripsActionOrActionContainerAction.getTripsAction();
        }
        return new TripsIconVM(c62959dM195969j, c24460r.m72254a(tripsAction), tripsCardIcon.getLabel(), null, 8, null);
    }
}
