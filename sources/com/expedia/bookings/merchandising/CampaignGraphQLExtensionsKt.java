package com.expedia.bookings.merchandising;

import com.expedia.bookings.apollographql.MerchandisingCampaignOffersQuery;
import com.expedia.bookings.apollographql.type.RecommendedType;
import com.expedia.bookings.merchandising.data.OfferType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;

/* compiled from: CampaignGraphQLExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/RecommendedType;", "Lcom/expedia/bookings/merchandising/data/OfferType;", "toOfferType", "(Lcom/expedia/bookings/apollographql/type/RecommendedType;)Lcom/expedia/bookings/merchandising/data/OfferType;", "Lma/e;", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Data;", "", "Lcom/expedia/bookings/apollographql/MerchandisingCampaignOffersQuery$Campaign;", "toCampaigns", "(Lma/e;)Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CampaignGraphQLExtensionsKt {

    /* compiled from: CampaignGraphQLExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommendedType.values().length];
            try {
                iArr[RecommendedType.OFFERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommendedType.DESTINATIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommendedType.BESPOKE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final List<MerchandisingCampaignOffersQuery.Campaign> toCampaigns(@NotNull C46469e<MerchandisingCampaignOffersQuery.Data> c46469e) {
        MerchandisingCampaignOffersQuery.CampaignRecommendations campaignRecommendations;
        Intrinsics.checkNotNullParameter(c46469e, "<this>");
        MerchandisingCampaignOffersQuery.Data data = (MerchandisingCampaignOffersQuery.Data) c46469e.data;
        List<MerchandisingCampaignOffersQuery.Campaign> campaigns = (data == null || (campaignRecommendations = data.getCampaignRecommendations()) == null) ? null : campaignRecommendations.getCampaigns();
        return campaigns == null ? C41063f.m123527n() : campaigns;
    }

    @NotNull
    public static final OfferType toOfferType(@NotNull RecommendedType recommendedType) {
        Intrinsics.checkNotNullParameter(recommendedType, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[recommendedType.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? OfferType.DESTINATION : OfferType.BESPOKE : OfferType.DESTINATION : OfferType.PRODUCT;
    }
}
