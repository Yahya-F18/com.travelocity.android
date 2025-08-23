package com.expedia.bookings.utils;

import com.expedia.bookings.apollographql.MerchandisingCampaignOffersQuery;
import com.expedia.bookings.merchandising.CampaignGraphQLExtensionsKt;
import com.expedia.bookings.mia.CampaignDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingCampaignUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/utils/MerchandisingCampaignUtil;", "", "<init>", "()V", "buildCampaignDetails", "Lcom/expedia/bookings/mia/CampaignDetails;", "campaign", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Campaign;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MerchandisingCampaignUtil {
    public static final int $stable = 0;

    @NotNull
    public static final MerchandisingCampaignUtil INSTANCE = new MerchandisingCampaignUtil();

    private MerchandisingCampaignUtil() {
    }

    public final CampaignDetails buildCampaignDetails(MerchandisingCampaignOffersQuery.Campaign campaign) {
        if (campaign == null) {
            return null;
        }
        List listSplit$default = StringsKt.split$default(campaign.getHeadline(), new String[]{"\\n"}, false, 0, 6, null);
        String string = listSplit$default.size() > 1 ? StringsKt.m130352t1((String) listSplit$default.get(0)).toString() : "";
        String string2 = StringsKt.m130352t1((String) (listSplit$default.size() > 1 ? listSplit$default.get(1) : listSplit$default.get(0))).toString();
        String id4 = campaign.getId();
        String str = campaign.getDescription().getLong();
        return new CampaignDetails(id4, string, string2, str == null ? "" : str, campaign.getTermsAndConditions(), CampaignGraphQLExtensionsKt.toOfferType(campaign.getRecommendedType()).toString());
    }
}
