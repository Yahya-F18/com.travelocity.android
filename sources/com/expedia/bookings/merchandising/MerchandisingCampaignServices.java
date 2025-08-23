package com.expedia.bookings.merchandising;

import com.expedia.bookings.apollographql.MerchandisingCampaignOffersQuery;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;

/* compiled from: MerchandisingCampaignServices.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u0005H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/merchandising/MerchandisingCampaignServices;", "", "", "", "campaignIds", "Lws3/x;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Campaign;", "campaignsObserver", "", "fetchCampaignsWithOffers", "(Ljava/util/List;Lws3/x;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface MerchandisingCampaignServices {
    void fetchCampaignsWithOffers(@NotNull List<String> campaignIds, @NotNull InterfaceC80856x<List<MerchandisingCampaignOffersQuery.Campaign>> campaignsObserver);
}
