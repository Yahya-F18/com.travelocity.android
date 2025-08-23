package com.expedia.hotels.deeplink;

import android.content.Intent;
import com.expedia.bookings.deeplink.HotelDeepLink;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelIntentBuilder.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J@\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006H&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\fH&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/hotels/deeplink/HotelIntentBuilder;", "", UrlParamsAndKeys.originKey, "deepLink", "Lcom/expedia/bookings/deeplink/HotelDeepLink;", "fromDeepLink", "", "openSeachFormWizard", "skipSearchFormOnBack", Constants.SAVE_PREVIOUS_HOTEL_PAGE, "showCloseIconOnToolbar", "build", "Landroid/content/Intent;", "buildEmptyHotel", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface HotelIntentBuilder {

    /* compiled from: HotelIntentBuilder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ HotelIntentBuilder from$default(HotelIntentBuilder hotelIntentBuilder, HotelDeepLink hotelDeepLink, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: from");
            }
            if ((i14 & 4) != 0) {
                z15 = false;
            }
            if ((i14 & 8) != 0) {
                z16 = false;
            }
            if ((i14 & 16) != 0) {
                z17 = false;
            }
            if ((i14 & 32) != 0) {
                z18 = false;
            }
            return hotelIntentBuilder.from(hotelDeepLink, z14, z15, z16, z17, z18);
        }
    }

    @NotNull
    Intent build();

    @NotNull
    Intent buildEmptyHotel();

    @NotNull
    HotelIntentBuilder from(@NotNull HotelDeepLink deepLink, boolean fromDeepLink, boolean openSeachFormWizard, boolean skipSearchFormOnBack, boolean savePreviousHotelPage, boolean showCloseIconOnToolbar);
}
