package com.expedia.hotels.utils;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.services.LocalDateTypeAdapter;
import com.expedia.bookings.services.ShoppingSearchCriteriaInputAdapter;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.Strings;
import com.expedia.cars.utils.Navigation;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.extensions.DoubleExtensionsKt;
import com.expedia.p125lx.common.MapConstants;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: HotelsV2DataUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelsV2DataUtil;", "", "<init>", "()V", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelsV2DataUtil {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: HotelsV2DataUtil.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/hotels/utils/HotelsV2DataUtil$Companion;", "", "<init>", "()V", "", "hotelSearchParamsJSON", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getHotelV2SearchParamsFromJSON", "(Ljava/lang/String;)Lcom/expedia/bookings/data/hotels/HotelSearchParams;", Navigation.CAR_SEARCH_PARAMS, "searchParamsToJson", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)Ljava/lang/String;", "Lcom/google/gson/e;", "generateGson", "()Lcom/google/gson/e;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", Constants.HOTEL_FILTER_HOTEL_NAME, "getHotelFavouriteContentDescription", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Ljava/lang/String;)Ljava/lang/String;", "", "hotelStarRating", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "getHotelRatingContentDescription", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;DLcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)Ljava/lang/String;", "getHotelDetailRatingContentDescription", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final C19427e generateGson() {
            C19427e c19427eM53935c = new C19428f().m53937e(LocalDate.class, new LocalDateTypeAdapter("yyyy-MM-dd")).m53937e(ShoppingSearchCriteriaInput.class, new ShoppingSearchCriteriaInputAdapter()).m53935c();
            Intrinsics.checkNotNullExpressionValue(c19427eM53935c, "create(...)");
            return c19427eM53935c;
        }

        @NotNull
        public final String getHotelDetailRatingContentDescription(@NotNull StringSource stringSource, double hotelStarRating, @NotNull IPOSInfoProvider posInfoProvider) {
            CharSequence hotelRatingContentDescription;
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
            if (hotelStarRating <= MapConstants.DEFAULT_COORDINATE) {
                return "";
            }
            if (posInfoProvider.shouldShowCircleForRatings()) {
                hotelRatingContentDescription = getHotelRatingContentDescription(stringSource, hotelStarRating, posInfoProvider);
            } else {
                hotelRatingContentDescription = stringSource.template(C15181R.plurals.hotel_star_rating_max_rating_cont_desc_TEMPLATE, (int) hotelStarRating).put("rating", DoubleExtensionsKt.isWholeNumber(hotelStarRating) ? String.valueOf((int) hotelStarRating) : String.valueOf(hotelStarRating)).format();
            }
            return hotelRatingContentDescription.toString();
        }

        @NotNull
        public final String getHotelFavouriteContentDescription(@NotNull StringSource stringSource, @NotNull String hotelName) {
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            Intrinsics.checkNotNullParameter(hotelName, "hotelName");
            return stringSource.fetchWithPhrase(C15181R.string.hotel_favourite_button_content_desc_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("hotel_name", hotelName)));
        }

        @NotNull
        public final String getHotelRatingContentDescription(@NotNull StringSource stringSource, double hotelStarRating, @NotNull IPOSInfoProvider posInfoProvider) {
            Intrinsics.checkNotNullParameter(stringSource, "stringSource");
            Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
            if (hotelStarRating <= MapConstants.DEFAULT_COORDINATE) {
                return "";
            }
            boolean zShouldShowCircleForRatings = posInfoProvider.shouldShowCircleForRatings();
            int i14 = 0;
            if (!zShouldShowCircleForRatings) {
                int i15 = (int) hotelStarRating;
                return stringSource.formatWithPhrase(stringSource.fetchQuantityString(C15181R.plurals.hotel_star_rating_cont_desc_TEMPLATE, i15, new Object[0]), C41077t.m123590j(), C41076s.m123584f(TuplesKt.m122991a("rating", DoubleExtensionsKt.isWholeNumber(hotelStarRating) ? String.valueOf(i15) : String.valueOf(hotelStarRating)))).toString();
            }
            int i16 = (int) hotelStarRating;
            if (i16 == 1) {
                i14 = C15181R.string.star_circle_rating_one_cont_desc;
            } else if (i16 == 2) {
                i14 = C15181R.string.star_circle_rating_two_cont_desc;
            } else if (i16 == 3) {
                i14 = C15181R.string.star_circle_rating_three_cont_desc;
            } else if (i16 == 4) {
                i14 = C15181R.string.star_circle_rating_four_cont_desc;
            } else if (i16 == 5) {
                i14 = C15181R.string.star_circle_rating_five_cont_desc;
            }
            return stringSource.fetch(i14);
        }

        public final HotelSearchParams getHotelV2SearchParamsFromJSON(@NotNull String hotelSearchParamsJSON) {
            Intrinsics.checkNotNullParameter(hotelSearchParamsJSON, "hotelSearchParamsJSON");
            C19427e c19427eGenerateGson = generateGson();
            if (!Strings.isNotEmpty(hotelSearchParamsJSON)) {
                return null;
            }
            try {
                return (HotelSearchParams) c19427eGenerateGson.m53906l(hotelSearchParamsJSON, HotelSearchParams.class);
            } catch (JsonSyntaxException unused) {
                throw new UnsupportedOperationException();
            }
        }

        public final String searchParamsToJson(@NotNull HotelSearchParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            try {
                return generateGson().m53917x(params);
            } catch (JsonIOException unused) {
                return null;
            }
        }

        private Companion() {
        }
    }
}
