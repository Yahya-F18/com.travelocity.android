package com.expedia.bookings.itin.utils.navigation;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.itin.confirmation.utils.CheckoutHotelUpsellData;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Intentable.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015J^\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H&¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/IntentableItinConfirmation;", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinConfirmationType", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "itinIdentifierGsonParser", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "itinErrorId", "", "totalPrice", "isBookingFlipped", "", "orderId", "tripId", "checkoutHotelUpsellData", "Lcom/expedia/bookings/itin/confirmation/utils/CheckoutHotelUpsellData;", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IntentableItinConfirmation {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @NotNull
    public static final String ITIN_BOOKING_FLIPPED = "BOOKING_FLIPPED";

    @NotNull
    public static final String ITIN_CONFIRMATION_TYPE = "ITIN_CONFIRMATION_TYPE";

    @NotNull
    public static final String ITIN_ERROR_ID = "ITIN_ERROR_ID";

    @NotNull
    public static final String ITIN_HOTEL_UPSELL_DATA = "HOTEL_UPSELL_DATA";

    @NotNull
    public static final String ITIN_IDENTIFIER = "ITIN_IDENTIFIER";

    @NotNull
    public static final String ITIN_ORDER_ID = "ORDER_ID";

    @NotNull
    public static final String ITIN_TOTAL_PRICE = "TOTAL_PRICE";

    @NotNull
    public static final String ITIN_TRIP_ID = "TRIP_ID";

    /* compiled from: Intentable.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/IntentableItinConfirmation$Companion;", "", "<init>", "()V", "ITIN_IDENTIFIER", "", "ITIN_CONFIRMATION_TYPE", "ITIN_ERROR_ID", "ITIN_TOTAL_PRICE", "ITIN_BOOKING_FLIPPED", "ITIN_ORDER_ID", "ITIN_TRIP_ID", "ITIN_HOTEL_UPSELL_DATA", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String ITIN_BOOKING_FLIPPED = "BOOKING_FLIPPED";

        @NotNull
        public static final String ITIN_CONFIRMATION_TYPE = "ITIN_CONFIRMATION_TYPE";

        @NotNull
        public static final String ITIN_ERROR_ID = "ITIN_ERROR_ID";

        @NotNull
        public static final String ITIN_HOTEL_UPSELL_DATA = "HOTEL_UPSELL_DATA";

        @NotNull
        public static final String ITIN_IDENTIFIER = "ITIN_IDENTIFIER";

        @NotNull
        public static final String ITIN_ORDER_ID = "ORDER_ID";

        @NotNull
        public static final String ITIN_TOTAL_PRICE = "TOTAL_PRICE";

        @NotNull
        public static final String ITIN_TRIP_ID = "TRIP_ID";

        private Companion() {
        }
    }

    /* compiled from: Intentable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Intent createIntent$default(IntentableItinConfirmation intentableItinConfirmation, Context context, ItinIdentifier itinIdentifier, ItinConfirmationType itinConfirmationType, ItinIdentifierGsonParserInterface itinIdentifierGsonParserInterface, String str, String str2, boolean z14, String str3, String str4, CheckoutHotelUpsellData checkoutHotelUpsellData, int i14, Object obj) {
            if (obj == null) {
                return intentableItinConfirmation.createIntent(context, itinIdentifier, itinConfirmationType, itinIdentifierGsonParserInterface, str, (i14 & 32) != 0 ? null : str2, z14, str3, str4, checkoutHotelUpsellData);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createIntent");
        }
    }

    @NotNull
    Intent createIntent(@NotNull Context context, @NotNull ItinIdentifier itinIdentifier, @NotNull ItinConfirmationType itinConfirmationType, @NotNull ItinIdentifierGsonParserInterface itinIdentifierGsonParser, String itinErrorId, String totalPrice, boolean isBookingFlipped, @NotNull String orderId, @NotNull String tripId, @NotNull CheckoutHotelUpsellData checkoutHotelUpsellData);
}
