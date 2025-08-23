package com.expedia.bookings.merchandising;

import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p483ol.CampaignRecommendationsQuery;

/* compiled from: MerchandisingCampaignFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/merchandising/MerchandisingCampaignFactoryImpl;", "Lcom/expedia/bookings/merchandising/MerchandisingCampaignFactory;", "Lcom/expedia/bookings/merchandising/OfferTypeConverter;", "offerTypeConverter", "<init>", "(Lcom/expedia/bookings/merchandising/OfferTypeConverter;)V", "Lol/a$b;", "campaign", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "createMerchCampaign", "(Lol/a$b;I)Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "Lcom/expedia/bookings/merchandising/OfferTypeConverter;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingCampaignFactoryImpl implements MerchandisingCampaignFactory {

    @NotNull
    private final OfferTypeConverter offerTypeConverter;

    /* JADX WARN: Multi-variable type inference failed */
    public MerchandisingCampaignFactoryImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.expedia.bookings.merchandising.MerchandisingCampaignFactory
    @NotNull
    public MerchandisingCampaign createMerchCampaign(@NotNull CampaignRecommendationsQuery.Campaign campaign, int index) {
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        String id4 = campaign.getId();
        String headline = campaign.getHeadline();
        String str = campaign.getDescription().getShort();
        if (str == null) {
            str = "";
        }
        return new MerchandisingCampaign(id4, headline, str, campaign.getBanner().getUrl(), this.offerTypeConverter.offerType(campaign.getOffersUrl().getType()), index, this.offerTypeConverter.offerType(campaign.getRecommendedType()), campaign.getLandingPageUrl());
    }

    public MerchandisingCampaignFactoryImpl(@NotNull OfferTypeConverter offerTypeConverter) {
        Intrinsics.checkNotNullParameter(offerTypeConverter, "offerTypeConverter");
        this.offerTypeConverter = offerTypeConverter;
    }

    public /* synthetic */ MerchandisingCampaignFactoryImpl(OfferTypeConverter offerTypeConverter, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? OfferTypeConverterImpl.INSTANCE : offerTypeConverter);
    }
}
