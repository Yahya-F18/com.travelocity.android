package d42;

import as.FlightsSeatCellFragment;
import as.FlightsSeatMapGridDetailsFragment;
import as.FlightsSeatMapRowFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatDetailsMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Las/b5;", "", "seatKey", "Las/g3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Las/b5;Ljava/lang/String;)Las/g3;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d42.d */
/* loaded from: classes19.dex */
public final class C21256d {
    /* renamed from: a */
    public static final FlightsSeatCellFragment m62409a(@NotNull FlightsSeatMapGridDetailsFragment flightsSeatMapGridDetailsFragment, @NotNull String seatKey) {
        FlightsSeatMapRowFragment.SeatMapRowSeat seatMapRowSeat;
        Intrinsics.checkNotNullParameter(flightsSeatMapGridDetailsFragment, "<this>");
        Intrinsics.checkNotNullParameter(seatKey, "seatKey");
        List listSplit$default = StringsKt.split$default(seatKey, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null);
        String str = (String) CollectionsKt.m123365x0(listSplit$default, 0);
        int i14 = str != null ? Integer.parseInt(str) : 0;
        String str2 = (String) CollectionsKt.m123365x0(listSplit$default, 1);
        int i15 = str2 != null ? Integer.parseInt(str2) : 0;
        List<FlightsSeatMapRowFragment.SeatMapRowSeat> listM24427a = flightsSeatMapGridDetailsFragment.m24327b().get(i14).getFlightsSeatMapRowFragment().m24427a();
        if (listM24427a == null || (seatMapRowSeat = (FlightsSeatMapRowFragment.SeatMapRowSeat) CollectionsKt.m123365x0(listM24427a, i15)) == null) {
            return null;
        }
        return seatMapRowSeat.getFlightsSeatCellFragment();
    }
}
