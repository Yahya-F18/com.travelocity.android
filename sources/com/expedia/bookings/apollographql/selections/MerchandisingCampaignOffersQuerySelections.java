package com.expedia.bookings.apollographql.selections;

import com.expedia.bookings.apollographql.fragment.selections.OfferDataFragmentSelections;
import com.expedia.bookings.apollographql.type.CampaignDescriptions;
import com.expedia.bookings.apollographql.type.CampaignDetail;
import com.expedia.bookings.apollographql.type.CampaignOfferBadge;
import com.expedia.bookings.apollographql.type.GraphQLFloat;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.Image;
import com.expedia.bookings.apollographql.type.OfferData;
import com.expedia.bookings.apollographql.type.OfferItem;
import com.expedia.bookings.apollographql.type.Query;
import com.expedia.bookings.apollographql.type.RecommendedCampaigns;
import com.expedia.bookings.apollographql.type.RecommendedType;
import com.expedia.bookings.apollographql.type.URL;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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

/* compiled from: MerchandisingCampaignOffersQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0007R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/selections/MerchandisingCampaignOffersQuerySelections;", "", "<init>", "()V", "", "Lma/z;", "__description", "Ljava/util/List;", "__image", "__lodgingOffer", "__onDestinationOfferItem", "__image1", "__discountBadge", "__lodgingOffer1", "__onHotelOfferItem", "__offers", "__campaigns", "__campaignRecommendations", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingCampaignOffersQuerySelections {

    @NotNull
    public static final MerchandisingCampaignOffersQuerySelections INSTANCE = new MerchandisingCampaignOffersQuerySelections();

    @NotNull
    private static final List<AbstractC46511z> __campaignRecommendations;

    @NotNull
    private static final List<AbstractC46511z> __campaigns;

    @NotNull
    private static final List<AbstractC46511z> __description;

    @NotNull
    private static final List<AbstractC46511z> __discountBadge;

    @NotNull
    private static final List<AbstractC46511z> __image;

    @NotNull
    private static final List<AbstractC46511z> __image1;

    @NotNull
    private static final List<AbstractC46511z> __lodgingOffer;

    @NotNull
    private static final List<AbstractC46511z> __lodgingOffer1;

    @NotNull
    private static final List<AbstractC46511z> __offers;

    @NotNull
    private static final List<AbstractC46511z> __onDestinationOfferItem;

    @NotNull
    private static final List<AbstractC46511z> __onHotelOfferItem;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("long", companion.getType()).m146484c());
        __description = listM123518e;
        URL.Companion companion2 = URL.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(companion2.getType())).m146484c());
        __image = listM123518e2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        C46501u.a aVar = new C46501u.a("OfferData", C41062e.m123518e("OfferData"));
        OfferDataFragmentSelections offerDataFragmentSelections = OfferDataFragmentSelections.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(offerDataFragmentSelections.get__root()).m146494a());
        __lodgingOffer = listM123530q;
        C46499t c46499tM146484c2 = new C46499t.a("name", C46503v.m146498b(companion.getType())).m146484c();
        Image.Companion companion3 = Image.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(companion3.getType())).m146486e(listM123518e2).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("dates", companion.getType()).m146484c();
        OfferData.Companion companion4 = OfferData.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("lodgingOffer", companion4.getType()).m146486e(listM123530q).m146484c());
        __onDestinationOfferItem = listM123530q2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(companion2.getType())).m146484c());
        __image1 = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.getType()).m146484c());
        __discountBadge = listM123518e4;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("OfferData", C41062e.m123518e("OfferData")).m146496c(offerDataFragmentSelections.get__root()).m146494a());
        __lodgingOffer1 = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("name", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(companion3.getType())).m146486e(listM123518e3).m146484c(), new C46499t.a("discountBadge", CampaignOfferBadge.INSTANCE.getType()).m146486e(listM123518e4).m146484c(), new C46499t.a("lodgingOffer", companion4.getType()).m146486e(listM123530q3).m146484c(), new C46499t.a("starRating", GraphQLFloat.INSTANCE.getType()).m146484c(), new C46499t.a("guestReviewRatingQualifierText", companion.getType()).m146484c(), new C46499t.a("guestReviewCount", companion.getType()).m146484c(), new C46499t.a("vipMessage", companion.getType()).m146484c(), new C46499t.a("dates", companion.getType()).m146484c(), new C46499t.a("location", companion.getType()).m146484c());
        __onHotelOfferItem = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("DestinationOfferItem", C41062e.m123518e("DestinationOfferItem")).m146496c(listM123530q2).m146494a(), new C46501u.a("HotelOfferItem", C41062e.m123518e("HotelOfferItem")).m146496c(listM123530q4).m146494a());
        __offers = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("headline", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("description", C46503v.m146498b(CampaignDescriptions.INSTANCE.getType())).m146486e(listM123518e).m146484c(), new C46499t.a("termsAndConditions", C46503v.m146498b(companion.getType())).m146484c(), new C46499t.a("recommendedType", C46503v.m146498b(RecommendedType.INSTANCE.getType())).m146484c(), new C46499t.a("offers", C46503v.m146497a(C46503v.m146498b(OfferItem.INSTANCE.getType()))).m146486e(listM123530q5).m146484c());
        __campaigns = listM123530q6;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("campaigns", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(CampaignDetail.INSTANCE.getType())))).m146486e(listM123530q6).m146484c());
        __campaignRecommendations = listM123518e5;
        C46499t.a aVar2 = new C46499t.a("campaignRecommendations", RecommendedCampaigns.INSTANCE.getType());
        Query.Companion companion5 = Query.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion5.get__campaignRecommendations_campaignIds()).m146463b(new C46464b0("campaignIds")).m146462a(), new C46491p.a(companion5.get__campaignRecommendations_context()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion5.get__campaignRecommendations_includeDeals()).m146463b(new C46464b0("includeDeals")).m146462a())).m146486e(listM123518e5).m146484c());
    }

    private MerchandisingCampaignOffersQuerySelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
