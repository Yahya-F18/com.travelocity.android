package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.apollographql.type.DistanceUnit;
import com.expedia.bookings.apollographql.type.FeeType;
import com.expedia.bookings.apollographql.type.Theme;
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
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyData.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b?\b\u0086\b\u0018\u00002\u00020\u0001:.\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001BÕ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0004\u0012\u0006\u0010#\u001a\u00020\"\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0018\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010,J\u0010\u00100\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b8\u00109J\u0012\u0010:\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b>\u0010?J\u0010\u0010@\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bF\u0010GJ\u0018\u0010H\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bH\u0010.J\u0010\u0010I\u001a\u00020\"HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010$HÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\bM\u0010NJ\u0018\u0010O\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bO\u0010.J\u0086\u0002\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00042\b\b\u0002\u0010#\u001a\u00020\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bR\u0010,J\u0010\u0010T\u001a\u00020SHÖ\u0001¢\u0006\u0004\bT\u0010UJ\u001a\u0010Y\u001a\u00020X2\b\u0010W\u001a\u0004\u0018\u00010VHÖ\u0003¢\u0006\u0004\bY\u0010ZR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010[\u001a\u0004\b\\\u0010,R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010]\u001a\u0004\b^\u0010.R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010[\u001a\u0004\b_\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010`\u001a\u0004\ba\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010b\u001a\u0004\bc\u00103R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010d\u001a\u0004\be\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010f\u001a\u0004\bg\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010h\u001a\u0004\bi\u00109R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010j\u001a\u0004\bk\u0010;R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010l\u001a\u0004\bm\u0010=R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010n\u001a\u0004\bo\u0010?R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010p\u001a\u0004\bq\u0010AR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010r\u001a\u0004\bs\u0010CR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010t\u001a\u0004\bu\u0010ER\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010v\u001a\u0004\bw\u0010GR\u001f\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010]\u001a\u0004\bx\u0010.R\u0017\u0010#\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010y\u001a\u0004\bz\u0010JR\u0019\u0010%\u001a\u0004\u0018\u00010$8\u0006¢\u0006\f\n\u0004\b%\u0010{\u001a\u0004\b|\u0010LR\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\b'\u0010}\u001a\u0004\b~\u0010NR\u001f\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010]\u001a\u0004\b\u007f\u0010.¨\u0006\u0097\u0001"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData;", "Lma/m0;", "", "id", "", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$FeaturedMessage;", "featuredMessages", "name", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Availability;", "availability", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyImage;", "propertyImage", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DestinationInfo;", "destinationInfo", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LegalDisclaimer;", "legalDisclaimer", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$ListingFooter;", "listingFooter", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$MapMarker;", "mapMarker", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Neighborhood;", PlaceTypes.NEIGHBORHOOD, "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferBadge;", "offerBadge", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferSummary;", "offerSummary", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PinnedDetails;", "pinnedDetails", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Price;", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceAfterLoyaltyPointsApplied;", "priceAfterLoyaltyPointsApplied", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyFee;", "propertyFees", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Reviews;", ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$SponsoredListing;", "sponsoredListing", "", Constants.HOTEL_FILTER_RATING_KEY, "supportingMessages", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Availability;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyImage;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DestinationInfo;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LegalDisclaimer;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$ListingFooter;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$MapMarker;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Neighborhood;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferBadge;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferSummary;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PinnedDetails;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Price;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceAfterLoyaltyPointsApplied;Ljava/util/List;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Reviews;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$SponsoredListing;Ljava/lang/Double;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Availability;", "component5", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyImage;", "component6", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DestinationInfo;", "component7", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LegalDisclaimer;", "component8", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$ListingFooter;", "component9", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$MapMarker;", "component10", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Neighborhood;", "component11", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferBadge;", "component12", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferSummary;", "component13", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PinnedDetails;", "component14", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Price;", "component15", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceAfterLoyaltyPointsApplied;", "component16", "component17", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Reviews;", "component18", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$SponsoredListing;", "component19", "()Ljava/lang/Double;", "component20", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Availability;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyImage;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DestinationInfo;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LegalDisclaimer;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$ListingFooter;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$MapMarker;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Neighborhood;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferBadge;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferSummary;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PinnedDetails;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Price;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceAfterLoyaltyPointsApplied;Ljava/util/List;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Reviews;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$SponsoredListing;Ljava/lang/Double;Ljava/util/List;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/util/List;", "getFeaturedMessages", "getName", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Availability;", "getAvailability", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyImage;", "getPropertyImage", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DestinationInfo;", "getDestinationInfo", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LegalDisclaimer;", "getLegalDisclaimer", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$ListingFooter;", "getListingFooter", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$MapMarker;", "getMapMarker", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Neighborhood;", "getNeighborhood", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferBadge;", "getOfferBadge", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferSummary;", "getOfferSummary", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PinnedDetails;", "getPinnedDetails", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Price;", "getPrice", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceAfterLoyaltyPointsApplied;", "getPriceAfterLoyaltyPointsApplied", "getPropertyFees", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Reviews;", "getReviews", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$SponsoredListing;", "getSponsoredListing", "Ljava/lang/Double;", "getStar", "getSupportingMessages", "FeaturedMessage", "Availability", "PropertyImage", "DestinationInfo", "LegalDisclaimer", "ListingFooter", "MapMarker", "Neighborhood", "OfferBadge", "OfferSummary", "PinnedDetails", "Price", "PriceAfterLoyaltyPointsApplied", "PropertyFee", "Reviews", "SponsoredListing", "DistanceFromDestination", "LatLong", "Message", "Option", "PriceMessaging", "Option1", "TrackingInfo", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertyData implements InterfaceC46486m0 {

    @NotNull
    private final Availability availability;

    @NotNull
    private final DestinationInfo destinationInfo;
    private final List<FeaturedMessage> featuredMessages;

    @NotNull
    private final String id;
    private final LegalDisclaimer legalDisclaimer;
    private final ListingFooter listingFooter;
    private final MapMarker mapMarker;

    @NotNull
    private final String name;
    private final Neighborhood neighborhood;
    private final OfferBadge offerBadge;

    @NotNull
    private final OfferSummary offerSummary;
    private final PinnedDetails pinnedDetails;
    private final Price price;
    private final PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied;
    private final List<PropertyFee> propertyFees;
    private final PropertyImage propertyImage;

    @NotNull
    private final Reviews reviews;
    private final SponsoredListing sponsoredListing;
    private final Double star;
    private final List<String> supportingMessages;

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Availability;", "", "available", "", "minRoomsLeft", "", "<init>", "(ZLjava/lang/Integer;)V", "getAvailable", "()Z", "getMinRoomsLeft", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ZLjava/lang/Integer;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Availability;", "equals", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Availability {
        private final boolean available;
        private final Integer minRoomsLeft;

        public Availability(boolean z14, Integer num) {
            this.available = z14;
            this.minRoomsLeft = num;
        }

        public static /* synthetic */ Availability copy$default(Availability availability, boolean z14, Integer num, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = availability.available;
            }
            if ((i14 & 2) != 0) {
                num = availability.minRoomsLeft;
            }
            return availability.copy(z14, num);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getAvailable() {
            return this.available;
        }

        /* renamed from: component2, reason: from getter */
        public final Integer getMinRoomsLeft() {
            return this.minRoomsLeft;
        }

        @NotNull
        public final Availability copy(boolean available, Integer minRoomsLeft) {
            return new Availability(available, minRoomsLeft);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Availability)) {
                return false;
            }
            Availability availability = (Availability) other;
            return this.available == availability.available && Intrinsics.m123810e(this.minRoomsLeft, availability.minRoomsLeft);
        }

        public final boolean getAvailable() {
            return this.available;
        }

        public final Integer getMinRoomsLeft() {
            return this.minRoomsLeft;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.available) * 31;
            Integer num = this.minRoomsLeft;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Availability(available=" + this.available + ", minRoomsLeft=" + this.minRoomsLeft + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DestinationInfo;", "", "distanceFromDestination", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DistanceFromDestination;", "distanceFromMessaging", "", "regionId", "<init>", "(Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DistanceFromDestination;Ljava/lang/String;Ljava/lang/String;)V", "getDistanceFromDestination", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DistanceFromDestination;", "getDistanceFromMessaging", "()Ljava/lang/String;", "getRegionId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DestinationInfo {
        private final DistanceFromDestination distanceFromDestination;
        private final String distanceFromMessaging;

        @NotNull
        private final String regionId;

        public DestinationInfo(DistanceFromDestination distanceFromDestination, String str, @NotNull String regionId) {
            Intrinsics.checkNotNullParameter(regionId, "regionId");
            this.distanceFromDestination = distanceFromDestination;
            this.distanceFromMessaging = str;
            this.regionId = regionId;
        }

        public static /* synthetic */ DestinationInfo copy$default(DestinationInfo destinationInfo, DistanceFromDestination distanceFromDestination, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                distanceFromDestination = destinationInfo.distanceFromDestination;
            }
            if ((i14 & 2) != 0) {
                str = destinationInfo.distanceFromMessaging;
            }
            if ((i14 & 4) != 0) {
                str2 = destinationInfo.regionId;
            }
            return destinationInfo.copy(distanceFromDestination, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final DistanceFromDestination getDistanceFromDestination() {
            return this.distanceFromDestination;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDistanceFromMessaging() {
            return this.distanceFromMessaging;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getRegionId() {
            return this.regionId;
        }

        @NotNull
        public final DestinationInfo copy(DistanceFromDestination distanceFromDestination, String distanceFromMessaging, @NotNull String regionId) {
            Intrinsics.checkNotNullParameter(regionId, "regionId");
            return new DestinationInfo(distanceFromDestination, distanceFromMessaging, regionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DestinationInfo)) {
                return false;
            }
            DestinationInfo destinationInfo = (DestinationInfo) other;
            return Intrinsics.m123810e(this.distanceFromDestination, destinationInfo.distanceFromDestination) && Intrinsics.m123810e(this.distanceFromMessaging, destinationInfo.distanceFromMessaging) && Intrinsics.m123810e(this.regionId, destinationInfo.regionId);
        }

        public final DistanceFromDestination getDistanceFromDestination() {
            return this.distanceFromDestination;
        }

        public final String getDistanceFromMessaging() {
            return this.distanceFromMessaging;
        }

        @NotNull
        public final String getRegionId() {
            return this.regionId;
        }

        public int hashCode() {
            DistanceFromDestination distanceFromDestination = this.distanceFromDestination;
            int iHashCode = (distanceFromDestination == null ? 0 : distanceFromDestination.hashCode()) * 31;
            String str = this.distanceFromMessaging;
            return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.regionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "DestinationInfo(distanceFromDestination=" + this.distanceFromDestination + ", distanceFromMessaging=" + this.distanceFromMessaging + ", regionId=" + this.regionId + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$DistanceFromDestination;", "", "unit", "Lcom/expedia/bookings/apollographql/type/DistanceUnit;", "value", "", "<init>", "(Lcom/expedia/bookings/apollographql/type/DistanceUnit;D)V", "getUnit", "()Lcom/expedia/bookings/apollographql/type/DistanceUnit;", "getValue", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DistanceFromDestination {

        @NotNull
        private final DistanceUnit unit;
        private final double value;

        public DistanceFromDestination(@NotNull DistanceUnit unit, double d14) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.unit = unit;
            this.value = d14;
        }

        public static /* synthetic */ DistanceFromDestination copy$default(DistanceFromDestination distanceFromDestination, DistanceUnit distanceUnit, double d14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                distanceUnit = distanceFromDestination.unit;
            }
            if ((i14 & 2) != 0) {
                d14 = distanceFromDestination.value;
            }
            return distanceFromDestination.copy(distanceUnit, d14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final DistanceUnit getUnit() {
            return this.unit;
        }

        /* renamed from: component2, reason: from getter */
        public final double getValue() {
            return this.value;
        }

        @NotNull
        public final DistanceFromDestination copy(@NotNull DistanceUnit unit, double value) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            return new DistanceFromDestination(unit, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DistanceFromDestination)) {
                return false;
            }
            DistanceFromDestination distanceFromDestination = (DistanceFromDestination) other;
            return this.unit == distanceFromDestination.unit && Double.compare(this.value, distanceFromDestination.value) == 0;
        }

        @NotNull
        public final DistanceUnit getUnit() {
            return this.unit;
        }

        public final double getValue() {
            return this.value;
        }

        public int hashCode() {
            return (this.unit.hashCode() * 31) + Double.hashCode(this.value);
        }

        @NotNull
        public String toString() {
            return "DistanceFromDestination(unit=" + this.unit + ", value=" + this.value + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$FeaturedMessage;", "", "__typename", "", "propertyEnrichedMessage", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyEnrichedMessage;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyEnrichedMessage;)V", "get__typename", "()Ljava/lang/String;", "getPropertyEnrichedMessage", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyEnrichedMessage;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FeaturedMessage {

        @NotNull
        private final String __typename;

        @NotNull
        private final PropertyEnrichedMessage propertyEnrichedMessage;

        public FeaturedMessage(@NotNull String __typename, @NotNull PropertyEnrichedMessage propertyEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyEnrichedMessage, "propertyEnrichedMessage");
            this.__typename = __typename;
            this.propertyEnrichedMessage = propertyEnrichedMessage;
        }

        public static /* synthetic */ FeaturedMessage copy$default(FeaturedMessage featuredMessage, String str, PropertyEnrichedMessage propertyEnrichedMessage, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = featuredMessage.__typename;
            }
            if ((i14 & 2) != 0) {
                propertyEnrichedMessage = featuredMessage.propertyEnrichedMessage;
            }
            return featuredMessage.copy(str, propertyEnrichedMessage);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PropertyEnrichedMessage getPropertyEnrichedMessage() {
            return this.propertyEnrichedMessage;
        }

        @NotNull
        public final FeaturedMessage copy(@NotNull String __typename, @NotNull PropertyEnrichedMessage propertyEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyEnrichedMessage, "propertyEnrichedMessage");
            return new FeaturedMessage(__typename, propertyEnrichedMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeaturedMessage)) {
                return false;
            }
            FeaturedMessage featuredMessage = (FeaturedMessage) other;
            return Intrinsics.m123810e(this.__typename, featuredMessage.__typename) && Intrinsics.m123810e(this.propertyEnrichedMessage, featuredMessage.propertyEnrichedMessage);
        }

        @NotNull
        public final PropertyEnrichedMessage getPropertyEnrichedMessage() {
            return this.propertyEnrichedMessage;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeaturedMessage(__typename=" + this.__typename + ", propertyEnrichedMessage=" + this.propertyEnrichedMessage + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LatLong;", "", C20311h.a.f69492b, "", C20311h.a.f69493c, "<init>", "(DD)V", "getLatitude", "()D", "getLongitude", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LatLong {
        private final double latitude;
        private final double longitude;

        public LatLong(double d14, double d15) {
            this.latitude = d14;
            this.longitude = d15;
        }

        public static /* synthetic */ LatLong copy$default(LatLong latLong, double d14, double d15, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                d14 = latLong.latitude;
            }
            if ((i14 & 2) != 0) {
                d15 = latLong.longitude;
            }
            return latLong.copy(d14, d15);
        }

        /* renamed from: component1, reason: from getter */
        public final double getLatitude() {
            return this.latitude;
        }

        /* renamed from: component2, reason: from getter */
        public final double getLongitude() {
            return this.longitude;
        }

        @NotNull
        public final LatLong copy(double latitude, double longitude) {
            return new LatLong(latitude, longitude);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LatLong)) {
                return false;
            }
            LatLong latLong = (LatLong) other;
            return Double.compare(this.latitude, latLong.latitude) == 0 && Double.compare(this.longitude, latLong.longitude) == 0;
        }

        public final double getLatitude() {
            return this.latitude;
        }

        public final double getLongitude() {
            return this.longitude;
        }

        public int hashCode() {
            return (Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude);
        }

        @NotNull
        public String toString() {
            return "LatLong(latitude=" + this.latitude + ", longitude=" + this.longitude + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LegalDisclaimer;", "", "title", "", "disclaimerContents", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getDisclaimerContents", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LegalDisclaimer {
        private final List<String> disclaimerContents;
        private final String title;

        public LegalDisclaimer(String str, List<String> list) {
            this.title = str;
            this.disclaimerContents = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LegalDisclaimer copy$default(LegalDisclaimer legalDisclaimer, String str, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = legalDisclaimer.title;
            }
            if ((i14 & 2) != 0) {
                list = legalDisclaimer.disclaimerContents;
            }
            return legalDisclaimer.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final List<String> component2() {
            return this.disclaimerContents;
        }

        @NotNull
        public final LegalDisclaimer copy(String title, List<String> disclaimerContents) {
            return new LegalDisclaimer(title, disclaimerContents);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalDisclaimer)) {
                return false;
            }
            LegalDisclaimer legalDisclaimer = (LegalDisclaimer) other;
            return Intrinsics.m123810e(this.title, legalDisclaimer.title) && Intrinsics.m123810e(this.disclaimerContents, legalDisclaimer.disclaimerContents);
        }

        public final List<String> getDisclaimerContents() {
            return this.disclaimerContents;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.disclaimerContents;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LegalDisclaimer(title=" + this.title + ", disclaimerContents=" + this.disclaimerContents + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$ListingFooter;", "", "__typename", "", "messagingActionData", "Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData;)V", "get__typename", "()Ljava/lang/String;", "getMessagingActionData", "()Lcom/expedia/bookings/apollographql/Property/fragment/MessagingActionData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ListingFooter {

        @NotNull
        private final String __typename;

        @NotNull
        private final MessagingActionData messagingActionData;

        public ListingFooter(@NotNull String __typename, @NotNull MessagingActionData messagingActionData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(messagingActionData, "messagingActionData");
            this.__typename = __typename;
            this.messagingActionData = messagingActionData;
        }

        public static /* synthetic */ ListingFooter copy$default(ListingFooter listingFooter, String str, MessagingActionData messagingActionData, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = listingFooter.__typename;
            }
            if ((i14 & 2) != 0) {
                messagingActionData = listingFooter.messagingActionData;
            }
            return listingFooter.copy(str, messagingActionData);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final MessagingActionData getMessagingActionData() {
            return this.messagingActionData;
        }

        @NotNull
        public final ListingFooter copy(@NotNull String __typename, @NotNull MessagingActionData messagingActionData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(messagingActionData, "messagingActionData");
            return new ListingFooter(__typename, messagingActionData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListingFooter)) {
                return false;
            }
            ListingFooter listingFooter = (ListingFooter) other;
            return Intrinsics.m123810e(this.__typename, listingFooter.__typename) && Intrinsics.m123810e(this.messagingActionData, listingFooter.messagingActionData);
        }

        @NotNull
        public final MessagingActionData getMessagingActionData() {
            return this.messagingActionData;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.messagingActionData.hashCode();
        }

        @NotNull
        public String toString() {
            return "ListingFooter(__typename=" + this.__typename + ", messagingActionData=" + this.messagingActionData + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$MapMarker;", "", PillElement.JSON_PROPERTY_LABEL, "", ShoppingDeeplinkValues.PARAMS_COORDINATES, "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LatLong;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LatLong;)V", "getLabel", "()Ljava/lang/String;", "getLatLong", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$LatLong;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class MapMarker {

        @NotNull
        private final String label;

        @NotNull
        private final LatLong latLong;

        public MapMarker(@NotNull String label, @NotNull LatLong latLong) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(latLong, "latLong");
            this.label = label;
            this.latLong = latLong;
        }

        public static /* synthetic */ MapMarker copy$default(MapMarker mapMarker, String str, LatLong latLong, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = mapMarker.label;
            }
            if ((i14 & 2) != 0) {
                latLong = mapMarker.latLong;
            }
            return mapMarker.copy(str, latLong);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final LatLong getLatLong() {
            return this.latLong;
        }

        @NotNull
        public final MapMarker copy(@NotNull String label, @NotNull LatLong latLong) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(latLong, "latLong");
            return new MapMarker(label, latLong);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapMarker)) {
                return false;
            }
            MapMarker mapMarker = (MapMarker) other;
            return Intrinsics.m123810e(this.label, mapMarker.label) && Intrinsics.m123810e(this.latLong, mapMarker.latLong);
        }

        @NotNull
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        public final LatLong getLatLong() {
            return this.latLong;
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.latLong.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapMarker(label=" + this.label + ", latLong=" + this.latLong + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Message;", "", GrowthMobileProviderImpl.MESSAGE, "", "theme", "Lcom/expedia/bookings/apollographql/type/Theme;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/Theme;)V", "getMessage", "()Ljava/lang/String;", "getTheme", "()Lcom/expedia/bookings/apollographql/type/Theme;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Message {
        private final String message;
        private final Theme theme;

        public Message(String str, Theme theme) {
            this.message = str;
            this.theme = theme;
        }

        public static /* synthetic */ Message copy$default(Message message, String str, Theme theme, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = message.message;
            }
            if ((i14 & 2) != 0) {
                theme = message.theme;
            }
            return message.copy(str, theme);
        }

        /* renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* renamed from: component2, reason: from getter */
        public final Theme getTheme() {
            return this.theme;
        }

        @NotNull
        public final Message copy(String message, Theme theme) {
            return new Message(message, theme);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Message)) {
                return false;
            }
            Message message = (Message) other;
            return Intrinsics.m123810e(this.message, message.message) && this.theme == message.theme;
        }

        public final String getMessage() {
            return this.message;
        }

        public final Theme getTheme() {
            return this.theme;
        }

        public int hashCode() {
            String str = this.message;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Theme theme = this.theme;
            return iHashCode + (theme != null ? theme.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Message(message=" + this.message + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Neighborhood;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Neighborhood {

        @NotNull
        private final String name;

        public Neighborhood(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public static /* synthetic */ Neighborhood copy$default(Neighborhood neighborhood, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = neighborhood.name;
            }
            return neighborhood.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final Neighborhood copy(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Neighborhood(name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Neighborhood) && Intrinsics.m123810e(this.name, ((Neighborhood) other).name);
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return "Neighborhood(name=" + this.name + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferBadge;", "", "__typename", "", "propertyOfferBadge", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyOfferBadge;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyOfferBadge;)V", "get__typename", "()Ljava/lang/String;", "getPropertyOfferBadge", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyOfferBadge;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OfferBadge {

        @NotNull
        private final String __typename;

        @NotNull
        private final PropertyOfferBadge propertyOfferBadge;

        public OfferBadge(@NotNull String __typename, @NotNull PropertyOfferBadge propertyOfferBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyOfferBadge, "propertyOfferBadge");
            this.__typename = __typename;
            this.propertyOfferBadge = propertyOfferBadge;
        }

        public static /* synthetic */ OfferBadge copy$default(OfferBadge offerBadge, String str, PropertyOfferBadge propertyOfferBadge, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = offerBadge.__typename;
            }
            if ((i14 & 2) != 0) {
                propertyOfferBadge = offerBadge.propertyOfferBadge;
            }
            return offerBadge.copy(str, propertyOfferBadge);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PropertyOfferBadge getPropertyOfferBadge() {
            return this.propertyOfferBadge;
        }

        @NotNull
        public final OfferBadge copy(@NotNull String __typename, @NotNull PropertyOfferBadge propertyOfferBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyOfferBadge, "propertyOfferBadge");
            return new OfferBadge(__typename, propertyOfferBadge);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OfferBadge)) {
                return false;
            }
            OfferBadge offerBadge = (OfferBadge) other;
            return Intrinsics.m123810e(this.__typename, offerBadge.__typename) && Intrinsics.m123810e(this.propertyOfferBadge, offerBadge.propertyOfferBadge);
        }

        @NotNull
        public final PropertyOfferBadge getPropertyOfferBadge() {
            return this.propertyOfferBadge;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyOfferBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferBadge(__typename=" + this.__typename + ", propertyOfferBadge=" + this.propertyOfferBadge + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$OfferSummary;", "", C20312i.f69494e, "", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Message;", "<init>", "(Ljava/util/List;)V", "getMessages", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OfferSummary {
        private final List<Message> messages;

        public OfferSummary(List<Message> list) {
            this.messages = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OfferSummary copy$default(OfferSummary offerSummary, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = offerSummary.messages;
            }
            return offerSummary.copy(list);
        }

        public final List<Message> component1() {
            return this.messages;
        }

        @NotNull
        public final OfferSummary copy(List<Message> messages) {
            return new OfferSummary(messages);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OfferSummary) && Intrinsics.m123810e(this.messages, ((OfferSummary) other).messages);
        }

        public final List<Message> getMessages() {
            return this.messages;
        }

        public int hashCode() {
            List<Message> list = this.messages;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferSummary(messages=" + this.messages + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Option;", "", "__typename", "", "propertyPriceOptionData", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData;)V", "get__typename", "()Ljava/lang/String;", "getPropertyPriceOptionData", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Option {

        @NotNull
        private final String __typename;

        @NotNull
        private final PropertyPriceOptionData propertyPriceOptionData;

        public Option(@NotNull String __typename, @NotNull PropertyPriceOptionData propertyPriceOptionData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPriceOptionData, "propertyPriceOptionData");
            this.__typename = __typename;
            this.propertyPriceOptionData = propertyPriceOptionData;
        }

        public static /* synthetic */ Option copy$default(Option option, String str, PropertyPriceOptionData propertyPriceOptionData, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = option.__typename;
            }
            if ((i14 & 2) != 0) {
                propertyPriceOptionData = option.propertyPriceOptionData;
            }
            return option.copy(str, propertyPriceOptionData);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PropertyPriceOptionData getPropertyPriceOptionData() {
            return this.propertyPriceOptionData;
        }

        @NotNull
        public final Option copy(@NotNull String __typename, @NotNull PropertyPriceOptionData propertyPriceOptionData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPriceOptionData, "propertyPriceOptionData");
            return new Option(__typename, propertyPriceOptionData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.propertyPriceOptionData, option.propertyPriceOptionData);
        }

        @NotNull
        public final PropertyPriceOptionData getPropertyPriceOptionData() {
            return this.propertyPriceOptionData;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyPriceOptionData.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", propertyPriceOptionData=" + this.propertyPriceOptionData + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Option1;", "", "__typename", "", "propertyPriceOptionData", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData;)V", "get__typename", "()Ljava/lang/String;", "getPropertyPriceOptionData", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Option1 {

        @NotNull
        private final String __typename;

        @NotNull
        private final PropertyPriceOptionData propertyPriceOptionData;

        public Option1(@NotNull String __typename, @NotNull PropertyPriceOptionData propertyPriceOptionData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPriceOptionData, "propertyPriceOptionData");
            this.__typename = __typename;
            this.propertyPriceOptionData = propertyPriceOptionData;
        }

        public static /* synthetic */ Option1 copy$default(Option1 option1, String str, PropertyPriceOptionData propertyPriceOptionData, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = option1.__typename;
            }
            if ((i14 & 2) != 0) {
                propertyPriceOptionData = option1.propertyPriceOptionData;
            }
            return option1.copy(str, propertyPriceOptionData);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PropertyPriceOptionData getPropertyPriceOptionData() {
            return this.propertyPriceOptionData;
        }

        @NotNull
        public final Option1 copy(@NotNull String __typename, @NotNull PropertyPriceOptionData propertyPriceOptionData) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPriceOptionData, "propertyPriceOptionData");
            return new Option1(__typename, propertyPriceOptionData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option1)) {
                return false;
            }
            Option1 option1 = (Option1) other;
            return Intrinsics.m123810e(this.__typename, option1.__typename) && Intrinsics.m123810e(this.propertyPriceOptionData, option1.propertyPriceOptionData);
        }

        @NotNull
        public final PropertyPriceOptionData getPropertyPriceOptionData() {
            return this.propertyPriceOptionData;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyPriceOptionData.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option1(__typename=" + this.__typename + ", propertyPriceOptionData=" + this.propertyPriceOptionData + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PinnedDetails;", "", "heading", "", "<init>", "(Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PinnedDetails {

        @NotNull
        private final String heading;

        public PinnedDetails(@NotNull String heading) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            this.heading = heading;
        }

        public static /* synthetic */ PinnedDetails copy$default(PinnedDetails pinnedDetails, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = pinnedDetails.heading;
            }
            return pinnedDetails.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        public final PinnedDetails copy(@NotNull String heading) {
            Intrinsics.checkNotNullParameter(heading, "heading");
            return new PinnedDetails(heading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PinnedDetails) && Intrinsics.m123810e(this.heading, ((PinnedDetails) other).heading);
        }

        @NotNull
        public final String getHeading() {
            return this.heading;
        }

        public int hashCode() {
            return this.heading.hashCode();
        }

        @NotNull
        public String toString() {
            return "PinnedDetails(heading=" + this.heading + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Price;", "", UrlParamsAndKeys.optionsParam, "", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Option;", "priceMessaging", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceMessaging;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getOptions", "()Ljava/util/List;", "getPriceMessaging", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Price {
        private final List<Option> options;
        private final List<PriceMessaging> priceMessaging;

        public Price(List<Option> list, List<PriceMessaging> list2) {
            this.options = list;
            this.priceMessaging = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Price copy$default(Price price, List list, List list2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = price.options;
            }
            if ((i14 & 2) != 0) {
                list2 = price.priceMessaging;
            }
            return price.copy(list, list2);
        }

        public final List<Option> component1() {
            return this.options;
        }

        public final List<PriceMessaging> component2() {
            return this.priceMessaging;
        }

        @NotNull
        public final Price copy(List<Option> options, List<PriceMessaging> priceMessaging) {
            return new Price(options, priceMessaging);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Price)) {
                return false;
            }
            Price price = (Price) other;
            return Intrinsics.m123810e(this.options, price.options) && Intrinsics.m123810e(this.priceMessaging, price.priceMessaging);
        }

        public final List<Option> getOptions() {
            return this.options;
        }

        public final List<PriceMessaging> getPriceMessaging() {
            return this.priceMessaging;
        }

        public int hashCode() {
            List<Option> list = this.options;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<PriceMessaging> list2 = this.priceMessaging;
            return iHashCode + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Price(options=" + this.options + ", priceMessaging=" + this.priceMessaging + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceAfterLoyaltyPointsApplied;", "", UrlParamsAndKeys.optionsParam, "", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Option1;", "<init>", "(Ljava/util/List;)V", "getOptions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PriceAfterLoyaltyPointsApplied {
        private final List<Option1> options;

        public PriceAfterLoyaltyPointsApplied(List<Option1> list) {
            this.options = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PriceAfterLoyaltyPointsApplied copy$default(PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = priceAfterLoyaltyPointsApplied.options;
            }
            return priceAfterLoyaltyPointsApplied.copy(list);
        }

        public final List<Option1> component1() {
            return this.options;
        }

        @NotNull
        public final PriceAfterLoyaltyPointsApplied copy(List<Option1> options) {
            return new PriceAfterLoyaltyPointsApplied(options);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriceAfterLoyaltyPointsApplied) && Intrinsics.m123810e(this.options, ((PriceAfterLoyaltyPointsApplied) other).options);
        }

        public final List<Option1> getOptions() {
            return this.options;
        }

        public int hashCode() {
            List<Option1> list = this.options;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceAfterLoyaltyPointsApplied(options=" + this.options + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PriceMessaging;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PriceMessaging {

        @NotNull
        private final String value;

        public PriceMessaging(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ PriceMessaging copy$default(PriceMessaging priceMessaging, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = priceMessaging.value;
            }
            return priceMessaging.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final PriceMessaging copy(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new PriceMessaging(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PriceMessaging) && Intrinsics.m123810e(this.value, ((PriceMessaging) other).value);
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceMessaging(value=" + this.value + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyFee;", "", "type", "Lcom/expedia/bookings/apollographql/type/FeeType;", "<init>", "(Lcom/expedia/bookings/apollographql/type/FeeType;)V", "getType", "()Lcom/expedia/bookings/apollographql/type/FeeType;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PropertyFee {
        private final FeeType type;

        public PropertyFee(FeeType feeType) {
            this.type = feeType;
        }

        public static /* synthetic */ PropertyFee copy$default(PropertyFee propertyFee, FeeType feeType, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                feeType = propertyFee.type;
            }
            return propertyFee.copy(feeType);
        }

        /* renamed from: component1, reason: from getter */
        public final FeeType getType() {
            return this.type;
        }

        @NotNull
        public final PropertyFee copy(FeeType type) {
            return new PropertyFee(type);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertyFee) && this.type == ((PropertyFee) other).type;
        }

        public final FeeType getType() {
            return this.type;
        }

        public int hashCode() {
            FeeType feeType = this.type;
            if (feeType == null) {
                return 0;
            }
            return feeType.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyFee(type=" + this.type + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$PropertyImage;", "", "__typename", "", "propertyImageInfo", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo;)V", "get__typename", "()Ljava/lang/String;", "getPropertyImageInfo", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyImageInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PropertyImage {

        @NotNull
        private final String __typename;

        @NotNull
        private final PropertyImageInfo propertyImageInfo;

        public PropertyImage(@NotNull String __typename, @NotNull PropertyImageInfo propertyImageInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyImageInfo, "propertyImageInfo");
            this.__typename = __typename;
            this.propertyImageInfo = propertyImageInfo;
        }

        public static /* synthetic */ PropertyImage copy$default(PropertyImage propertyImage, String str, PropertyImageInfo propertyImageInfo, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = propertyImage.__typename;
            }
            if ((i14 & 2) != 0) {
                propertyImageInfo = propertyImage.propertyImageInfo;
            }
            return propertyImage.copy(str, propertyImageInfo);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PropertyImageInfo getPropertyImageInfo() {
            return this.propertyImageInfo;
        }

        @NotNull
        public final PropertyImage copy(@NotNull String __typename, @NotNull PropertyImageInfo propertyImageInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyImageInfo, "propertyImageInfo");
            return new PropertyImage(__typename, propertyImageInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyImage)) {
                return false;
            }
            PropertyImage propertyImage = (PropertyImage) other;
            return Intrinsics.m123810e(this.__typename, propertyImage.__typename) && Intrinsics.m123810e(this.propertyImageInfo, propertyImage.propertyImageInfo);
        }

        @NotNull
        public final PropertyImageInfo getPropertyImageInfo() {
            return this.propertyImageInfo;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyImageInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyImage(__typename=" + this.__typename + ", propertyImageInfo=" + this.propertyImageInfo + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Reviews;", "", "score", "", "total", "", "<init>", "(Ljava/lang/Double;Ljava/lang/Integer;)V", "getScore", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getTotal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Integer;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$Reviews;", "equals", "", "other", "hashCode", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Reviews {
        private final Double score;
        private final Integer total;

        public Reviews(Double d14, Integer num) {
            this.score = d14;
            this.total = num;
        }

        public static /* synthetic */ Reviews copy$default(Reviews reviews, Double d14, Integer num, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                d14 = reviews.score;
            }
            if ((i14 & 2) != 0) {
                num = reviews.total;
            }
            return reviews.copy(d14, num);
        }

        /* renamed from: component1, reason: from getter */
        public final Double getScore() {
            return this.score;
        }

        /* renamed from: component2, reason: from getter */
        public final Integer getTotal() {
            return this.total;
        }

        @NotNull
        public final Reviews copy(Double score, Integer total) {
            return new Reviews(score, total);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Reviews)) {
                return false;
            }
            Reviews reviews = (Reviews) other;
            return Intrinsics.m123810e(this.score, reviews.score) && Intrinsics.m123810e(this.total, reviews.total);
        }

        public final Double getScore() {
            return this.score;
        }

        public final Integer getTotal() {
            return this.total;
        }

        public int hashCode() {
            Double d14 = this.score;
            int iHashCode = (d14 == null ? 0 : d14.hashCode()) * 31;
            Integer num = this.total;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Reviews(score=" + this.score + ", total=" + this.total + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$SponsoredListing;", "", "impressionTrackingUrl", "", "hotelImage", Constants.TRACKING_INFO, "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;)V", "getImpressionTrackingUrl", "()Ljava/lang/String;", "getHotelImage", "getTrackingInfo", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SponsoredListing {
        private final String hotelImage;
        private final String impressionTrackingUrl;

        @NotNull
        private final TrackingInfo trackingInfo;

        public SponsoredListing(String str, String str2, @NotNull TrackingInfo trackingInfo) {
            Intrinsics.checkNotNullParameter(trackingInfo, "trackingInfo");
            this.impressionTrackingUrl = str;
            this.hotelImage = str2;
            this.trackingInfo = trackingInfo;
        }

        public static /* synthetic */ SponsoredListing copy$default(SponsoredListing sponsoredListing, String str, String str2, TrackingInfo trackingInfo, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = sponsoredListing.impressionTrackingUrl;
            }
            if ((i14 & 2) != 0) {
                str2 = sponsoredListing.hotelImage;
            }
            if ((i14 & 4) != 0) {
                trackingInfo = sponsoredListing.trackingInfo;
            }
            return sponsoredListing.copy(str, str2, trackingInfo);
        }

        /* renamed from: component1, reason: from getter */
        public final String getImpressionTrackingUrl() {
            return this.impressionTrackingUrl;
        }

        /* renamed from: component2, reason: from getter */
        public final String getHotelImage() {
            return this.hotelImage;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final TrackingInfo getTrackingInfo() {
            return this.trackingInfo;
        }

        @NotNull
        public final SponsoredListing copy(String impressionTrackingUrl, String hotelImage, @NotNull TrackingInfo trackingInfo) {
            Intrinsics.checkNotNullParameter(trackingInfo, "trackingInfo");
            return new SponsoredListing(impressionTrackingUrl, hotelImage, trackingInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SponsoredListing)) {
                return false;
            }
            SponsoredListing sponsoredListing = (SponsoredListing) other;
            return Intrinsics.m123810e(this.impressionTrackingUrl, sponsoredListing.impressionTrackingUrl) && Intrinsics.m123810e(this.hotelImage, sponsoredListing.hotelImage) && Intrinsics.m123810e(this.trackingInfo, sponsoredListing.trackingInfo);
        }

        public final String getHotelImage() {
            return this.hotelImage;
        }

        public final String getImpressionTrackingUrl() {
            return this.impressionTrackingUrl;
        }

        @NotNull
        public final TrackingInfo getTrackingInfo() {
            return this.trackingInfo;
        }

        public int hashCode() {
            String str = this.impressionTrackingUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.hotelImage;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.trackingInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "SponsoredListing(impressionTrackingUrl=" + this.impressionTrackingUrl + ", hotelImage=" + this.hotelImage + ", trackingInfo=" + this.trackingInfo + ")";
        }
    }

    /* compiled from: PropertyData.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J[\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyData$TrackingInfo;", "", "beaconIssued", "", "candidateHmGuid", "position", "rank", "slots", "testVersionOverride", "trackingData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBeaconIssued", "()Ljava/lang/String;", "getCandidateHmGuid", "getPosition", "getRank", "getSlots", "getTestVersionOverride", "getTrackingData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TrackingInfo {
        private final String beaconIssued;
        private final String candidateHmGuid;
        private final String position;
        private final String rank;
        private final String slots;
        private final String testVersionOverride;

        @NotNull
        private final String trackingData;

        public TrackingInfo(String str, String str2, String str3, String str4, String str5, String str6, @NotNull String trackingData) {
            Intrinsics.checkNotNullParameter(trackingData, "trackingData");
            this.beaconIssued = str;
            this.candidateHmGuid = str2;
            this.position = str3;
            this.rank = str4;
            this.slots = str5;
            this.testVersionOverride = str6;
            this.trackingData = trackingData;
        }

        public static /* synthetic */ TrackingInfo copy$default(TrackingInfo trackingInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = trackingInfo.beaconIssued;
            }
            if ((i14 & 2) != 0) {
                str2 = trackingInfo.candidateHmGuid;
            }
            if ((i14 & 4) != 0) {
                str3 = trackingInfo.position;
            }
            if ((i14 & 8) != 0) {
                str4 = trackingInfo.rank;
            }
            if ((i14 & 16) != 0) {
                str5 = trackingInfo.slots;
            }
            if ((i14 & 32) != 0) {
                str6 = trackingInfo.testVersionOverride;
            }
            if ((i14 & 64) != 0) {
                str7 = trackingInfo.trackingData;
            }
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            String str11 = str3;
            return trackingInfo.copy(str, str2, str11, str4, str10, str8, str9);
        }

        /* renamed from: component1, reason: from getter */
        public final String getBeaconIssued() {
            return this.beaconIssued;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCandidateHmGuid() {
            return this.candidateHmGuid;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPosition() {
            return this.position;
        }

        /* renamed from: component4, reason: from getter */
        public final String getRank() {
            return this.rank;
        }

        /* renamed from: component5, reason: from getter */
        public final String getSlots() {
            return this.slots;
        }

        /* renamed from: component6, reason: from getter */
        public final String getTestVersionOverride() {
            return this.testVersionOverride;
        }

        @NotNull
        /* renamed from: component7, reason: from getter */
        public final String getTrackingData() {
            return this.trackingData;
        }

        @NotNull
        public final TrackingInfo copy(String beaconIssued, String candidateHmGuid, String position, String rank, String slots, String testVersionOverride, @NotNull String trackingData) {
            Intrinsics.checkNotNullParameter(trackingData, "trackingData");
            return new TrackingInfo(beaconIssued, candidateHmGuid, position, rank, slots, testVersionOverride, trackingData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackingInfo)) {
                return false;
            }
            TrackingInfo trackingInfo = (TrackingInfo) other;
            return Intrinsics.m123810e(this.beaconIssued, trackingInfo.beaconIssued) && Intrinsics.m123810e(this.candidateHmGuid, trackingInfo.candidateHmGuid) && Intrinsics.m123810e(this.position, trackingInfo.position) && Intrinsics.m123810e(this.rank, trackingInfo.rank) && Intrinsics.m123810e(this.slots, trackingInfo.slots) && Intrinsics.m123810e(this.testVersionOverride, trackingInfo.testVersionOverride) && Intrinsics.m123810e(this.trackingData, trackingInfo.trackingData);
        }

        public final String getBeaconIssued() {
            return this.beaconIssued;
        }

        public final String getCandidateHmGuid() {
            return this.candidateHmGuid;
        }

        public final String getPosition() {
            return this.position;
        }

        public final String getRank() {
            return this.rank;
        }

        public final String getSlots() {
            return this.slots;
        }

        public final String getTestVersionOverride() {
            return this.testVersionOverride;
        }

        @NotNull
        public final String getTrackingData() {
            return this.trackingData;
        }

        public int hashCode() {
            String str = this.beaconIssued;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.candidateHmGuid;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.position;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.rank;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.slots;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.testVersionOverride;
            return ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.trackingData.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrackingInfo(beaconIssued=" + this.beaconIssued + ", candidateHmGuid=" + this.candidateHmGuid + ", position=" + this.position + ", rank=" + this.rank + ", slots=" + this.slots + ", testVersionOverride=" + this.testVersionOverride + ", trackingData=" + this.trackingData + ")";
        }
    }

    public PropertyData(@NotNull String id4, List<FeaturedMessage> list, @NotNull String name, @NotNull Availability availability, PropertyImage propertyImage, @NotNull DestinationInfo destinationInfo, LegalDisclaimer legalDisclaimer, ListingFooter listingFooter, MapMarker mapMarker, Neighborhood neighborhood, OfferBadge offerBadge, @NotNull OfferSummary offerSummary, PinnedDetails pinnedDetails, Price price, PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied, List<PropertyFee> list2, @NotNull Reviews reviews, SponsoredListing sponsoredListing, Double d14, List<String> list3) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(availability, "availability");
        Intrinsics.checkNotNullParameter(destinationInfo, "destinationInfo");
        Intrinsics.checkNotNullParameter(offerSummary, "offerSummary");
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        this.id = id4;
        this.featuredMessages = list;
        this.name = name;
        this.availability = availability;
        this.propertyImage = propertyImage;
        this.destinationInfo = destinationInfo;
        this.legalDisclaimer = legalDisclaimer;
        this.listingFooter = listingFooter;
        this.mapMarker = mapMarker;
        this.neighborhood = neighborhood;
        this.offerBadge = offerBadge;
        this.offerSummary = offerSummary;
        this.pinnedDetails = pinnedDetails;
        this.price = price;
        this.priceAfterLoyaltyPointsApplied = priceAfterLoyaltyPointsApplied;
        this.propertyFees = list2;
        this.reviews = reviews;
        this.sponsoredListing = sponsoredListing;
        this.star = d14;
        this.supportingMessages = list3;
    }

    public static /* synthetic */ PropertyData copy$default(PropertyData propertyData, String str, List list, String str2, Availability availability, PropertyImage propertyImage, DestinationInfo destinationInfo, LegalDisclaimer legalDisclaimer, ListingFooter listingFooter, MapMarker mapMarker, Neighborhood neighborhood, OfferBadge offerBadge, OfferSummary offerSummary, PinnedDetails pinnedDetails, Price price, PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied, List list2, Reviews reviews, SponsoredListing sponsoredListing, Double d14, List list3, int i14, Object obj) {
        List list4;
        Double d15;
        String str3 = (i14 & 1) != 0 ? propertyData.id : str;
        List list5 = (i14 & 2) != 0 ? propertyData.featuredMessages : list;
        String str4 = (i14 & 4) != 0 ? propertyData.name : str2;
        Availability availability2 = (i14 & 8) != 0 ? propertyData.availability : availability;
        PropertyImage propertyImage2 = (i14 & 16) != 0 ? propertyData.propertyImage : propertyImage;
        DestinationInfo destinationInfo2 = (i14 & 32) != 0 ? propertyData.destinationInfo : destinationInfo;
        LegalDisclaimer legalDisclaimer2 = (i14 & 64) != 0 ? propertyData.legalDisclaimer : legalDisclaimer;
        ListingFooter listingFooter2 = (i14 & 128) != 0 ? propertyData.listingFooter : listingFooter;
        MapMarker mapMarker2 = (i14 & 256) != 0 ? propertyData.mapMarker : mapMarker;
        Neighborhood neighborhood2 = (i14 & 512) != 0 ? propertyData.neighborhood : neighborhood;
        OfferBadge offerBadge2 = (i14 & 1024) != 0 ? propertyData.offerBadge : offerBadge;
        OfferSummary offerSummary2 = (i14 & 2048) != 0 ? propertyData.offerSummary : offerSummary;
        PinnedDetails pinnedDetails2 = (i14 & 4096) != 0 ? propertyData.pinnedDetails : pinnedDetails;
        Price price2 = (i14 & Segment.SIZE) != 0 ? propertyData.price : price;
        String str5 = str3;
        PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied2 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? propertyData.priceAfterLoyaltyPointsApplied : priceAfterLoyaltyPointsApplied;
        List list6 = (i14 & 32768) != 0 ? propertyData.propertyFees : list2;
        Reviews reviews2 = (i14 & 65536) != 0 ? propertyData.reviews : reviews;
        SponsoredListing sponsoredListing2 = (i14 & 131072) != 0 ? propertyData.sponsoredListing : sponsoredListing;
        Double d16 = (i14 & 262144) != 0 ? propertyData.star : d14;
        if ((i14 & 524288) != 0) {
            d15 = d16;
            list4 = propertyData.supportingMessages;
        } else {
            list4 = list3;
            d15 = d16;
        }
        return propertyData.copy(str5, list5, str4, availability2, propertyImage2, destinationInfo2, legalDisclaimer2, listingFooter2, mapMarker2, neighborhood2, offerBadge2, offerSummary2, pinnedDetails2, price2, priceAfterLoyaltyPointsApplied2, list6, reviews2, sponsoredListing2, d15, list4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final Neighborhood getNeighborhood() {
        return this.neighborhood;
    }

    /* renamed from: component11, reason: from getter */
    public final OfferBadge getOfferBadge() {
        return this.offerBadge;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final OfferSummary getOfferSummary() {
        return this.offerSummary;
    }

    /* renamed from: component13, reason: from getter */
    public final PinnedDetails getPinnedDetails() {
        return this.pinnedDetails;
    }

    /* renamed from: component14, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    /* renamed from: component15, reason: from getter */
    public final PriceAfterLoyaltyPointsApplied getPriceAfterLoyaltyPointsApplied() {
        return this.priceAfterLoyaltyPointsApplied;
    }

    public final List<PropertyFee> component16() {
        return this.propertyFees;
    }

    @NotNull
    /* renamed from: component17, reason: from getter */
    public final Reviews getReviews() {
        return this.reviews;
    }

    /* renamed from: component18, reason: from getter */
    public final SponsoredListing getSponsoredListing() {
        return this.sponsoredListing;
    }

    /* renamed from: component19, reason: from getter */
    public final Double getStar() {
        return this.star;
    }

    public final List<FeaturedMessage> component2() {
        return this.featuredMessages;
    }

    public final List<String> component20() {
        return this.supportingMessages;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Availability getAvailability() {
        return this.availability;
    }

    /* renamed from: component5, reason: from getter */
    public final PropertyImage getPropertyImage() {
        return this.propertyImage;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final DestinationInfo getDestinationInfo() {
        return this.destinationInfo;
    }

    /* renamed from: component7, reason: from getter */
    public final LegalDisclaimer getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    /* renamed from: component8, reason: from getter */
    public final ListingFooter getListingFooter() {
        return this.listingFooter;
    }

    /* renamed from: component9, reason: from getter */
    public final MapMarker getMapMarker() {
        return this.mapMarker;
    }

    @NotNull
    public final PropertyData copy(@NotNull String id4, List<FeaturedMessage> featuredMessages, @NotNull String name, @NotNull Availability availability, PropertyImage propertyImage, @NotNull DestinationInfo destinationInfo, LegalDisclaimer legalDisclaimer, ListingFooter listingFooter, MapMarker mapMarker, Neighborhood neighborhood, OfferBadge offerBadge, @NotNull OfferSummary offerSummary, PinnedDetails pinnedDetails, Price price, PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied, List<PropertyFee> propertyFees, @NotNull Reviews reviews, SponsoredListing sponsoredListing, Double star, List<String> supportingMessages) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(availability, "availability");
        Intrinsics.checkNotNullParameter(destinationInfo, "destinationInfo");
        Intrinsics.checkNotNullParameter(offerSummary, "offerSummary");
        Intrinsics.checkNotNullParameter(reviews, "reviews");
        return new PropertyData(id4, featuredMessages, name, availability, propertyImage, destinationInfo, legalDisclaimer, listingFooter, mapMarker, neighborhood, offerBadge, offerSummary, pinnedDetails, price, priceAfterLoyaltyPointsApplied, propertyFees, reviews, sponsoredListing, star, supportingMessages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyData)) {
            return false;
        }
        PropertyData propertyData = (PropertyData) other;
        return Intrinsics.m123810e(this.id, propertyData.id) && Intrinsics.m123810e(this.featuredMessages, propertyData.featuredMessages) && Intrinsics.m123810e(this.name, propertyData.name) && Intrinsics.m123810e(this.availability, propertyData.availability) && Intrinsics.m123810e(this.propertyImage, propertyData.propertyImage) && Intrinsics.m123810e(this.destinationInfo, propertyData.destinationInfo) && Intrinsics.m123810e(this.legalDisclaimer, propertyData.legalDisclaimer) && Intrinsics.m123810e(this.listingFooter, propertyData.listingFooter) && Intrinsics.m123810e(this.mapMarker, propertyData.mapMarker) && Intrinsics.m123810e(this.neighborhood, propertyData.neighborhood) && Intrinsics.m123810e(this.offerBadge, propertyData.offerBadge) && Intrinsics.m123810e(this.offerSummary, propertyData.offerSummary) && Intrinsics.m123810e(this.pinnedDetails, propertyData.pinnedDetails) && Intrinsics.m123810e(this.price, propertyData.price) && Intrinsics.m123810e(this.priceAfterLoyaltyPointsApplied, propertyData.priceAfterLoyaltyPointsApplied) && Intrinsics.m123810e(this.propertyFees, propertyData.propertyFees) && Intrinsics.m123810e(this.reviews, propertyData.reviews) && Intrinsics.m123810e(this.sponsoredListing, propertyData.sponsoredListing) && Intrinsics.m123810e(this.star, propertyData.star) && Intrinsics.m123810e(this.supportingMessages, propertyData.supportingMessages);
    }

    @NotNull
    public final Availability getAvailability() {
        return this.availability;
    }

    @NotNull
    public final DestinationInfo getDestinationInfo() {
        return this.destinationInfo;
    }

    public final List<FeaturedMessage> getFeaturedMessages() {
        return this.featuredMessages;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final LegalDisclaimer getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    public final ListingFooter getListingFooter() {
        return this.listingFooter;
    }

    public final MapMarker getMapMarker() {
        return this.mapMarker;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final Neighborhood getNeighborhood() {
        return this.neighborhood;
    }

    public final OfferBadge getOfferBadge() {
        return this.offerBadge;
    }

    @NotNull
    public final OfferSummary getOfferSummary() {
        return this.offerSummary;
    }

    public final PinnedDetails getPinnedDetails() {
        return this.pinnedDetails;
    }

    public final Price getPrice() {
        return this.price;
    }

    public final PriceAfterLoyaltyPointsApplied getPriceAfterLoyaltyPointsApplied() {
        return this.priceAfterLoyaltyPointsApplied;
    }

    public final List<PropertyFee> getPropertyFees() {
        return this.propertyFees;
    }

    public final PropertyImage getPropertyImage() {
        return this.propertyImage;
    }

    @NotNull
    public final Reviews getReviews() {
        return this.reviews;
    }

    public final SponsoredListing getSponsoredListing() {
        return this.sponsoredListing;
    }

    public final Double getStar() {
        return this.star;
    }

    public final List<String> getSupportingMessages() {
        return this.supportingMessages;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        List<FeaturedMessage> list = this.featuredMessages;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.name.hashCode()) * 31) + this.availability.hashCode()) * 31;
        PropertyImage propertyImage = this.propertyImage;
        int iHashCode3 = (((iHashCode2 + (propertyImage == null ? 0 : propertyImage.hashCode())) * 31) + this.destinationInfo.hashCode()) * 31;
        LegalDisclaimer legalDisclaimer = this.legalDisclaimer;
        int iHashCode4 = (iHashCode3 + (legalDisclaimer == null ? 0 : legalDisclaimer.hashCode())) * 31;
        ListingFooter listingFooter = this.listingFooter;
        int iHashCode5 = (iHashCode4 + (listingFooter == null ? 0 : listingFooter.hashCode())) * 31;
        MapMarker mapMarker = this.mapMarker;
        int iHashCode6 = (iHashCode5 + (mapMarker == null ? 0 : mapMarker.hashCode())) * 31;
        Neighborhood neighborhood = this.neighborhood;
        int iHashCode7 = (iHashCode6 + (neighborhood == null ? 0 : neighborhood.hashCode())) * 31;
        OfferBadge offerBadge = this.offerBadge;
        int iHashCode8 = (((iHashCode7 + (offerBadge == null ? 0 : offerBadge.hashCode())) * 31) + this.offerSummary.hashCode()) * 31;
        PinnedDetails pinnedDetails = this.pinnedDetails;
        int iHashCode9 = (iHashCode8 + (pinnedDetails == null ? 0 : pinnedDetails.hashCode())) * 31;
        Price price = this.price;
        int iHashCode10 = (iHashCode9 + (price == null ? 0 : price.hashCode())) * 31;
        PriceAfterLoyaltyPointsApplied priceAfterLoyaltyPointsApplied = this.priceAfterLoyaltyPointsApplied;
        int iHashCode11 = (iHashCode10 + (priceAfterLoyaltyPointsApplied == null ? 0 : priceAfterLoyaltyPointsApplied.hashCode())) * 31;
        List<PropertyFee> list2 = this.propertyFees;
        int iHashCode12 = (((iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.reviews.hashCode()) * 31;
        SponsoredListing sponsoredListing = this.sponsoredListing;
        int iHashCode13 = (iHashCode12 + (sponsoredListing == null ? 0 : sponsoredListing.hashCode())) * 31;
        Double d14 = this.star;
        int iHashCode14 = (iHashCode13 + (d14 == null ? 0 : d14.hashCode())) * 31;
        List<String> list3 = this.supportingMessages;
        return iHashCode14 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyData(id=" + this.id + ", featuredMessages=" + this.featuredMessages + ", name=" + this.name + ", availability=" + this.availability + ", propertyImage=" + this.propertyImage + ", destinationInfo=" + this.destinationInfo + ", legalDisclaimer=" + this.legalDisclaimer + ", listingFooter=" + this.listingFooter + ", mapMarker=" + this.mapMarker + ", neighborhood=" + this.neighborhood + ", offerBadge=" + this.offerBadge + ", offerSummary=" + this.offerSummary + ", pinnedDetails=" + this.pinnedDetails + ", price=" + this.price + ", priceAfterLoyaltyPointsApplied=" + this.priceAfterLoyaltyPointsApplied + ", propertyFees=" + this.propertyFees + ", reviews=" + this.reviews + ", sponsoredListing=" + this.sponsoredListing + ", star=" + this.star + ", supportingMessages=" + this.supportingMessages + ")";
    }
}
