package com.expedia.bookings.apollographql.Property.fragment.selections;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.apollographql.type.Coordinates;
import com.expedia.bookings.apollographql.type.Distance;
import com.expedia.bookings.apollographql.type.DistanceUnit;
import com.expedia.bookings.apollographql.type.FeeType;
import com.expedia.bookings.apollographql.type.Fees;
import com.expedia.bookings.apollographql.type.GraphQLBoolean;
import com.expedia.bookings.apollographql.type.GraphQLFloat;
import com.expedia.bookings.apollographql.type.GraphQLInt;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.LodgingEnrichedMessage;
import com.expedia.bookings.apollographql.type.MapMarker;
import com.expedia.bookings.apollographql.type.MessagingAction;
import com.expedia.bookings.apollographql.type.OfferBadge;
import com.expedia.bookings.apollographql.type.OfferSummary;
import com.expedia.bookings.apollographql.type.OfferSummaryMessage;
import com.expedia.bookings.apollographql.type.PinnedPropertyModel;
import com.expedia.bookings.apollographql.type.PropertyAvailability;
import com.expedia.bookings.apollographql.type.PropertyDestinationInfo;
import com.expedia.bookings.apollographql.type.PropertyImage;
import com.expedia.bookings.apollographql.type.PropertyLegalDisclaimer;
import com.expedia.bookings.apollographql.type.PropertyPrice;
import com.expedia.bookings.apollographql.type.PropertyPriceOption;
import com.expedia.bookings.apollographql.type.PropertyReviewsSummary;
import com.expedia.bookings.apollographql.type.PropertyTravelAdTrackingInfo;
import com.expedia.bookings.apollographql.type.Region;
import com.expedia.bookings.apollographql.type.SponsoredListing;
import com.expedia.bookings.apollographql.type.Theme;
import com.expedia.bookings.apollographql.type.URL;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyDataSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001c\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0007R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0007R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0007R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0007R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0007R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0007R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/selections/PropertyDataSelections;", "", "<init>", "()V", "", "Lma/z;", "__featuredMessages", "Ljava/util/List;", "__availability", "__propertyImage", "__distanceFromDestination", "__destinationInfo", "__legalDisclaimer", "__listingFooter", "__latLong", "__mapMarker", "__neighborhood", "__offerBadge", "__messages", "__offerSummary", "__pinnedDetails", "__options", "__priceMessaging", "__price", "__options1", "__priceAfterLoyaltyPointsApplied", "__propertyFees", "__reviews", "__trackingInfo", "__sponsoredListing", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PropertyDataSelections {

    @NotNull
    public static final PropertyDataSelections INSTANCE = new PropertyDataSelections();

    @NotNull
    private static final List<AbstractC46511z> __availability;

    @NotNull
    private static final List<AbstractC46511z> __destinationInfo;

    @NotNull
    private static final List<AbstractC46511z> __distanceFromDestination;

    @NotNull
    private static final List<AbstractC46511z> __featuredMessages;

    @NotNull
    private static final List<AbstractC46511z> __latLong;

    @NotNull
    private static final List<AbstractC46511z> __legalDisclaimer;

    @NotNull
    private static final List<AbstractC46511z> __listingFooter;

    @NotNull
    private static final List<AbstractC46511z> __mapMarker;

    @NotNull
    private static final List<AbstractC46511z> __messages;

    @NotNull
    private static final List<AbstractC46511z> __neighborhood;

    @NotNull
    private static final List<AbstractC46511z> __offerBadge;

    @NotNull
    private static final List<AbstractC46511z> __offerSummary;

    @NotNull
    private static final List<AbstractC46511z> __options;

    @NotNull
    private static final List<AbstractC46511z> __options1;

    @NotNull
    private static final List<AbstractC46511z> __pinnedDetails;

    @NotNull
    private static final List<AbstractC46511z> __price;

    @NotNull
    private static final List<AbstractC46511z> __priceAfterLoyaltyPointsApplied;

    @NotNull
    private static final List<AbstractC46511z> __priceMessaging;

    @NotNull
    private static final List<AbstractC46511z> __propertyFees;

    @NotNull
    private static final List<AbstractC46511z> __propertyImage;

    @NotNull
    private static final List<AbstractC46511z> __reviews;

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __sponsoredListing;

    @NotNull
    private static final List<AbstractC46511z> __trackingInfo;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage")).m146496c(PropertyEnrichedMessageSelections.INSTANCE.get__root()).m146494a());
        __featuredMessages = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("available", C46503v.m146498b(GraphQLBoolean.INSTANCE.getType())).m146484c();
        GraphQLInt.Companion companion2 = GraphQLInt.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, new C46499t.a("minRoomsLeft", companion2.getType()).m146484c());
        __availability = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("PropertyImage", C41062e.m123518e("PropertyImage")).m146496c(PropertyImageInfoSelections.INSTANCE.get__root()).m146494a());
        __propertyImage = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("unit", C46503v.m146498b(DistanceUnit.INSTANCE.getType())).m146484c();
        GraphQLFloat.Companion companion3 = GraphQLFloat.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("value", C46503v.m146498b(companion3.getType())).m146484c());
        __distanceFromDestination = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("distanceFromDestination", Distance.INSTANCE.getType()).m146486e(listM123530q4).m146484c(), new C46499t.a("distanceFromMessaging", companion.getType()).m146484c(), new C46499t.a("regionId", C46503v.m146498b(companion.getType())).m146484c());
        __destinationInfo = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("title", companion.getType()).m146484c(), new C46499t.a("disclaimerContents", C46503v.m146497a(C46503v.m146498b(companion.getType()))).m146484c());
        __legalDisclaimer = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("MessagingAction", C41062e.m123518e("MessagingAction")).m146496c(MessagingActionDataSelections.INSTANCE.get__root()).m146494a());
        __listingFooter = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a(C20311h.a.f69492b, C46503v.m146498b(companion3.getType())).m146484c(), new C46499t.a(C20311h.a.f69493c, C46503v.m146498b(companion3.getType())).m146484c());
        __latLong = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a(ShoppingDeeplinkValues.PARAMS_COORDINATES, C46503v.m146498b(Coordinates.INSTANCE.getType())).m146486e(listM123530q8).m146484c());
        __mapMarker = listM123530q9;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("name", C46503v.m146498b(companion.getType())).m146484c());
        __neighborhood = listM123518e;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("OfferBadge", C41062e.m123518e("OfferBadge")).m146496c(PropertyOfferBadgeSelections.INSTANCE.get__root()).m146494a());
        __offerBadge = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.getType()).m146484c(), new C46499t.a("theme", Theme.INSTANCE.getType()).m146484c());
        __messages = listM123530q11;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a(C20312i.f69494e, C46503v.m146497a(C46503v.m146498b(OfferSummaryMessage.INSTANCE.getType()))).m146486e(listM123530q11).m146484c());
        __offerSummary = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("heading", C46503v.m146498b(companion.getType())).m146484c());
        __pinnedDetails = listM123518e3;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        C46501u.a aVar = new C46501u.a("PropertyPriceOption", C41062e.m123518e("PropertyPriceOption"));
        PropertyPriceOptionDataSelections propertyPriceOptionDataSelections = PropertyPriceOptionDataSelections.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c3, aVar.m146496c(propertyPriceOptionDataSelections.get__root()).m146494a());
        __options = listM123530q12;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.getType())).m146484c());
        __priceMessaging = listM123518e4;
        PropertyPriceOption.Companion companion4 = PropertyPriceOption.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146497a(C46503v.m146498b(companion4.getType()))).m146486e(listM123530q12).m146484c();
        LodgingEnrichedMessage.Companion companion5 = LodgingEnrichedMessage.INSTANCE;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(c46499tM146484c4, new C46499t.a("priceMessaging", C46503v.m146497a(C46503v.m146498b(companion5.getType()))).m146486e(listM123518e4).m146484c());
        __price = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("PropertyPriceOption", C41062e.m123518e("PropertyPriceOption")).m146496c(propertyPriceOptionDataSelections.get__root()).m146494a());
        __options1 = listM123530q14;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146497a(C46503v.m146498b(companion4.getType()))).m146486e(listM123530q14).m146484c());
        __priceAfterLoyaltyPointsApplied = listM123518e5;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a("type", FeeType.INSTANCE.getType()).m146484c());
        __propertyFees = listM123518e6;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("score", companion3.getType()).m146484c(), new C46499t.a("total", companion2.getType()).m146484c());
        __reviews = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("beaconIssued", companion.getType()).m146484c(), new C46499t.a("candidateHmGuid", companion.getType()).m146484c(), new C46499t.a("position", companion.getType()).m146484c(), new C46499t.a("rank", companion.getType()).m146484c(), new C46499t.a("slots", companion.getType()).m146484c(), new C46499t.a("testVersionOverride", companion.getType()).m146484c(), new C46499t.a("trackingData", C46503v.m146498b(companion.getType())).m146484c());
        __trackingInfo = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("impressionTrackingUrl", URL.INSTANCE.getType()).m146484c(), new C46499t.a("hotelImage", companion.getType()).m146484c(), new C46499t.a(Constants.TRACKING_INFO, C46503v.m146498b(PropertyTravelAdTrackingInfo.INSTANCE.getType())).m146486e(listM123530q16).m146484c());
        __sponsoredListing = listM123530q17;
        C46499t c46499tM146484c5 = new C46499t.a("id", C46503v.m146498b(companion.getType())).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("featuredMessages", C46503v.m146497a(C46503v.m146498b(companion5.getType()))).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("name", C46503v.m146498b(companion.getType())).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("availability", C46503v.m146498b(PropertyAvailability.INSTANCE.getType())).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("propertyImage", PropertyImage.INSTANCE.getType()).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("destinationInfo", C46503v.m146498b(PropertyDestinationInfo.INSTANCE.getType())).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("legalDisclaimer", PropertyLegalDisclaimer.INSTANCE.getType()).m146486e(listM123530q6).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a("listingFooter", MessagingAction.INSTANCE.getType()).m146486e(listM123530q7).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("mapMarker", MapMarker.INSTANCE.getType()).m146486e(listM123530q9).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a(PlaceTypes.NEIGHBORHOOD, Region.INSTANCE.getType()).m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c15 = new C46499t.a("offerBadge", OfferBadge.INSTANCE.getType()).m146486e(listM123530q10).m146484c();
        C46499t c46499tM146484c16 = new C46499t.a("offerSummary", C46503v.m146498b(OfferSummary.INSTANCE.getType())).m146486e(listM123518e2).m146484c();
        C46499t c46499tM146484c17 = new C46499t.a("pinnedDetails", PinnedPropertyModel.INSTANCE.getType()).m146486e(listM123518e3).m146484c();
        PropertyPrice.Companion companion6 = PropertyPrice.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, c46499tM146484c15, c46499tM146484c16, c46499tM146484c17, new C46499t.a(AppsFlyerConstants.PRICE, companion6.getType()).m146486e(listM123530q13).m146484c(), new C46499t.a("priceAfterLoyaltyPointsApplied", companion6.getType()).m146486e(listM123518e5).m146484c(), new C46499t.a("propertyFees", C46503v.m146497a(C46503v.m146498b(Fees.INSTANCE.getType()))).m146486e(listM123518e6).m146484c(), new C46499t.a(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, C46503v.m146498b(PropertyReviewsSummary.INSTANCE.getType())).m146486e(listM123530q15).m146484c(), new C46499t.a("sponsoredListing", SponsoredListing.INSTANCE.getType()).m146486e(listM123530q17).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_RATING_KEY, companion3.getType()).m146484c(), new C46499t.a("supportingMessages", C46503v.m146497a(C46503v.m146498b(companion.getType()))).m146484c());
    }

    private PropertyDataSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
