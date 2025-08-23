package com.google.android.libraries.places.internal;

import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import com.google.android.libraries.places.api.model.Place;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nm3.AbstractC55510m0;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzhp {
    private static final AbstractC55510m0 zza = AbstractC55510m0.m172914a().m172937f(Place.Field.ACCESSIBILITY_OPTIONS, "accessibilityOptions").m172937f(Place.Field.ADDRESS, "formattedAddress").m172937f(Place.Field.ADDRESS_COMPONENTS, "addressComponents").m172937f(Place.Field.ADR_FORMAT_ADDRESS, "adrFormatAddress").m172937f(Place.Field.ALLOWS_DOGS, "allowsDogs").m172937f(Place.Field.BUSINESS_STATUS, "businessStatus").m172937f(Place.Field.CURBSIDE_PICKUP, "curbsidePickup").m172937f(Place.Field.CURRENT_OPENING_HOURS, "currentOpeningHours").m172937f(Place.Field.CURRENT_SECONDARY_OPENING_HOURS, "currentSecondaryOpeningHours").m172937f(Place.Field.DELIVERY, "delivery").m172937f(Place.Field.DINE_IN, "dineIn").m172937f(Place.Field.DISPLAY_NAME, TabElement.JSON_PROPERTY_DISPLAY_NAME).m172937f(Place.Field.EDITORIAL_SUMMARY, "editorialSummary").m172937f(Place.Field.EV_CHARGE_OPTIONS, "evChargeOptions").m172937f(Place.Field.FORMATTED_ADDRESS, "formattedAddress").m172937f(Place.Field.FUEL_OPTIONS, "fuelOptions").m172937f(Place.Field.GOOD_FOR_CHILDREN, "goodForChildren").m172937f(Place.Field.GOOD_FOR_GROUPS, "goodForGroups").m172937f(Place.Field.GOOD_FOR_WATCHING_SPORTS, "goodForWatchingSports").m172937f(Place.Field.GOOGLE_MAPS_URI, "googleMapsUri").m172937f(Place.Field.ICON_BACKGROUND_COLOR, "iconBackgroundColor").m172937f(Place.Field.ICON_MASK_URL, "iconMaskBaseUri").m172937f(Place.Field.ICON_URL, "iconMaskBaseUri").m172937f(Place.Field.ID, "id").m172937f(Place.Field.INTERNATIONAL_PHONE_NUMBER, "internationalPhoneNumber").m172937f(Place.Field.LAT_LNG, "location").m172937f(Place.Field.LIVE_MUSIC, "liveMusic").m172937f(Place.Field.LOCATION, "location").m172937f(Place.Field.MENU_FOR_CHILDREN, "menuForChildren").m172937f(Place.Field.NAME, TabElement.JSON_PROPERTY_DISPLAY_NAME).m172937f(Place.Field.NATIONAL_PHONE_NUMBER, "nationalPhoneNumber").m172937f(Place.Field.OPENING_HOURS, "regularOpeningHours").m172937f(Place.Field.OUTDOOR_SEATING, "outdoorSeating").m172937f(Place.Field.PARKING_OPTIONS, "parkingOptions").m172937f(Place.Field.PAYMENT_OPTIONS, "paymentOptions").m172937f(Place.Field.PHONE_NUMBER, "internationalPhoneNumber").m172937f(Place.Field.PHOTO_METADATAS, "photos").m172937f(Place.Field.PLUS_CODE, "plusCode").m172937f(Place.Field.PRICE_LEVEL, "priceLevel").m172937f(Place.Field.PRIMARY_TYPE, "primaryType").m172937f(Place.Field.PRIMARY_TYPE_DISPLAY_NAME, "primaryTypeDisplayName").m172937f(Place.Field.RATING, "rating").m172937f(Place.Field.RESERVABLE, "reservable").m172937f(Place.Field.RESOURCE_NAME, "name").m172937f(Place.Field.RESTROOM, "restroom").m172937f(Place.Field.REVIEWS, ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID).m172937f(Place.Field.SECONDARY_OPENING_HOURS, "regularSecondaryOpeningHours").m172937f(Place.Field.SERVES_BEER, "servesBeer").m172937f(Place.Field.SERVES_BREAKFAST, "servesBreakfast").m172937f(Place.Field.SERVES_BRUNCH, "servesBrunch").m172937f(Place.Field.SERVES_COCKTAILS, "servesCocktails").m172937f(Place.Field.SERVES_COFFEE, "servesCoffee").m172937f(Place.Field.SERVES_DESSERT, "servesDessert").m172937f(Place.Field.SERVES_DINNER, "servesDinner").m172937f(Place.Field.SERVES_LUNCH, "servesLunch").m172937f(Place.Field.SERVES_VEGETARIAN_FOOD, "servesVegetarianFood").m172937f(Place.Field.SERVES_WINE, "servesWine").m172937f(Place.Field.SHORT_FORMATTED_ADDRESS, "shortFormattedAddress").m172937f(Place.Field.SUB_DESTINATIONS, "subDestinations").m172937f(Place.Field.TAKEOUT, "takeout").m172937f(Place.Field.TYPES, "types").m172937f(Place.Field.USER_RATINGS_TOTAL, "userRatingCount").m172937f(Place.Field.USER_RATING_COUNT, "userRatingCount").m172937f(Place.Field.UTC_OFFSET, "utcOffsetMinutes").m172937f(Place.Field.VIEWPORT, "viewport").m172937f(Place.Field.WEBSITE_URI, "websiteUri").m172937f(Place.Field.WHEELCHAIR_ACCESSIBLE_ENTRANCE, "accessibilityOptions").m172934c();

    public static List zza(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) zza.get((Place.Field) it.next());
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
