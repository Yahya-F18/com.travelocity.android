package com.expedia.bookings.mia;

import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingScreenTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J6\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/mia/MerchandisingScreenTracking;", "", "trackTermsLinkClick", "", "listingType", "", CarSearchUrlQueryParams.PARAM_MICID, "trackListingPageLoad", "trackListingClick", "oneBasedPosition", "", "rfrrId", CarConstants.KEY_LINE_OF_BUSINESS, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface MerchandisingScreenTracking {

    /* compiled from: MerchandisingScreenTrackingImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackListingClick$default(MerchandisingScreenTracking merchandisingScreenTracking, int i14, String str, String str2, String str3, String str4, int i15, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackListingClick");
            }
            if ((i15 & 4) != 0) {
                str2 = null;
            }
            merchandisingScreenTracking.trackListingClick(i14, str, str2, str3, str4);
        }
    }

    void trackListingClick(int oneBasedPosition, String rfrrId, String lineOfBusiness, @NotNull String listingType, @NotNull String mcicid);

    void trackListingPageLoad(@NotNull String listingType, @NotNull String mcicid);

    void trackTermsLinkClick(@NotNull String listingType, @NotNull String mcicid);
}
