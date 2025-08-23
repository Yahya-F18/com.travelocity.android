package d42;

import c42.AbstractC7507g;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p516pp.SeatDetailsUpdateMutation;

/* compiled from: SeatDetailsMutationMapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lpp/c$b;", "Lc42/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpp/c$b;)Lc42/g;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d42.f */
/* loaded from: classes19.dex */
public final class C21258f {
    @NotNull
    /* renamed from: a */
    public static final AbstractC7507g m62412a(@NotNull SeatDetailsUpdateMutation.Data data) {
        SeatDetailsUpdateMutation.SelectionToastMessage selectionToastMessage;
        Intrinsics.checkNotNullParameter(data, "<this>");
        SeatDetailsUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate = data.getFlightsAncillaryUpdate();
        String error = flightsAncillaryUpdate != null ? flightsAncillaryUpdate.getError() : null;
        if (error != null && error.length() != 0) {
            SeatDetailsUpdateMutation.SelectionToastMessage selectionToastMessage2 = data.getFlightsAncillaryUpdate().getSelectionToastMessage();
            return new AbstractC7507g.Error(selectionToastMessage2 != null ? selectionToastMessage2.getEgdsToast() : null, data.getFlightsAncillaryUpdate().m189804b());
        }
        SeatDetailsUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate2 = data.getFlightsAncillaryUpdate();
        String ancillaryId = flightsAncillaryUpdate2 != null ? flightsAncillaryUpdate2.getAncillaryId() : null;
        if (ancillaryId == null) {
            ancillaryId = "";
        }
        SeatDetailsUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate3 = data.getFlightsAncillaryUpdate();
        if (flightsAncillaryUpdate3 != null && (selectionToastMessage = flightsAncillaryUpdate3.getSelectionToastMessage()) != null) {
            egdsToast = selectionToastMessage.getEgdsToast();
        }
        return new AbstractC7507g.Success(ancillaryId, egdsToast);
    }
}
