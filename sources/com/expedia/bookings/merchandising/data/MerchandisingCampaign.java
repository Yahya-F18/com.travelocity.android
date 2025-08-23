package com.expedia.bookings.merchandising.data;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingCampaign.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\nHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/merchandising/data/MerchandisingCampaign;", "", CarSearchUrlQueryParams.PARAM_MICID, "", "bannerTitle", "bannerTagLine", "bannerImageUrl", "offerType", "Lcom/expedia/bookings/merchandising/data/OfferType;", "position", "", "recommendedType", "landingPageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/merchandising/data/OfferType;ILcom/expedia/bookings/merchandising/data/OfferType;Ljava/lang/String;)V", "getMcicid", "()Ljava/lang/String;", "getBannerTitle", "getBannerTagLine", "getBannerImageUrl", "getOfferType", "()Lcom/expedia/bookings/merchandising/data/OfferType;", "getPosition", "()I", "getRecommendedType", "getLandingPageUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MerchandisingCampaign {
    private final String bannerImageUrl;

    @NotNull
    private final String bannerTagLine;

    @NotNull
    private final String bannerTitle;
    private final String landingPageUrl;

    @NotNull
    private final String mcicid;

    @NotNull
    private final OfferType offerType;
    private final int position;

    @NotNull
    private final OfferType recommendedType;

    public MerchandisingCampaign(@NotNull String mcicid, @NotNull String bannerTitle, @NotNull String bannerTagLine, String str, @NotNull OfferType offerType, int i14, @NotNull OfferType recommendedType, String str2) {
        Intrinsics.checkNotNullParameter(mcicid, "mcicid");
        Intrinsics.checkNotNullParameter(bannerTitle, "bannerTitle");
        Intrinsics.checkNotNullParameter(bannerTagLine, "bannerTagLine");
        Intrinsics.checkNotNullParameter(offerType, "offerType");
        Intrinsics.checkNotNullParameter(recommendedType, "recommendedType");
        this.mcicid = mcicid;
        this.bannerTitle = bannerTitle;
        this.bannerTagLine = bannerTagLine;
        this.bannerImageUrl = str;
        this.offerType = offerType;
        this.position = i14;
        this.recommendedType = recommendedType;
        this.landingPageUrl = str2;
    }

    public static /* synthetic */ MerchandisingCampaign copy$default(MerchandisingCampaign merchandisingCampaign, String str, String str2, String str3, String str4, OfferType offerType, int i14, OfferType offerType2, String str5, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = merchandisingCampaign.mcicid;
        }
        if ((i15 & 2) != 0) {
            str2 = merchandisingCampaign.bannerTitle;
        }
        if ((i15 & 4) != 0) {
            str3 = merchandisingCampaign.bannerTagLine;
        }
        if ((i15 & 8) != 0) {
            str4 = merchandisingCampaign.bannerImageUrl;
        }
        if ((i15 & 16) != 0) {
            offerType = merchandisingCampaign.offerType;
        }
        if ((i15 & 32) != 0) {
            i14 = merchandisingCampaign.position;
        }
        if ((i15 & 64) != 0) {
            offerType2 = merchandisingCampaign.recommendedType;
        }
        if ((i15 & 128) != 0) {
            str5 = merchandisingCampaign.landingPageUrl;
        }
        OfferType offerType3 = offerType2;
        String str6 = str5;
        OfferType offerType4 = offerType;
        int i16 = i14;
        return merchandisingCampaign.copy(str, str2, str3, str4, offerType4, i16, offerType3, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getMcicid() {
        return this.mcicid;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getBannerTitle() {
        return this.bannerTitle;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getBannerTagLine() {
        return this.bannerTagLine;
    }

    /* renamed from: component4, reason: from getter */
    public final String getBannerImageUrl() {
        return this.bannerImageUrl;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final OfferType getOfferType() {
        return this.offerType;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final OfferType getRecommendedType() {
        return this.recommendedType;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLandingPageUrl() {
        return this.landingPageUrl;
    }

    @NotNull
    public final MerchandisingCampaign copy(@NotNull String mcicid, @NotNull String bannerTitle, @NotNull String bannerTagLine, String bannerImageUrl, @NotNull OfferType offerType, int position, @NotNull OfferType recommendedType, String landingPageUrl) {
        Intrinsics.checkNotNullParameter(mcicid, "mcicid");
        Intrinsics.checkNotNullParameter(bannerTitle, "bannerTitle");
        Intrinsics.checkNotNullParameter(bannerTagLine, "bannerTagLine");
        Intrinsics.checkNotNullParameter(offerType, "offerType");
        Intrinsics.checkNotNullParameter(recommendedType, "recommendedType");
        return new MerchandisingCampaign(mcicid, bannerTitle, bannerTagLine, bannerImageUrl, offerType, position, recommendedType, landingPageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchandisingCampaign)) {
            return false;
        }
        MerchandisingCampaign merchandisingCampaign = (MerchandisingCampaign) other;
        return Intrinsics.m123810e(this.mcicid, merchandisingCampaign.mcicid) && Intrinsics.m123810e(this.bannerTitle, merchandisingCampaign.bannerTitle) && Intrinsics.m123810e(this.bannerTagLine, merchandisingCampaign.bannerTagLine) && Intrinsics.m123810e(this.bannerImageUrl, merchandisingCampaign.bannerImageUrl) && this.offerType == merchandisingCampaign.offerType && this.position == merchandisingCampaign.position && this.recommendedType == merchandisingCampaign.recommendedType && Intrinsics.m123810e(this.landingPageUrl, merchandisingCampaign.landingPageUrl);
    }

    public final String getBannerImageUrl() {
        return this.bannerImageUrl;
    }

    @NotNull
    public final String getBannerTagLine() {
        return this.bannerTagLine;
    }

    @NotNull
    public final String getBannerTitle() {
        return this.bannerTitle;
    }

    public final String getLandingPageUrl() {
        return this.landingPageUrl;
    }

    @NotNull
    public final String getMcicid() {
        return this.mcicid;
    }

    @NotNull
    public final OfferType getOfferType() {
        return this.offerType;
    }

    public final int getPosition() {
        return this.position;
    }

    @NotNull
    public final OfferType getRecommendedType() {
        return this.recommendedType;
    }

    public int hashCode() {
        int iHashCode = ((((this.mcicid.hashCode() * 31) + this.bannerTitle.hashCode()) * 31) + this.bannerTagLine.hashCode()) * 31;
        String str = this.bannerImageUrl;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.offerType.hashCode()) * 31) + Integer.hashCode(this.position)) * 31) + this.recommendedType.hashCode()) * 31;
        String str2 = this.landingPageUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MerchandisingCampaign(mcicid=" + this.mcicid + ", bannerTitle=" + this.bannerTitle + ", bannerTagLine=" + this.bannerTagLine + ", bannerImageUrl=" + this.bannerImageUrl + ", offerType=" + this.offerType + ", position=" + this.position + ", recommendedType=" + this.recommendedType + ", landingPageUrl=" + this.landingPageUrl + ")";
    }
}
