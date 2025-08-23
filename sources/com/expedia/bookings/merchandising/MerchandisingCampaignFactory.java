package com.expedia.bookings.merchandising;

import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p483ol.CampaignRecommendationsQuery;

/* compiled from: MerchandisingCampaignFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/merchandising/MerchandisingCampaignFactory;", "", "Lol/a$b;", "campaign", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "createMerchCampaign", "(Lol/a$b;I)Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface MerchandisingCampaignFactory {
    @NotNull
    MerchandisingCampaign createMerchCampaign(@NotNull CampaignRecommendationsQuery.Campaign campaign, int index);
}
