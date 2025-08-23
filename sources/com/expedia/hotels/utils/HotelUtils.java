package com.expedia.hotels.utils;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.hotels.C15181R;
import java.text.NumberFormat;

/* loaded from: classes5.dex */
public class HotelUtils {
    public static String formatDistance(StringSource stringSource, int i14, PointOfSaleSource pointOfSaleSource) {
        PointOfSaleId pointOfSaleId = pointOfSaleSource.getPointOfSale().getPointOfSaleId();
        PointOfSaleId pointOfSaleId2 = PointOfSaleId.UNITED_STATES;
        int i15 = pointOfSaleId == pointOfSaleId2 ? C15181R.string.unit_miles : C15181R.string.unit_kilometers;
        double d14 = pointOfSaleSource.getPointOfSale().getPointOfSaleId() == pointOfSaleId2 ? i14 * 6.21371192E-4d : i14 / 1000;
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(1);
        numberFormat.setMinimumFractionDigits(0);
        return stringSource.fetchWithFormat(C15181R.string.distance_template_short, numberFormat.format(d14), stringSource.fetch(i15));
    }

    public static String formatDistanceForNearby(StringSource stringSource, Hotel hotel) {
        boolean zIsDistanceUnitInMiles = hotel.isDistanceUnitInMiles();
        double proximityDistance = hotel.getProximityDistance();
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(1);
        numberFormat.setMinimumFractionDigits(0);
        return stringSource.fetchWithFormat(C15181R.string.distance_template_short, numberFormat.format(proximityDistance), stringSource.fetch(zIsDistanceUnitInMiles ? C15181R.string.unit_miles : C15181R.string.unit_kilometers));
    }

    public static String formattedReviewCount(int i14) {
        return NumberFormat.getInstance().format(i14);
    }
}
