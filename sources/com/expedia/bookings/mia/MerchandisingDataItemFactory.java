package com.expedia.bookings.mia;

import com.expedia.bookings.apollographql.MerchandisingCampaignOffersQuery;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingDataItemFactory.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J \u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H&J \u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/mia/MerchandisingDataItemFactory;", "", "createLoadingDataItems", "Lcom/expedia/bookings/mia/MerchandisingDataItem;", "createHeaderDataItem", "campaign", "Lcom/expedia/bookings/mia/CampaignDetails;", "createHotelOfferDataItem", "hotelOffer", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnHotelOfferItem;", "position", "", "createDestinationOfferDataItem", "destinationOffer", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$OnDestinationOfferItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface MerchandisingDataItemFactory {
    @NotNull
    MerchandisingDataItem createDestinationOfferDataItem(@NotNull MerchandisingCampaignOffersQuery.OnDestinationOfferItem destinationOffer, int position, @NotNull CampaignDetails campaign);

    @NotNull
    MerchandisingDataItem createHeaderDataItem(@NotNull CampaignDetails campaign);

    @NotNull
    MerchandisingDataItem createHotelOfferDataItem(@NotNull MerchandisingCampaignOffersQuery.OnHotelOfferItem hotelOffer, int position, @NotNull CampaignDetails campaign);

    @NotNull
    MerchandisingDataItem createLoadingDataItems();
}
