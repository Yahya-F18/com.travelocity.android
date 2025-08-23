package com.expedia.bookings.services;

import com.expedia.bookings.deeplink.PackageDeepLink;
import com.expedia.bookings.deeplink.PackageSearchProduct;
import com.expedia.bookings.extensions.StringExtensionsKt;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.google.gson.AbstractC19433k;
import com.google.gson.C19430h;
import com.google.gson.C19435m;
import com.google.gson.InterfaceC19431i;
import com.google.gson.InterfaceC19432j;
import com.google.gson.InterfaceC19438p;
import com.google.gson.InterfaceC19439q;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageDeepLinkTypeAdapter.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/services/PackageDeepLinkTypeAdapter;", "Lcom/google/gson/q;", "Lcom/expedia/bookings/deeplink/PackageDeepLink;", "Lcom/google/gson/j;", "<init>", "()V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "Lcom/google/gson/p;", "context", "Lcom/google/gson/k;", "serialize", "(Lcom/expedia/bookings/deeplink/PackageDeepLink;Ljava/lang/reflect/Type;Lcom/google/gson/p;)Lcom/google/gson/k;", TypeaheadConstants.RESPONSE_FORMAT, "typeOfT", "Lcom/google/gson/i;", "deserialize", "(Lcom/google/gson/k;Ljava/lang/reflect/Type;Lcom/google/gson/i;)Lcom/expedia/bookings/deeplink/PackageDeepLink;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PackageDeepLinkTypeAdapter implements InterfaceC19439q<PackageDeepLink>, InterfaceC19432j<PackageDeepLink> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.InterfaceC19432j
    @NotNull
    public PackageDeepLink deserialize(AbstractC19433k json, Type typeOfT, InterfaceC19431i context) {
        PackageDeepLink packageDeepLink = new PackageDeepLink();
        if (json != null) {
            C19435m c19435m = (C19435m) json;
            if (c19435m.m53969H("origin")) {
                packageDeepLink.setOrigin(c19435m.m53965D("origin").mo53949o());
            }
            if (c19435m.m53969H("destination")) {
                packageDeepLink.setDestination(c19435m.m53965D("destination").mo53949o());
            }
            int i14 = 1;
            if (c19435m.m53969H("startDate")) {
                String strMo53949o = c19435m.m53965D("startDate").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o, "getAsString(...)");
                packageDeepLink.setStartDate(StringExtensionsKt.toLocalDate$default(strMo53949o, null, 1, null));
            }
            if (c19435m.m53969H("endDate")) {
                String strMo53949o2 = c19435m.m53965D("endDate").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o2, "getAsString(...)");
                packageDeepLink.setEndDate(StringExtensionsKt.toLocalDate$default(strMo53949o2, null, 1, null));
            }
            if (c19435m.m53969H("checkInDate")) {
                String strMo53949o3 = c19435m.m53965D("checkInDate").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o3, "getAsString(...)");
                packageDeepLink.setHotelCheckInDate(StringExtensionsKt.toLocalDate$default(strMo53949o3, null, 1, null));
            }
            if (c19435m.m53969H("checkOutDate")) {
                String strMo53949o4 = c19435m.m53965D("checkOutDate").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o4, "getAsString(...)");
                packageDeepLink.setHotelCheckOutDate(StringExtensionsKt.toLocalDate$default(strMo53949o4, null, 1, null));
            }
            if (c19435m.m53969H("flightCabinClass")) {
                packageDeepLink.setFlightCabinClass(c19435m.m53965D("flightCabinClass").mo53949o());
            }
            if (c19435m.m53969H("sortOrder")) {
                packageDeepLink.setSortOrder(c19435m.m53965D("sortOrder").mo53949o());
            }
            if (c19435m.m53969H("partialStay")) {
                packageDeepLink.setPartialStay(Boolean.valueOf(c19435m.m53965D("partialStay").mo53945b()));
            }
            if (c19435m.m53969H("infantSeatingInLap")) {
                packageDeepLink.setInfantSeatingInLap(Boolean.valueOf(c19435m.m53965D("infantSeatingInLap").mo53945b()));
            }
            if (c19435m.m53969H("hotelId")) {
                packageDeepLink.setHotelId(c19435m.m53965D("hotelId").mo53949o());
            }
            if (c19435m.m53969H("misID")) {
                packageDeepLink.setMisID(c19435m.m53965D("misID").mo53949o());
            }
            if (c19435m.m53969H("packageType")) {
                packageDeepLink.setPackageType(c19435m.m53965D("packageType").mo53949o());
            }
            if (c19435m.m53969H("mipt")) {
                packageDeepLink.setMultiItemPriceToken(c19435m.m53965D("mipt").mo53949o());
            }
            if (c19435m.m53969H("pinnedHotelId")) {
                packageDeepLink.setPinnedHotelId(c19435m.m53965D("pinnedHotelId").mo53949o());
            }
            if (c19435m.m53969H("searchProduct")) {
                PackageSearchProduct.Companion companion = PackageSearchProduct.INSTANCE;
                String strMo53949o5 = c19435m.m53965D("searchProduct").mo53949o();
                Intrinsics.checkNotNullExpressionValue(strMo53949o5, "getAsString(...)");
                packageDeepLink.setSearchProduct(companion.fromValue(strMo53949o5));
            }
            if (c19435m.m53969H("pageId")) {
                packageDeepLink.setLegNumber(c19435m.m53965D("pageId").mo53946i());
            }
            if (c19435m.m53969H(UrlParamsAndKeys.jcidParam)) {
                packageDeepLink.setJourneysContinuationId(c19435m.m53965D(UrlParamsAndKeys.jcidParam).mo53949o());
            }
            if (c19435m.m53969H("starRating")) {
                ArrayList arrayList = new ArrayList();
                C19430h c19430hM53966E = c19435m.m53966E("starRating");
                Intrinsics.m123812g(c19430hM53966E);
                Iterator<AbstractC19433k> it = c19430hM53966E.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(it.next().mo53946i()));
                }
                packageDeepLink.setHotelStarRating(arrayList);
            }
            if (c19435m.m53969H("multiRoomAdults")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C19435m c19435mM53967F = c19435m.m53967F("multiRoomAdults");
                int size = c19435mM53967F.size();
                if (1 <= size) {
                    while (true) {
                        linkedHashMap.put(Integer.valueOf(i14), Integer.valueOf(c19435mM53967F.m53965D(String.valueOf(i14)).mo53946i()));
                        if (i14 == size) {
                            break;
                        }
                        i14++;
                    }
                }
                packageDeepLink.setMultiRoomAdults(linkedHashMap);
            }
            if (c19435m.m53969H("multiRoomChildren")) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                C19435m c19435mM53967F2 = c19435m.m53967F("multiRoomChildren");
                for (String str : c19435mM53967F2.m53970J()) {
                    ArrayList arrayList2 = new ArrayList();
                    C19430h c19430hM53966E2 = c19435mM53967F2.m53966E(str.toString());
                    if (c19430hM53966E2 != null) {
                        Iterator<AbstractC19433k> it4 = c19430hM53966E2.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(Integer.valueOf(it4.next().mo53946i()));
                        }
                    }
                    Intrinsics.m123812g(str);
                    linkedHashMap2.put(Integer.valueOf(Integer.parseInt(str)), arrayList2);
                }
                packageDeepLink.setMultiRoomChildren(linkedHashMap2);
            }
            if (c19435m.m53969H("hotelBrand")) {
                ArrayList arrayList3 = new ArrayList();
                C19430h c19430hM53966E3 = c19435m.m53966E("hotelBrand");
                Intrinsics.m123812g(c19430hM53966E3);
                Iterator<AbstractC19433k> it5 = c19430hM53966E3.iterator();
                while (it5.hasNext()) {
                    String strMo53949o6 = it5.next().mo53949o();
                    Intrinsics.checkNotNullExpressionValue(strMo53949o6, "getAsString(...)");
                    arrayList3.add(strMo53949o6);
                }
                packageDeepLink.setHotelBrand(arrayList3);
            }
        }
        return packageDeepLink;
    }

    @Override // com.google.gson.InterfaceC19439q
    @NotNull
    public AbstractC19433k serialize(@NotNull PackageDeepLink src, Type typeOfSrc, InterfaceC19438p context) {
        Intrinsics.checkNotNullParameter(src, "src");
        C19435m c19435m = new C19435m();
        if (src.getOrigin() != null) {
            c19435m.m53962A("origin", src.getOrigin());
        }
        if (src.getDestination() != null) {
            c19435m.m53962A("destination", src.getDestination());
        }
        if (src.getStartDate() != null) {
            c19435m.m53962A("startDate", String.valueOf(src.getStartDate()));
        }
        if (src.getEndDate() != null) {
            c19435m.m53962A("endDate", String.valueOf(src.getEndDate()));
        }
        if (src.getHotelCheckInDate() != null) {
            c19435m.m53962A("checkInDate", String.valueOf(src.getHotelCheckInDate()));
        }
        if (src.getHotelCheckOutDate() != null) {
            c19435m.m53962A("checkOutDate", String.valueOf(src.getHotelCheckOutDate()));
        }
        if (src.getFlightCabinClass() != null) {
            c19435m.m53962A("flightCabinClass", src.getFlightCabinClass());
        }
        if (src.getSortOrder() != null) {
            c19435m.m53962A("sortOrder", src.getSortOrder());
        }
        if (src.getPartialStay() != null) {
            c19435m.m53973v("partialStay", src.getPartialStay());
        }
        if (src.getInfantSeatingInLap() != null) {
            c19435m.m53973v("infantSeatingInLap", src.getInfantSeatingInLap());
        }
        String hotelId = src.getHotelId();
        if (hotelId != null) {
            c19435m.m53962A("hotelId", hotelId);
        }
        String misID = src.getMisID();
        if (misID != null) {
            c19435m.m53962A("misID", misID);
        }
        c19435m.m53962A("packageType", src.getPackageType());
        c19435m.m53962A("mipt", src.getMultiItemPriceToken());
        c19435m.m53962A("pinnedHotelId", src.getPinnedHotelId());
        PackageSearchProduct searchProduct = src.getSearchProduct();
        c19435m.m53962A("searchProduct", searchProduct != null ? searchProduct.name() : null);
        c19435m.m53975y("pageId", Integer.valueOf(src.getLegNumber()));
        c19435m.m53962A(UrlParamsAndKeys.jcidParam, src.getJourneysContinuationId());
        C19435m c19435m2 = new C19435m();
        for (Map.Entry<Integer, Integer> entry : src.getMultiRoomAdults().entrySet()) {
            c19435m2.m53962A(String.valueOf(entry.getKey().intValue()), String.valueOf(entry.getValue().intValue()));
        }
        c19435m.m53972u("multiRoomAdults", c19435m2);
        C19435m c19435m3 = new C19435m();
        for (Map.Entry<Integer, List<Integer>> entry2 : src.getMultiRoomChildren().entrySet()) {
            int iIntValue = entry2.getKey().intValue();
            List<Integer> value = entry2.getValue();
            C19430h c19430h = new C19430h();
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                c19430h.m53951v(Integer.valueOf(((Number) it.next()).intValue()));
            }
            c19435m3.m53972u(String.valueOf(iIntValue), c19430h);
        }
        c19435m.m53972u("multiRoomChildren", c19435m3);
        C19430h c19430h2 = new C19430h();
        Iterator<T> it4 = src.getHotelStarRating().iterator();
        while (it4.hasNext()) {
            c19430h2.m53951v(Integer.valueOf(((Number) it4.next()).intValue()));
        }
        c19435m.m53972u("starRating", c19430h2);
        C19430h c19430h3 = new C19430h();
        Iterator<T> it5 = src.getHotelBrand().iterator();
        while (it5.hasNext()) {
            c19430h3.m53952w((String) it5.next());
        }
        c19435m.m53972u("hotelBrand", c19430h3);
        return c19435m;
    }
}
