package com.expedia.bookings.merchandising;

import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.services.repo.GraphDataParser;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p483ol.CampaignRecommendationsQuery;

/* compiled from: CampaignRecommendationsDataParser.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/merchandising/CampaignRecommendationsDataParser;", "Lcom/expedia/bookings/services/repo/GraphDataParser;", "Lol/a$e;", "", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "Lcom/expedia/bookings/merchandising/MerchandisingCampaignFactory;", "campaignFactory", "<init>", "(Lcom/expedia/bookings/merchandising/MerchandisingCampaignFactory;)V", "data", "parse", "(Lol/a$e;)Ljava/util/List;", "Lcom/expedia/bookings/merchandising/MerchandisingCampaignFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CampaignRecommendationsDataParser implements GraphDataParser<CampaignRecommendationsQuery.Data, List<? extends MerchandisingCampaign>> {

    @NotNull
    private final MerchandisingCampaignFactory campaignFactory;

    public CampaignRecommendationsDataParser(@NotNull MerchandisingCampaignFactory campaignFactory) {
        Intrinsics.checkNotNullParameter(campaignFactory, "campaignFactory");
        this.campaignFactory = campaignFactory;
    }

    @Override // com.expedia.bookings.services.repo.GraphDataParser
    @NotNull
    public List<MerchandisingCampaign> parse(@NotNull CampaignRecommendationsQuery.Data data) {
        ArrayList arrayList;
        List<CampaignRecommendationsQuery.Campaign> listM181101a;
        Intrinsics.checkNotNullParameter(data, "data");
        CampaignRecommendationsQuery.CampaignRecommendations campaignRecommendations = data.getCampaignRecommendations();
        if (campaignRecommendations == null || (listM181101a = campaignRecommendations.m181101a()) == null) {
            arrayList = null;
        } else {
            List<CampaignRecommendationsQuery.Campaign> list = listM181101a;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                arrayList.add(this.campaignFactory.createMerchCampaign((CampaignRecommendationsQuery.Campaign) obj, i14));
                i14 = i15;
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }
}
