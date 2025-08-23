package com.expedia.bookings.apollographql.selections;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.apollographql.type.Coordinates;
import com.expedia.bookings.apollographql.type.GraphQLFloat;
import com.expedia.bookings.apollographql.type.GraphQLInt;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.Image;
import com.expedia.bookings.apollographql.type.PropertyDestinationInfo;
import com.expedia.bookings.apollographql.type.PropertyImage;
import com.expedia.bookings.apollographql.type.PropertyResultsSummary;
import com.expedia.bookings.apollographql.type.PropertyReviewsSummary;
import com.expedia.bookings.apollographql.type.PropertySearchListing;
import com.expedia.bookings.apollographql.type.PropertySearchResults;
import com.expedia.bookings.apollographql.type.Query;
import com.expedia.bookings.apollographql.type.Region;
import com.expedia.bookings.apollographql.type.SponsoredListing;
import com.expedia.bookings.apollographql.type.URL;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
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

/* compiled from: PropertySearchQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/selections/PropertySearchQuerySelections;", "", "<init>", "()V", "", "Lma/z;", "__latLong", "Ljava/util/List;", "__destinationInfo", "__reviews", "__image", "__propertyImage", "__sponsoredListing", "__onProperty", "__propertySearchListings", "__region", "__summary", "__propertySearch", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PropertySearchQuerySelections {

    @NotNull
    public static final PropertySearchQuerySelections INSTANCE = new PropertySearchQuerySelections();

    @NotNull
    private static final List<AbstractC46511z> __destinationInfo;

    @NotNull
    private static final List<AbstractC46511z> __image;

    @NotNull
    private static final List<AbstractC46511z> __latLong;

    @NotNull
    private static final List<AbstractC46511z> __onProperty;

    @NotNull
    private static final List<AbstractC46511z> __propertyImage;

    @NotNull
    private static final List<AbstractC46511z> __propertySearch;

    @NotNull
    private static final List<AbstractC46511z> __propertySearchListings;

    @NotNull
    private static final List<AbstractC46511z> __region;

    @NotNull
    private static final List<AbstractC46511z> __reviews;

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __sponsoredListing;

    @NotNull
    private static final List<AbstractC46511z> __summary;

    static {
        GraphQLFloat.Companion companion = GraphQLFloat.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a(C20311h.a.f69492b, C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a(C20311h.a.f69493c, C46503v.m146498b(companion.getType())).m146484c());
        __latLong = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(ShoppingDeeplinkValues.PARAMS_COORDINATES, Coordinates.INSTANCE.getType()).m146486e(listM123530q).m146484c());
        __destinationInfo = listM123518e;
        C46499t c46499tM146484c = new C46499t.a("score", companion.getType()).m146484c();
        GraphQLString.Companion companion2 = GraphQLString.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("localizedScore", companion2.getType()).m146484c();
        GraphQLInt.Companion companion3 = GraphQLInt.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("total", companion3.getType()).m146484c(), new C46499t.a("scoreDenominator", C46503v.m146498b(companion3.getType())).m146484c());
        __reviews = listM123530q2;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(URL.INSTANCE.getType())).m146484c());
        __image = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(Image.INSTANCE.getType())).m146486e(listM123518e2).m146484c());
        __propertyImage = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("id", companion2.getType()).m146484c());
        __sponsoredListing = listM123518e4;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("destinationInfo", C46503v.m146498b(PropertyDestinationInfo.INSTANCE.getType())).m146486e(listM123518e).m146484c(), new C46499t.a("id", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a("name", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a("regionId", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a(ProductDetailsComponentIdKt.REVIEWS_TEMPLATE_ID, C46503v.m146498b(PropertyReviewsSummary.INSTANCE.getType())).m146486e(listM123530q2).m146484c(), new C46499t.a("propertyImage", PropertyImage.INSTANCE.getType()).m146486e(listM123518e3).m146484c(), new C46499t.a("sponsoredListing", SponsoredListing.INSTANCE.getType()).m146486e(listM123518e4).m146484c());
        __onProperty = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion2.getType())).m146484c(), new C46501u.a("Property", C41062e.m123518e("Property")).m146496c(listM123530q3).m146494a());
        __propertySearchListings = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("name", C46503v.m146498b(companion2.getType())).m146484c(), new C46499t.a("shortName", C46503v.m146498b(companion2.getType())).m146484c());
        __region = listM123530q5;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("region", Region.INSTANCE.getType()).m146486e(listM123530q5).m146484c());
        __summary = listM123518e5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("propertySearchListings", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(PropertySearchListing.INSTANCE.getType())))).m146486e(listM123530q4).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C46503v.m146498b(PropertyResultsSummary.INSTANCE.getType())).m146486e(listM123518e5).m146484c());
        __propertySearch = listM123530q6;
        C46499t.a aVar = new C46499t.a(PropertySearchQuery.OPERATION_NAME, C46503v.m146498b(PropertySearchResults.INSTANCE.getType()));
        Query.Companion companion4 = Query.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion4.get__propertySearch_context()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion4.get__propertySearch_dateRange()).m146463b(new C46464b0("dateRange")).m146462a(), new C46491p.a(companion4.get__propertySearch_destination()).m146463b(new C46464b0("destination")).m146462a(), new C46491p.a(companion4.get__propertySearch_searchPagination()).m146463b(new C46464b0("pagination")).m146462a(), new C46491p.a(companion4.get__propertySearch_sort()).m146463b(new C46464b0(Constants.HOTEL_FILTER_SORT_KEY)).m146462a())).m146486e(listM123530q6).m146484c());
    }

    private PropertySearchQuerySelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
