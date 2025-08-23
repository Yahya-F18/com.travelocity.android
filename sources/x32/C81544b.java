package x32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cr.FlightsAncillaryBagUpdateMutation;
import ge.EgdsToast;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w32.AbstractC78813e;

/* compiled from: BagDetailsMutationMapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcr/c$b;", "Lw32/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcr/c$b;)Lw32/e;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x32.b */
/* loaded from: classes19.dex */
public final class C81544b {
    @NotNull
    /* renamed from: a */
    public static final AbstractC78813e m258219a(@NotNull FlightsAncillaryBagUpdateMutation.Data data) {
        String ancillaryId;
        EgdsToast egdsToast;
        Intrinsics.checkNotNullParameter(data, "<this>");
        FlightsAncillaryBagUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate = data.getFlightsAncillaryUpdate();
        String text = null;
        text = null;
        String error = flightsAncillaryUpdate != null ? flightsAncillaryUpdate.getError() : null;
        if (error != null && error.length() != 0) {
            FlightsAncillaryBagUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate2 = data.getFlightsAncillaryUpdate();
            String error2 = flightsAncillaryUpdate2 != null ? flightsAncillaryUpdate2.getError() : null;
            if (error2 == null) {
                error2 = "";
            }
            FlightsAncillaryBagUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate3 = data.getFlightsAncillaryUpdate();
            return new AbstractC78813e.Error(error2, flightsAncillaryUpdate3 != null ? flightsAncillaryUpdate3.m59928b() : null);
        }
        FlightsAncillaryBagUpdateMutation.FlightsAncillaryUpdate flightsAncillaryUpdate4 = data.getFlightsAncillaryUpdate();
        if (flightsAncillaryUpdate4 == null || (ancillaryId = flightsAncillaryUpdate4.getAncillaryId()) == null) {
            throw new IllegalStateException("Ancillary ID is null");
        }
        FlightsAncillaryBagUpdateMutation.SelectionToastMessage selectionToastMessage = data.getFlightsAncillaryUpdate().getSelectionToastMessage();
        if (selectionToastMessage != null && (egdsToast = selectionToastMessage.getEgdsToast()) != null) {
            text = egdsToast.getText();
        }
        return new AbstractC78813e.Success(ancillaryId, text);
    }
}
