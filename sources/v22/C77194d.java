package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAncillaryErrorMessage;
import p714wr.EGDSStylizedTextFragment;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import u22.BaggageErrorStateData;

/* compiled from: AndroidFlightsAncillarySummaryLoadingData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lro/b$i;", "Lu22/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lro/b$i;)Lu22/b0;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.d */
/* loaded from: classes19.dex */
public final class C77194d {
    @NotNull
    /* renamed from: a */
    public static final BaggageErrorStateData m242366a(@NotNull AndroidFlightsAncillarySummaryLoadingQuery.ErrorMessage errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "<this>");
        EGDSStylizedTextFragment eGDSStylizedTextFragment = errorMessage.getFlightsAncillaryErrorMessage().getMessage().getEGDSStylizedTextFragment();
        FlightsAncillaryErrorMessage.Heading heading = errorMessage.getFlightsAncillaryErrorMessage().getHeading();
        return new BaggageErrorStateData(heading != null ? heading.getEGDSStylizedTextFragment() : null, eGDSStylizedTextFragment, errorMessage.getFlightsAncillaryErrorMessage().getAccessibilityMessage(), errorMessage.getFlightsAncillaryErrorMessage().getId(), errorMessage.getFlightsAncillaryErrorMessage().m140203b());
    }
}
