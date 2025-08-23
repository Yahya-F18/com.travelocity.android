package com.expedia.bookings.launch.merchandising;

import android.content.Context;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.launch.LaunchScreenTracking;
import com.expedia.bookings.merchandising.data.MerchandisingCampaign;
import com.expedia.bookings.merchandising.data.OfferType;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingCardViewModel.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u0019H\u0002J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÂ\u0003J\t\u0010)\u001a\u00020\tHÂ\u0003J\t\u0010*\u001a\u00020\u000bHÂ\u0003J\t\u0010+\u001a\u00020\rHÂ\u0003JE\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010-\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0015HÖ\u0001J\t\u00100\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u001e\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001b¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/launch/merchandising/MerchandisingCardViewModel;", "", "campaign", "Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "tracking", "Lcom/expedia/bookings/launch/LaunchScreenTracking;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;", "isHero", "", "<init>", "(Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/launch/LaunchScreenTracking;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/utils/navigation/NavUtilsWrapper;Z)V", "getCampaign", "()Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "fallbackImage", "", "getFallbackImage", "()I", "title", "", "getTitle", "()Ljava/lang/String;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "getSubtitle", "contentDescription", "getContentDescription", "onCardClick", "", "oneBasedPositionAmongMerchandisingCards", "context", "Landroid/content/Context;", TextNodeElement.JSON_PROPERTY_TEXT, "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MerchandisingCardViewModel {
    public static final int $stable = 8;

    @NotNull
    private final MerchandisingCampaign campaign;
    private final int fallbackImage;
    private final boolean isHero;

    @NotNull
    private final NavUtilsWrapper navUtilsWrapper;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final LaunchScreenTracking tracking;

    @NotNull
    private final EGWebViewLauncher webViewLauncher;

    public MerchandisingCardViewModel(@NotNull MerchandisingCampaign campaign, @NotNull StringSource stringSource, @NotNull LaunchScreenTracking tracking, @NotNull EGWebViewLauncher webViewLauncher, @NotNull NavUtilsWrapper navUtilsWrapper, boolean z14) {
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        this.campaign = campaign;
        this.stringSource = stringSource;
        this.tracking = tracking;
        this.webViewLauncher = webViewLauncher;
        this.navUtilsWrapper = navUtilsWrapper;
        this.isHero = z14;
        this.fallbackImage = C10001R.drawable.bg_itin_placeholder_cloud;
    }

    /* renamed from: component3, reason: from getter */
    private final LaunchScreenTracking getTracking() {
        return this.tracking;
    }

    /* renamed from: component4, reason: from getter */
    private final EGWebViewLauncher getWebViewLauncher() {
        return this.webViewLauncher;
    }

    /* renamed from: component5, reason: from getter */
    private final NavUtilsWrapper getNavUtilsWrapper() {
        return this.navUtilsWrapper;
    }

    /* renamed from: component6, reason: from getter */
    private final boolean getIsHero() {
        return this.isHero;
    }

    public static /* synthetic */ MerchandisingCardViewModel copy$default(MerchandisingCardViewModel merchandisingCardViewModel, MerchandisingCampaign merchandisingCampaign, StringSource stringSource, LaunchScreenTracking launchScreenTracking, EGWebViewLauncher eGWebViewLauncher, NavUtilsWrapper navUtilsWrapper, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            merchandisingCampaign = merchandisingCardViewModel.campaign;
        }
        if ((i14 & 2) != 0) {
            stringSource = merchandisingCardViewModel.stringSource;
        }
        if ((i14 & 4) != 0) {
            launchScreenTracking = merchandisingCardViewModel.tracking;
        }
        if ((i14 & 8) != 0) {
            eGWebViewLauncher = merchandisingCardViewModel.webViewLauncher;
        }
        if ((i14 & 16) != 0) {
            navUtilsWrapper = merchandisingCardViewModel.navUtilsWrapper;
        }
        if ((i14 & 32) != 0) {
            z14 = merchandisingCardViewModel.isHero;
        }
        NavUtilsWrapper navUtilsWrapper2 = navUtilsWrapper;
        boolean z15 = z14;
        return merchandisingCardViewModel.copy(merchandisingCampaign, stringSource, launchScreenTracking, eGWebViewLauncher, navUtilsWrapper2, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MerchandisingCampaign getCampaign() {
        return this.campaign;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final MerchandisingCardViewModel copy(@NotNull MerchandisingCampaign campaign, @NotNull StringSource stringSource, @NotNull LaunchScreenTracking tracking, @NotNull EGWebViewLauncher webViewLauncher, @NotNull NavUtilsWrapper navUtilsWrapper, boolean isHero) {
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        return new MerchandisingCardViewModel(campaign, stringSource, tracking, webViewLauncher, navUtilsWrapper, isHero);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchandisingCardViewModel)) {
            return false;
        }
        MerchandisingCardViewModel merchandisingCardViewModel = (MerchandisingCardViewModel) other;
        return Intrinsics.m123810e(this.campaign, merchandisingCardViewModel.campaign) && Intrinsics.m123810e(this.stringSource, merchandisingCardViewModel.stringSource) && Intrinsics.m123810e(this.tracking, merchandisingCardViewModel.tracking) && Intrinsics.m123810e(this.webViewLauncher, merchandisingCardViewModel.webViewLauncher) && Intrinsics.m123810e(this.navUtilsWrapper, merchandisingCardViewModel.navUtilsWrapper) && this.isHero == merchandisingCardViewModel.isHero;
    }

    @NotNull
    public final MerchandisingCampaign getCampaign() {
        return this.campaign;
    }

    @NotNull
    public final String getContentDescription() {
        return getContentDescription(getTitle() + getSubtitle());
    }

    public final int getFallbackImage() {
        return this.fallbackImage;
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @NotNull
    public final String getSubtitle() {
        return this.campaign.getBannerTagLine();
    }

    @NotNull
    public final String getTitle() {
        return this.campaign.getBannerTitle();
    }

    public int hashCode() {
        return (((((((((this.campaign.hashCode() * 31) + this.stringSource.hashCode()) * 31) + this.tracking.hashCode()) * 31) + this.webViewLauncher.hashCode()) * 31) + this.navUtilsWrapper.hashCode()) * 31) + Boolean.hashCode(this.isHero);
    }

    public final void onCardClick(int oneBasedPositionAmongMerchandisingCards, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.isHero) {
            this.tracking.trackMegaHeroCardClick(this.campaign.getMcicid());
        } else {
            this.tracking.trackMerchandisingTileClick(oneBasedPositionAmongMerchandisingCards, this.campaign.getMcicid());
        }
        OfferType offerType = this.campaign.getOfferType();
        OfferType offerType2 = OfferType.BESPOKE;
        if (offerType == offerType2 || this.campaign.getRecommendedType() == offerType2) {
            this.webViewLauncher.launchMerchWebViewWithInterceptor(context, getTitle(), this.campaign.getLandingPageUrl());
        } else {
            this.navUtilsWrapper.goToMerchandisingOffersScreen(context, this.campaign.getMcicid());
        }
    }

    @NotNull
    public String toString() {
        return "MerchandisingCardViewModel(campaign=" + this.campaign + ", stringSource=" + this.stringSource + ", tracking=" + this.tracking + ", webViewLauncher=" + this.webViewLauncher + ", navUtilsWrapper=" + this.navUtilsWrapper + ", isHero=" + this.isHero + ")";
    }

    private final String getContentDescription(String text) {
        return this.stringSource.template(C9671R.string.accessibility_cont_desc_role_button_TEMPLATE).put("button_label", text).format().toString();
    }
}
