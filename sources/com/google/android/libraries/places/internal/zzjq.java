package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nm3.AbstractC55510m0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzjq {
    private static final AbstractC55510m0 zza = AbstractC55510m0.m172914a().m172937f(Place.Field.ADDRESS, "formatted_address").m172937f(Place.Field.ADDRESS_COMPONENTS, "address_components").m172937f(Place.Field.BUSINESS_STATUS, "business_status").m172937f(Place.Field.CURBSIDE_PICKUP, "curbside_pickup").m172937f(Place.Field.CURRENT_OPENING_HOURS, "current_opening_hours").m172937f(Place.Field.DELIVERY, "delivery").m172937f(Place.Field.DINE_IN, "dine_in").m172937f(Place.Field.DISPLAY_NAME, "name").m172937f(Place.Field.EDITORIAL_SUMMARY, "editorial_summary").m172937f(Place.Field.FORMATTED_ADDRESS, "formatted_address").m172937f(Place.Field.ICON_BACKGROUND_COLOR, "icon_background_color").m172937f(Place.Field.ICON_MASK_URL, "icon_mask_base_uri").m172937f(Place.Field.ICON_URL, "icon_mask_base_uri").m172937f(Place.Field.ID, "place_id").m172937f(Place.Field.INTERNATIONAL_PHONE_NUMBER, "international_phone_number").m172937f(Place.Field.LAT_LNG, "geometry/location").m172937f(Place.Field.LOCATION, "geometry/location").m172937f(Place.Field.NAME, "name").m172937f(Place.Field.OPENING_HOURS, "opening_hours").m172937f(Place.Field.PHONE_NUMBER, "international_phone_number").m172937f(Place.Field.PHOTO_METADATAS, "photos").m172937f(Place.Field.PLUS_CODE, PlaceTypes.PLUS_CODE).m172937f(Place.Field.PRICE_LEVEL, "price_level").m172937f(Place.Field.RATING, "rating").m172937f(Place.Field.RESERVABLE, "reservable").m172937f(Place.Field.SECONDARY_OPENING_HOURS, "secondary_opening_hours").m172937f(Place.Field.SERVES_BEER, "serves_beer").m172937f(Place.Field.SERVES_BREAKFAST, "serves_breakfast").m172937f(Place.Field.SERVES_BRUNCH, "serves_brunch").m172937f(Place.Field.SERVES_DINNER, "serves_dinner").m172937f(Place.Field.SERVES_LUNCH, "serves_lunch").m172937f(Place.Field.SERVES_VEGETARIAN_FOOD, "serves_vegetarian_food").m172937f(Place.Field.SERVES_WINE, "serves_wine").m172937f(Place.Field.TAKEOUT, "takeout").m172937f(Place.Field.TYPES, "types").m172937f(Place.Field.USER_RATINGS_TOTAL, "user_ratings_total").m172937f(Place.Field.USER_RATING_COUNT, "user_ratings_total").m172937f(Place.Field.UTC_OFFSET, "utc_offset").m172937f(Place.Field.VIEWPORT, "geometry/viewport").m172937f(Place.Field.WEBSITE_URI, "website").m172937f(Place.Field.WHEELCHAIR_ACCESSIBLE_ENTRANCE, "wheelchair_accessible_entrance").m172934c();

    public static List zza(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) zza.get((Place.Field) it.next());
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static String zzb(List list) {
        StringBuilder sb4 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) zza.get((Place.Field) it.next());
            if (!TextUtils.isEmpty(str)) {
                if (sb4.length() > 0) {
                    sb4.append(",");
                }
                sb4.append(str);
            }
        }
        return sb4.toString();
    }
}
