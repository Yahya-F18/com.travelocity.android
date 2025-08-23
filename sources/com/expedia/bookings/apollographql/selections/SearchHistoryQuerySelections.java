package com.expedia.bookings.apollographql.selections;

import com.expedia.bookings.apollographql.SearchHistoryQuery;
import com.expedia.bookings.apollographql.fragment.selections.RegionSelections;
import com.expedia.bookings.apollographql.fragment.selections.UrlImageSelections;
import com.expedia.bookings.apollographql.type.Customer;
import com.expedia.bookings.apollographql.type.FlightPassengers;
import com.expedia.bookings.apollographql.type.FormattedNumber;
import com.expedia.bookings.apollographql.type.GeographicFeature;
import com.expedia.bookings.apollographql.type.GraphQLFloat;
import com.expedia.bookings.apollographql.type.GraphQLInt;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.History;
import com.expedia.bookings.apollographql.type.HistoryItem;
import com.expedia.bookings.apollographql.type.HistoryProductInfo;
import com.expedia.bookings.apollographql.type.HistoryType;
import com.expedia.bookings.apollographql.type.Image;
import com.expedia.bookings.apollographql.type.Money;
import com.expedia.bookings.apollographql.type.PropertyGallery;
import com.expedia.bookings.apollographql.type.PropertyReviewSummary;
import com.expedia.bookings.apollographql.type.PropertyReviews;
import com.expedia.bookings.apollographql.type.PropertySummary;
import com.expedia.bookings.apollographql.type.Query;
import com.expedia.bookings.apollographql.type.RoomOccupants;
import com.expedia.bookings.apollographql.type.ZonedDateTime;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHistoryQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0007R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0007R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0007R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0007R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0007R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0007R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0007R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0007R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0007R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0007\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/selections/SearchHistoryQuerySelections;", "", "<init>", "()V", "", "Lma/z;", "__startDate", "Ljava/util/List;", "__endDate", "__lastViewedDate", "__checkinDate", "__checkoutDate", "__summary", "__regionDetail", "__featured", "__gallery", "__averageOverallRating", "__totalCount", "__summary1", "__reviewInfo", "__roomOccupants", "__onHistoryPropertyDetail", "__imageUrl", "__regionDetail1", "__onHistoryActivityDetail", "__imageURL", "__periodPrice", "__pickUpRegionDetail", "__dropOffRegionDetail", "__onHistoryCarDetail", "__flightPassengers", "__onHistoryFlightDetail", "__productInfo", "__items", "__searchHistory", "__customer", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SearchHistoryQuerySelections {

    @NotNull
    public static final SearchHistoryQuerySelections INSTANCE = new SearchHistoryQuerySelections();

    @NotNull
    private static final List<AbstractC46511z> __averageOverallRating;

    @NotNull
    private static final List<AbstractC46511z> __checkinDate;

    @NotNull
    private static final List<AbstractC46511z> __checkoutDate;

    @NotNull
    private static final List<AbstractC46511z> __customer;

    @NotNull
    private static final List<AbstractC46511z> __dropOffRegionDetail;

    @NotNull
    private static final List<AbstractC46511z> __endDate;

    @NotNull
    private static final List<AbstractC46511z> __featured;

    @NotNull
    private static final List<AbstractC46511z> __flightPassengers;

    @NotNull
    private static final List<AbstractC46511z> __gallery;

    @NotNull
    private static final List<AbstractC46511z> __imageURL;

    @NotNull
    private static final List<AbstractC46511z> __imageUrl;

    @NotNull
    private static final List<AbstractC46511z> __items;

    @NotNull
    private static final List<AbstractC46511z> __lastViewedDate;

    @NotNull
    private static final List<AbstractC46511z> __onHistoryActivityDetail;

    @NotNull
    private static final List<AbstractC46511z> __onHistoryCarDetail;

    @NotNull
    private static final List<AbstractC46511z> __onHistoryFlightDetail;

    @NotNull
    private static final List<AbstractC46511z> __onHistoryPropertyDetail;

    @NotNull
    private static final List<AbstractC46511z> __periodPrice;

    @NotNull
    private static final List<AbstractC46511z> __pickUpRegionDetail;

    @NotNull
    private static final List<AbstractC46511z> __productInfo;

    @NotNull
    private static final List<AbstractC46511z> __regionDetail;

    @NotNull
    private static final List<AbstractC46511z> __regionDetail1;

    @NotNull
    private static final List<AbstractC46511z> __reviewInfo;

    @NotNull
    private static final List<AbstractC46511z> __roomOccupants;

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __searchHistory;

    @NotNull
    private static final List<AbstractC46511z> __startDate;

    @NotNull
    private static final List<AbstractC46511z> __summary;

    @NotNull
    private static final List<AbstractC46511z> __summary1;

    @NotNull
    private static final List<AbstractC46511z> __totalCount;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("epochSeconds", C46503v.m146498b(companion.getType())).m146484c());
        __startDate = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("epochSeconds", C46503v.m146498b(companion.getType())).m146484c());
        __endDate = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("epochSeconds", C46503v.m146498b(companion.getType())).m146484c());
        __lastViewedDate = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("epochSeconds", C46503v.m146498b(companion.getType())).m146484c());
        __checkinDate = listM123518e4;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("epochSeconds", C46503v.m146498b(companion.getType())).m146484c());
        __checkoutDate = listM123518e5;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("name", C46503v.m146498b(companion.getType())).m146484c());
        __summary = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        C46501u.a aVar = new C46501u.a("GeographicFeature", C41062e.m123518e("GeographicFeature"));
        RegionSelections regionSelections = RegionSelections.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(regionSelections.get__root()).m146494a());
        __regionDetail = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        C46501u.a aVar2 = new C46501u.a("Image", C41062e.m123518e("Image"));
        UrlImageSelections urlImageSelections = UrlImageSelections.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(urlImageSelections.get__root()).m146494a());
        __featured = listM123530q3;
        Image.Companion companion2 = Image.INSTANCE;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a("featured", companion2.getType()).m146486e(listM123530q3).m146484c());
        __gallery = listM123518e6;
        C46499t c46499tM146484c3 = new C46499t.a("formatted", C46503v.m146498b(companion.getType())).m146484c();
        GraphQLFloat.Companion companion3 = GraphQLFloat.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c3, new C46499t.a("raw", C46503v.m146498b(companion3.getType())).m146484c());
        __averageOverallRating = listM123530q4;
        List<AbstractC46511z> listM123518e7 = C41062e.m123518e(new C46499t.a("raw", C46503v.m146498b(companion3.getType())).m146484c());
        __totalCount = listM123518e7;
        FormattedNumber.Companion companion4 = FormattedNumber.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("averageOverallRating", C46503v.m146498b(companion4.getType())).m146486e(listM123530q4).m146484c(), new C46499t.a("totalCount", C46503v.m146498b(companion4.getType())).m146486e(listM123518e7).m146484c());
        __summary1 = listM123530q5;
        List<AbstractC46511z> listM123518e8 = C41062e.m123518e(new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C46503v.m146498b(PropertyReviewSummary.INSTANCE.getType())).m146486e(listM123530q5).m146484c());
        __reviewInfo = listM123518e8;
        GraphQLInt.Companion companion5 = GraphQLInt.INSTANCE;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("adults", companion5.getType()).m146484c(), new C46499t.a("agesOfChildren", C46503v.m146497a(C46503v.m146498b(companion5.getType()))).m146484c(), new C46499t.a("totalOccupants", companion5.getType()).m146484c());
        __roomOccupants = listM123530q6;
        C46499t c46499tM146484c4 = new C46499t.a("propertyId", companion.getType()).m146484c();
        ZonedDateTime.Companion companion6 = ZonedDateTime.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("checkinDate", C46503v.m146498b(companion6.getType())).m146486e(listM123518e4).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("checkoutDate", C46503v.m146498b(companion6.getType())).m146486e(listM123518e5).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, PropertySummary.INSTANCE.getType()).m146486e(listM123530q).m146484c();
        GeographicFeature.Companion companion7 = GeographicFeature.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("regionDetail", companion7.getType()).m146486e(listM123530q2).m146484c(), new C46499t.a("gallery", PropertyGallery.INSTANCE.getType()).m146486e(listM123518e6).m146484c(), new C46499t.a("reviewInfo", PropertyReviews.INSTANCE.getType()).m146486e(listM123518e8).m146484c(), new C46499t.a("roomOccupants", C46503v.m146497a(C46503v.m146498b(RoomOccupants.INSTANCE.getType()))).m146486e(listM123530q6).m146484c());
        __onHistoryPropertyDetail = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(urlImageSelections.get__root()).m146494a());
        __imageUrl = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("GeographicFeature", C41062e.m123518e("GeographicFeature")).m146496c(regionSelections.get__root()).m146494a());
        __regionDetail1 = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("id", companion5.getType()).m146484c(), new C46499t.a("imageUrl", companion2.getType()).m146486e(listM123530q8).m146484c(), new C46499t.a("name", companion.getType()).m146484c(), new C46499t.a("regionDetail", companion7.getType()).m146486e(listM123530q9).m146484c());
        __onHistoryActivityDetail = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(urlImageSelections.get__root()).m146494a());
        __imageURL = listM123530q11;
        List<AbstractC46511z> listM123518e9 = C41062e.m123518e(new C46499t.a("formatted", C46503v.m146498b(companion.getType())).m146484c());
        __periodPrice = listM123518e9;
        List<AbstractC46511z> listM123518e10 = C41062e.m123518e(new C46499t.a("fullName", C46503v.m146498b(companion.getType())).m146484c());
        __pickUpRegionDetail = listM123518e10;
        List<AbstractC46511z> listM123518e11 = C41062e.m123518e(new C46499t.a("fullName", C46503v.m146498b(companion.getType())).m146484c());
        __dropOffRegionDetail = listM123518e11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("carCategory", companion.getType()).m146484c(), new C46499t.a("carType", companion.getType()).m146484c(), new C46499t.a("carVendor", companion.getType()).m146484c(), new C46499t.a("dropOffRegionId", companion.getType()).m146484c(), new C46499t.a("imageURL", companion2.getType()).m146482a("carImage").m146486e(listM123530q11).m146484c(), new C46499t.a("periodPrice", Money.INSTANCE.getType()).m146486e(listM123518e9).m146484c(), new C46499t.a("piid", companion.getType()).m146484c(), new C46499t.a("searchKey", companion.getType()).m146484c(), new C46499t.a("pickUpRegionDetail", companion7.getType()).m146486e(listM123518e10).m146484c(), new C46499t.a("dropOffRegionDetail", companion7.getType()).m146486e(listM123518e11).m146484c());
        __onHistoryCarDetail = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("adults", companion5.getType()).m146484c(), new C46499t.a("agesOfChildren", C46503v.m146497a(C46503v.m146498b(companion5.getType()))).m146484c());
        __flightPassengers = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("destinationAirportCode", companion.getType()).m146484c(), new C46499t.a("flightPassengers", FlightPassengers.INSTANCE.getType()).m146486e(listM123530q13).m146484c(), new C46499t.a("originAirportCode", companion.getType()).m146484c(), new C46499t.a("routeType", companion.getType()).m146484c());
        __onHistoryFlightDetail = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("regionId", companion.getType()).m146484c(), new C46501u.a("HistoryPropertyDetail", C41062e.m123518e("HistoryPropertyDetail")).m146496c(listM123530q7).m146494a(), new C46501u.a("HistoryActivityDetail", C41062e.m123518e("HistoryActivityDetail")).m146496c(listM123530q10).m146494a(), new C46501u.a("HistoryCarDetail", C41062e.m123518e("HistoryCarDetail")).m146496c(listM123530q12).m146494a(), new C46501u.a("HistoryFlightDetail", C41062e.m123518e("HistoryFlightDetail")).m146496c(listM123530q14).m146494a());
        __productInfo = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("id", companion.getType()).m146484c(), new C46499t.a("startDate", C46503v.m146498b(companion6.getType())).m146486e(listM123518e).m146484c(), new C46499t.a("endDate", C46503v.m146498b(companion6.getType())).m146486e(listM123518e2).m146484c(), new C46499t.a("lastViewedDate", C46503v.m146498b(companion6.getType())).m146486e(listM123518e3).m146484c(), new C46499t.a("productInfo", HistoryProductInfo.INSTANCE.getType()).m146486e(listM123530q15).m146484c());
        __items = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("type", HistoryType.INSTANCE.getType()).m146484c(), new C46499t.a("items", C46503v.m146497a(HistoryItem.INSTANCE.getType())).m146486e(listM123530q16).m146484c());
        __searchHistory = listM123530q17;
        C46499t.a aVar3 = new C46499t.a(SearchHistoryQuery.OPERATION_NAME, C46503v.m146497a(C46503v.m146498b(History.INSTANCE.getType())));
        Customer.Companion companion8 = Customer.INSTANCE;
        List<AbstractC46511z> listM123518e12 = C41062e.m123518e(aVar3.m146483b(C41063f.m123530q(new C46491p.a(companion8.get__searchHistory_filterCriteria()).m146463b(new C46464b0("filterCriteria")).m146462a(), new C46491p.a(companion8.get__searchHistory_includeBookedSearches()).m146463b(new C46464b0("includeBookedSearches")).m146462a(), new C46491p.a(companion8.get__searchHistory_numberOfResults()).m146463b(new C46464b0("numberOfResults")).m146462a(), new C46491p.a(companion8.get__searchHistory_types()).m146463b(new C46464b0("types")).m146462a())).m146486e(listM123530q17).m146484c());
        __customer = listM123518e12;
        __root = C41062e.m123518e(new C46499t.a("customer", C46503v.m146498b(companion8.getType())).m146483b(C41062e.m123518e(new C46491p.a(Query.INSTANCE.get__customer_context()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e12).m146484c());
    }

    private SearchHistoryQuerySelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
