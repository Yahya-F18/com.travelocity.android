package com.expedia.bookings.androidcommon.merch;

import com.expedia.bookings.androidcommon.uilistitem.MerchItem;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.merchandising.data.OfferType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import im1.InterfaceC34928d;
import im1.LaunchMerchWebViewWithInterceptor;
import im1.MerchTileVO;
import im1.NavigateToMerchOffersScreen;
import iz2.HttpURI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchItemFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/merch/MerchItemFactoryImpl;", "Lcom/expedia/bookings/androidcommon/merch/MerchItemFactory;", "<init>", "()V", "createMerchItem", "Lcom/expedia/bookings/androidcommon/uilistitem/MerchItem;", "campaign", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "isHero", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MerchItemFactoryImpl implements MerchItemFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.merch.MerchItemFactory
    @NotNull
    public MerchItem createMerchItem(@NotNull MerchandisingCampaign campaign, boolean isHero, int index) {
        InterfaceC34928d launchMerchWebViewWithInterceptor;
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        OfferType offerType = campaign.getOfferType();
        OfferType offerType2 = OfferType.BESPOKE;
        if (offerType == offerType2 || campaign.getRecommendedType() == offerType2) {
            String landingPageUrl = campaign.getLandingPageUrl();
            if (landingPageUrl == null || StringsKt.m130339n0(landingPageUrl)) {
                launchMerchWebViewWithInterceptor = null;
            } else {
                launchMerchWebViewWithInterceptor = new LaunchMerchWebViewWithInterceptor(campaign.getBannerTitle(), new HttpURI(landingPageUrl), index, campaign.getMcicid(), null, 16, null);
            }
        } else {
            launchMerchWebViewWithInterceptor = new NavigateToMerchOffersScreen(campaign.getMcicid(), index);
        }
        return new MerchItem(campaign.getMcicid(), new MerchTileVO(campaign.getMcicid(), campaign.getBannerTitle(), campaign.getBannerTagLine(), campaign.getBannerImageUrl(), isHero, index, launchMerchWebViewWithInterceptor));
    }
}
