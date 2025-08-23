package com.expedia.destination.utils;

import com.expedia.bookings.services.destination.DestinationTravelGuideQueryParams;
import kotlin.Metadata;
import md0.TravelGuidePageContextInput;
import md0.bm2;
import md0.uf0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Constants.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\b\u001a\u00020\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"PLACEMENT_ID", "", "CONFIGURATION_ID", "PAGE_ID", "STAR_RATING_4", "STAR_RATING_5", "GUEST_RATING_VERY_GOOD", "EMPTY_STRING_TEMPLATE", "getTravelGuideHomeQueryParams", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideQueryParams;", "destination_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ConstantsKt {

    @NotNull
    public static final String CONFIGURATION_ID = "94B1AAD4-A13F-4A28-BA7F-87FC9096E673";

    @NotNull
    public static final String EMPTY_STRING_TEMPLATE = "";

    @NotNull
    public static final String GUEST_RATING_VERY_GOOD = "urn:expediagroup:taxonomies:filters:#c473c901-f014-4e1f-b889-b2cf5308c8de";

    @NotNull
    public static final String PAGE_ID = "TravelGuide";

    @NotNull
    public static final String PLACEMENT_ID = "119";

    @NotNull
    public static final String STAR_RATING_4 = "urn:expediagroup:taxonomies:filters:#2a1e6e20-2842-4212-b8e3-2902628e3410";

    @NotNull
    public static final String STAR_RATING_5 = "urn:expediagroup:taxonomies:filters:#46f214c7-2e76-4fc0-b87d-218edae048bb";

    @NotNull
    public static final DestinationTravelGuideQueryParams getTravelGuideHomeQueryParams() {
        return new DestinationTravelGuideQueryParams(uf0.f202204g, new TravelGuidePageContextInput(bm2.f188622h, null, 2, null));
    }
}
