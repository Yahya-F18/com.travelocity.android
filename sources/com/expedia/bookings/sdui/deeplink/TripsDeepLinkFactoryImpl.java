package com.expedia.bookings.sdui.deeplink;

import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.deeplink.DeepLinkConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDeepLinkFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/sdui/deeplink/TripsDeepLinkFactoryImpl;", "Lcom/expedia/bookings/sdui/deeplink/TripsDeepLinkFactory;", "<init>", "()V", "create", "Lcom/expedia/bookings/sdui/deeplink/TripsDeepLink;", "originalUrl", "Lokhttp3/HttpUrl;", "tripInviteIdFromQueryParams", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "url", "tripViewArgsByFolderIdQueryParam", "isLegacyManageTrip", "", "getBookingSearchView", "", "view", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsDeepLinkFactoryImpl implements TripsDeepLinkFactory {
    public static final int $stable = 0;

    @NotNull
    public static final TripsDeepLinkFactoryImpl INSTANCE = new TripsDeepLinkFactoryImpl();

    private TripsDeepLinkFactoryImpl() {
    }

    private final String getBookingSearchView(String view) {
        return Intrinsics.m123810e(view, "SEARCH_BY_ITINERARY_NUMBER") ? "SEARCH_BY_ITINERARY_NUMBER" : "SEARCH_BY_ITINERARY_NUMBER_AND_EMAIL";
    }

    private final boolean isLegacyManageTrip(HttpUrl url) {
        String strHost = url.host();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = strHost.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.m123810e(lowerCase, "managetrip")) {
            return true;
        }
        List<String> listPathSegments = url.pathSegments();
        if ((listPathSegments instanceof Collection) && listPathSegments.isEmpty()) {
            return false;
        }
        for (String str : listPathSegments) {
            Locale US2 = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US2, "US");
            String lowerCase2 = str.toLowerCase(US2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase2, "managetrip")) {
                return true;
            }
        }
        return false;
    }

    private final TripsViewArgs tripInviteIdFromQueryParams(HttpUrl url) {
        String strQueryParameter = url.queryParameter("inviteId");
        String strQueryParameter2 = url.queryParameter(DeepLinkConstants.TRIPS_PENDING_INVITE);
        return (strQueryParameter == null || StringsKt.m130339n0(strQueryParameter)) ? new TripsViewArgs.Trips((List) null, false, 3, (DefaultConstructorMarker) null) : new TripsViewArgs.Invite(strQueryParameter, strQueryParameter2 != null ? Boolean.parseBoolean(strQueryParameter2) : false);
    }

    private final TripsViewArgs tripViewArgsByFolderIdQueryParam(HttpUrl url) {
        String strQueryParameter = url.queryParameter(isLegacyManageTrip(url) ? "tripFolderId" : "folderId");
        return (strQueryParameter == null || StringsKt.m130339n0(strQueryParameter)) ? new TripsViewArgs.Trips((List) null, false, 3, (DefaultConstructorMarker) null) : new TripsViewArgs.Overview(strQueryParameter, (String) null, (List) null, false, (Map) null, 30, (DefaultConstructorMarker) null);
    }

    @Override // com.expedia.bookings.sdui.deeplink.TripsDeepLinkFactory
    @NotNull
    public TripsDeepLink create(@NotNull HttpUrl originalUrl) {
        String lowerCase;
        TripsViewArgs tripsViewArgsTripViewArgsByFolderIdQueryParam;
        TripsViewArgs filtered;
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        HttpUrl httpUrlRemoveLocaleSegmentFromVrboUrl = TripsDeepLinkHelperKt.removeLocaleSegmentFromVrboUrl(originalUrl);
        List<String> listPathSegments = httpUrlRemoveLocaleSegmentFromVrboUrl.pathSegments();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPathSegments) {
            if (!StringsKt.m130339n0((CharSequence) obj)) {
                arrayList.add(obj);
            }
        }
        String strHost = httpUrlRemoveLocaleSegmentFromVrboUrl.host();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase2 = strHost.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        String str = (String) CollectionsKt.firstOrNull(arrayList);
        if (str != null) {
            Intrinsics.checkNotNullExpressionValue(US, "US");
            lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (arrayList.size() >= 2 && Intrinsics.m123810e(CollectionsKt.m123365x0(arrayList, arrayList.size() - 2), "flight-add-ons")) {
            String str2 = (String) CollectionsKt.m123365x0(arrayList, 1);
            String str3 = (String) CollectionsKt.m123365x0(arrayList, 0);
            String str4 = str2 == null ? "" : str2;
            String str5 = str3 == null ? "" : str3;
            String strQueryParameter = httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("trip_vid");
            String str6 = strQueryParameter == null ? "" : strQueryParameter;
            String strQueryParameter2 = httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("pid");
            String str7 = strQueryParameter2 == null ? "" : strQueryParameter2;
            String strQueryParameter3 = httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("ln");
            tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.TripsModal(new TripsViewArgs.PostAncillary(str4, str5, str6, str7, strQueryParameter3 != null ? StringsKt.toIntOrNull(strQueryParameter3) : null, httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("ancillary")));
        } else if (httpUrlRemoveLocaleSegmentFromVrboUrl.pathSegments().contains("booking-search")) {
            tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.SearchBooking(getBookingSearchView(httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("view")));
        } else if (arrayList.contains("trips") && Intrinsics.m123810e(arrayList.get(arrayList.size() - 1), "invite")) {
            tripsViewArgsTripViewArgsByFolderIdQueryParam = tripInviteIdFromQueryParams(httpUrlRemoveLocaleSegmentFromVrboUrl);
        } else if (Intrinsics.m123810e(lowerCase2, "trips") || Intrinsics.m123810e(lowerCase2, "showtrips") || !Intrinsics.m123810e(lowerCase, "trips") || arrayList.size() == 1) {
            tripsViewArgsTripViewArgsByFolderIdQueryParam = tripViewArgsByFolderIdQueryParam(httpUrlRemoveLocaleSegmentFromVrboUrl);
        } else if (Intrinsics.m123810e(lowerCase, "trips") && Intrinsics.m123810e(CollectionsKt.m123365x0(arrayList, arrayList.size() - 1), "flight-add-ons")) {
            String strQueryParameter4 = httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("tripId");
            String str8 = strQueryParameter4 == null ? "" : strQueryParameter4;
            String str9 = (String) CollectionsKt.m123365x0(arrayList, 1);
            String str10 = str9 == null ? "" : str9;
            String strQueryParameter5 = httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("trip_vid");
            String str11 = strQueryParameter5 == null ? "" : strQueryParameter5;
            String strQueryParameter6 = httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("pid");
            String str12 = strQueryParameter6 == null ? "" : strQueryParameter6;
            String strQueryParameter7 = httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("ln");
            tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.TripsModal(new TripsViewArgs.PostAncillary(str8, str10, str11, str12, strQueryParameter7 != null ? StringsKt.toIntOrNull(strQueryParameter7) : null, httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("ancillary")));
        } else if (Intrinsics.m123810e(lowerCase, "trips") && Intrinsics.m123810e(arrayList.get(arrayList.size() - 1), BottomSheetElement.JSON_PROPERTY_IS_MODAL) && arrayList.size() > 4 && Intrinsics.m123810e(arrayList.get(4), "pricing-and-rewards")) {
            tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.TripsModal(new TripsViewArgs.PricingRewards((String) arrayList.get(1), (String) arrayList.get(3)));
        } else if (Intrinsics.m123810e(lowerCase, "trips") && Intrinsics.m123810e(arrayList.get(arrayList.size() - 1), BottomSheetElement.JSON_PROPERTY_IS_MODAL) && arrayList.size() > 2 && Intrinsics.m123810e(arrayList.get(2), "assist")) {
            tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.TripsModal(new TripsViewArgs.TripAssist((String) arrayList.get(1), httpUrlRemoveLocaleSegmentFromVrboUrl.getUrl()));
        } else {
            if (Intrinsics.m123810e(lowerCase, "trips") && Intrinsics.m123810e(arrayList.get(arrayList.size() - 1), BottomSheetElement.JSON_PROPERTY_IS_MODAL) && arrayList.size() > 2 && Intrinsics.m123810e(arrayList.get(2), "invite-drawer")) {
                filtered = new TripsViewArgs.TripsModal(new TripsViewArgs.TripInviteDrawer((String) arrayList.get(1)));
            } else if (Intrinsics.m123810e(lowerCase, "trips") && Intrinsics.m123810e(arrayList.get(arrayList.size() - 1), BottomSheetElement.JSON_PROPERTY_IS_MODAL) && arrayList.size() > 2 && Intrinsics.m123810e(arrayList.get(2), "itinerary")) {
                filtered = new TripsViewArgs.TripsModal(new TripsViewArgs.TripItineary((String) arrayList.get(1)));
            } else if (Intrinsics.m123810e(lowerCase, "trips") && Intrinsics.m123810e(arrayList.get(arrayList.size() - 1), BottomSheetElement.JSON_PROPERTY_IS_MODAL)) {
                if (arrayList.size() >= 4 && Intrinsics.m123810e(arrayList.get(2), "details")) {
                    String strQueryParameter8 = httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("confirmationView");
                    filtered = new TripsViewArgs.TripsModal(new TripsViewArgs.ItemDetails((String) arrayList.get(1), (String) arrayList.get(3), (List) null, strQueryParameter8 != null ? strQueryParameter8.equals(InterfaceC20301b.a.f69438p) : false, 4, (DefaultConstructorMarker) null));
                } else if (arrayList.size() >= 3) {
                    String str13 = (String) arrayList.get(1);
                    Map mapM123581c = C41076s.m123581c();
                    int iQuerySize = httpUrlRemoveLocaleSegmentFromVrboUrl.querySize();
                    for (int i14 = 0; i14 < iQuerySize; i14++) {
                        mapM123581c.put(httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameterName(i14), httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameterValue(i14));
                    }
                    Unit unit = Unit.f159932a;
                    filtered = new TripsViewArgs.TripsModal(new TripsViewArgs.Overview(str13, (String) null, (List) null, false, C41076s.m123580b(mapM123581c), 14, (DefaultConstructorMarker) null));
                } else {
                    filtered = new TripsViewArgs.TripsModal(new TripsViewArgs.Trips((List) null, false, 3, (DefaultConstructorMarker) null));
                }
            } else if (arrayList.size() == 2) {
                String str14 = (String) arrayList.get(1);
                Map mapM123581c2 = C41076s.m123581c();
                int iQuerySize2 = httpUrlRemoveLocaleSegmentFromVrboUrl.querySize();
                for (int i15 = 0; i15 < iQuerySize2; i15++) {
                    mapM123581c2.put(httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameterName(i15), httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameterValue(i15));
                }
                Unit unit2 = Unit.f159932a;
                tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.Overview(str14, (String) null, (List) null, false, C41076s.m123580b(mapM123581c2), 14, (DefaultConstructorMarker) null);
            } else if (arrayList.size() == 3 && Intrinsics.m123810e(arrayList.get(1), "list")) {
                filtered = new TripsViewArgs.Filtered((String) arrayList.get(2));
            } else if (arrayList.size() <= 3 || !Intrinsics.m123810e(arrayList.get(2), "details")) {
                tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.Trips((List) null, false, 3, (DefaultConstructorMarker) null);
            } else {
                String str15 = (String) arrayList.get(1);
                String str16 = (String) arrayList.get(3);
                if (arrayList.size() > 4 && Intrinsics.m123810e(arrayList.get(4), "manage-booking")) {
                    tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.ManageBooking(str15, str16);
                } else if (arrayList.size() > 4 && Intrinsics.m123810e(arrayList.get(4), "rideshare")) {
                    tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.RideShare(str15, str16);
                } else if (arrayList.size() > 4 && Intrinsics.m123810e(arrayList.get(4), "pricing-and-rewards")) {
                    tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.PricingRewards(str15, str16);
                } else if (arrayList.size() <= 5 || !Intrinsics.m123810e(arrayList.get(4), "essentialinfo")) {
                    String strQueryParameter9 = httpUrlRemoveLocaleSegmentFromVrboUrl.queryParameter("confirmationView");
                    tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.ItemDetails(str15, str16, (List) null, strQueryParameter9 != null ? strQueryParameter9.equals(InterfaceC20301b.a.f69438p) : false, 4, (DefaultConstructorMarker) null);
                } else {
                    tripsViewArgsTripViewArgsByFolderIdQueryParam = new TripsViewArgs.ItemEssentialInfo((String) arrayList.get(5), str15, str16);
                }
            }
            tripsViewArgsTripViewArgsByFolderIdQueryParam = filtered;
        }
        return new TripsDeepLink(new TripsAction.DeepLinkAction(tripsViewArgsTripViewArgsByFolderIdQueryParam));
    }
}
