package com.expedia.packages.udp.extensions;

import com.expedia.packages.data.Analytics;
import com.expedia.packages.data.ClickAnalytics;
import com.expedia.packages.data.PackagesUdpHotelDetailsHeader;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.Room;
import com.expedia.packages.shared.data.SelectedProducts;
import eg.PackageDetailsQuery;
import gg.PackagesFlightsInformationResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Date;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ax1;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPlacard;
import p587rx.AdditionalInformationPopover;
import p755xw.MishopUIText;
import p755xw.PropertyNaturalKey;
import sy.Offer;
import sy.PropertyPrice;
import sy.RatePlan;

/* compiled from: PackagesUdpExtensions.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00110\u0010*\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00110\u0010*\u00020\u0017¢\u0006\u0004\b\u0012\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u000f*\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00110\u0010*\u00020\u001b¢\u0006\u0004\b\u0012\u0010\u001cJ\u0019\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0010*\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0010*\u00020\u001d¢\u0006\u0004\b!\u0010 J\u0013\u0010\"\u001a\u0004\u0018\u00010\u001e*\u00020\u001d¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u0011*\u00020\u001d¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/packages/udp/extensions/PackagesUdpExtensions;", "", "<init>", "()V", "Leg/d$h;", "Lcom/expedia/packages/data/PackagesUdpHotelDetailsHeader;", "toHotelHeader", "(Leg/d$h;)Lcom/expedia/packages/data/PackagesUdpHotelDetailsHeader;", "Lsy/qt;", "", "toPriceToken", "(Lsy/qt;)Ljava/lang/String;", "Lcom/expedia/packages/shared/data/SelectedProducts;", "toSelectedProducts", "(Lsy/qt;)Lcom/expedia/packages/shared/data/SelectedProducts;", "Lcom/expedia/packages/data/ClickAnalytics;", "", "Lkotlin/Pair;", "toAnalytics", "(Lcom/expedia/packages/data/ClickAnalytics;)Ljava/util/List;", "Lke/l;", "toClientSideAnalytics", "(Lcom/expedia/packages/data/ClickAnalytics;)Lke/l;", "Lcom/expedia/packages/data/Analytics;", "(Lcom/expedia/packages/data/Analytics;)Ljava/util/List;", "toClickAnalytics", "(Lke/l;)Lcom/expedia/packages/data/ClickAnalytics;", "Lrx/q6$a;", "(Lrx/q6$a;)Ljava/util/List;", "Lgg/y;", "Llq/pc;", "toBannerData", "(Lgg/y;)Ljava/util/List;", "toMessagingCardsData", "toFlightsPlacardInfo", "(Lgg/y;)Llq/pc;", "toSplitTicketMessagingInfo", "(Lgg/y;)Lkotlin/Pair;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesUdpExtensions {
    public static final int $stable = 0;

    @NotNull
    public static final PackagesUdpExtensions INSTANCE = new PackagesUdpExtensions();

    private PackagesUdpExtensions() {
    }

    @NotNull
    public final List<Pair<String, String>> toAnalytics(@NotNull ClickAnalytics clickAnalytics) {
        Intrinsics.checkNotNullParameter(clickAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(clickAnalytics.getReferrerId(), clickAnalytics.getLinkName()));
    }

    public final List<FlightsPlacard> toBannerData(@NotNull PackagesFlightsInformationResponse c29919y) {
        Intrinsics.checkNotNullParameter(c29919y, "<this>");
        List<PackagesFlightsInformationResponse.Banner> listM89236a = c29919y.m89236a();
        if (listM89236a == null) {
            return null;
        }
        List<PackagesFlightsInformationResponse.Banner> list = listM89236a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PackagesFlightsInformationResponse.Banner) it.next()).getFlightsPlacard());
        }
        return arrayList;
    }

    @NotNull
    public final ClickAnalytics toClickAnalytics(ClientSideAnalytics clientSideAnalytics) {
        String referrerId;
        String linkName;
        String str = "";
        if (clientSideAnalytics == null || (referrerId = clientSideAnalytics.getReferrerId()) == null) {
            referrerId = "";
        }
        if (clientSideAnalytics != null && (linkName = clientSideAnalytics.getLinkName()) != null) {
            str = linkName;
        }
        return new ClickAnalytics(referrerId, str);
    }

    @NotNull
    public final ClientSideAnalytics toClientSideAnalytics(@NotNull ClickAnalytics clickAnalytics) {
        Intrinsics.checkNotNullParameter(clickAnalytics, "<this>");
        return new ClientSideAnalytics(clickAnalytics.getLinkName(), clickAnalytics.getReferrerId(), vr0.f205000g);
    }

    public final FlightsPlacard toFlightsPlacardInfo(@NotNull PackagesFlightsInformationResponse c29919y) {
        Intrinsics.checkNotNullParameter(c29919y, "<this>");
        PackagesFlightsInformationResponse.FreeCancellation gVarM89240e = c29919y.getFreeCancellation();
        if (gVarM89240e != null) {
            return gVarM89240e.getFlightsPlacard();
        }
        return null;
    }

    @NotNull
    public final PackagesUdpHotelDetailsHeader toHotelHeader(@NotNull PackageDetailsQuery.PackageDetails hVar) {
        PackageDetailsQuery.OnMishopUIProduct fVarM73331a;
        PackageDetailsQuery.Header dVarM73322a;
        List<PackageDetailsQuery.Secondary> listM73318c;
        PackageDetailsQuery.Secondary lVar;
        MishopUIText mishopUITextM73333a;
        PackageDetailsQuery.OnMishopUIProduct fVarM73331a2;
        PackageDetailsQuery.Header dVarM73322a2;
        PackageDetailsQuery.Primary jVarM73317b;
        Intrinsics.checkNotNullParameter(hVar, "<this>");
        PackageDetailsQuery.PropertyContent kVarM73327c = hVar.getPropertyContent();
        String text = null;
        String strM73330a = (kVarM73327c == null || (fVarM73331a2 = kVarM73327c.getOnMishopUIProduct()) == null || (dVarM73322a2 = fVarM73331a2.getHeader()) == null || (jVarM73317b = dVarM73322a2.getPrimary()) == null) ? null : jVarM73317b.getText();
        if (strM73330a == null) {
            strM73330a = "";
        }
        PackageDetailsQuery.PropertyContent kVarM73327c2 = hVar.getPropertyContent();
        if (kVarM73327c2 != null && (fVarM73331a = kVarM73327c2.getOnMishopUIProduct()) != null && (dVarM73322a = fVarM73331a.getHeader()) != null && (listM73318c = dVarM73322a.m73318c()) != null && (lVar = (PackageDetailsQuery.Secondary) CollectionsKt.firstOrNull(listM73318c)) != null && (mishopUITextM73333a = lVar.getMishopUIText()) != null) {
            text = mishopUITextM73333a.getText();
        }
        return new PackagesUdpHotelDetailsHeader(strM73330a, text);
    }

    public final List<FlightsPlacard> toMessagingCardsData(@NotNull PackagesFlightsInformationResponse c29919y) {
        Intrinsics.checkNotNullParameter(c29919y, "<this>");
        List<PackagesFlightsInformationResponse.MessagingCard> listM89242g = c29919y.m89242g();
        if (listM89242g == null) {
            return null;
        }
        List<PackagesFlightsInformationResponse.MessagingCard> list = listM89242g;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PackagesFlightsInformationResponse.MessagingCard) it.next()).getFlightsPlacard());
        }
        return arrayList;
    }

    @NotNull
    public final String toPriceToken(@NotNull RatePlan ratePlan) {
        Offer offer;
        Offer.Price price;
        PropertyPrice propertyPrice;
        Intrinsics.checkNotNullParameter(ratePlan, "<this>");
        RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(ratePlan.m221648q());
        String multiItemPriceToken = (priceDetail == null || (offer = priceDetail.getOffer()) == null || (price = offer.getPrice()) == null || (propertyPrice = price.getPropertyPrice()) == null) ? null : propertyPrice.getMultiItemPriceToken();
        return multiItemPriceToken == null ? "" : multiItemPriceToken;
    }

    public final SelectedProducts toSelectedProducts(@NotNull RatePlan ratePlan) {
        PropertyNaturalKey propertyNaturalKey;
        Offer offer;
        Intrinsics.checkNotNullParameter(ratePlan, "<this>");
        RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(ratePlan.m221648q());
        List<Offer.PropertyNaturalKey> listM219436v = (priceDetail == null || (offer = priceDetail.getOffer()) == null) ? null : offer.m219436v();
        if ((listM219436v != null ? (Offer.PropertyNaturalKey) CollectionsKt.m123361v0(listM219436v) : null) != null) {
            p755xw.PropertyNaturalKey propertyNaturalKey2 = ((Offer.PropertyNaturalKey) CollectionsKt.m123361v0(listM219436v)).getHotelOfferNaturalKey().getPropertyNaturalKey();
            List<PropertyNaturalKey.Room> listM265126j = propertyNaturalKey2.m265126j();
            ArrayList arrayList = new ArrayList();
            for (PropertyNaturalKey.Room room : listM265126j) {
                arrayList.add(new Room(room.getNumberOfAdults(), room.m265132a()));
            }
            Date date = propertyNaturalKey2.getCheckIn().getDate();
            Date date2 = propertyNaturalKey2.getCheckOut().getDate();
            com.expedia.packages.shared.data.Date date3 = new com.expedia.packages.shared.data.Date(date.getDay(), date.getMonth(), date.getYear());
            com.expedia.packages.shared.data.Date date4 = new com.expedia.packages.shared.data.Date(date2.getDay(), date2.getMonth(), date2.getYear());
            String id4 = propertyNaturalKey2.getId();
            ax1 inventoryType = propertyNaturalKey2.getInventoryType();
            Boolean noCreditCard = propertyNaturalKey2.getNoCreditCard();
            propertyNaturalKey = new com.expedia.packages.shared.data.PropertyNaturalKey(date3, date4, id4, inventoryType, noCreditCard != null ? noCreditCard.booleanValue() : false, propertyNaturalKey2.getRatePlanId(), propertyNaturalKey2.getRatePlanType(), propertyNaturalKey2.getRoomTypeId(), propertyNaturalKey2.getShoppingPath(), arrayList);
        } else {
            propertyNaturalKey = null;
        }
        if (propertyNaturalKey != null) {
            return new SelectedProducts(propertyNaturalKey, null, null, 4, null);
        }
        return null;
    }

    public final Pair<String, String> toSplitTicketMessagingInfo(@NotNull PackagesFlightsInformationResponse c29919y) {
        FlightsPlacard c44859pcM89271a;
        Intrinsics.checkNotNullParameter(c29919y, "<this>");
        PackagesFlightsInformationResponse.SeparateTicketBanner mVarM89245j = c29919y.getSeparateTicketBanner();
        if (mVarM89245j == null || (c44859pcM89271a = mVarM89245j.getFlightsPlacard()) == null) {
            return null;
        }
        String strM141539c = c44859pcM89271a.getFlightsPlacardFields().getHeading();
        if (strM141539c == null) {
            strM141539c = "";
        }
        return new Pair<>(strM141539c, c44859pcM89271a.getFlightsPlacardFields().getMessage());
    }

    @NotNull
    public final List<Pair<String, String>> toAnalytics(@NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(analytics.getReferrerId(), analytics.getLinkName()));
    }

    @NotNull
    public final List<Pair<String, String>> toAnalytics(@NotNull AdditionalInformationPopover.Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(analytics.getClientSideAnalytics().getReferrerId(), analytics.getClientSideAnalytics().getLinkName()));
    }
}
