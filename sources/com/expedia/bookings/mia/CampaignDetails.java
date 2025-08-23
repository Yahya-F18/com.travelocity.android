package com.expedia.bookings.mia;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CampaignDetails.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/mia/CampaignDetails;", "", CarSearchUrlQueryParams.PARAM_MICID, "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "description", "termsAndConditions", "recommendedType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMcicid", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getDescription", "getTermsAndConditions", "getRecommendedType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CampaignDetails {
    public static final int $stable = 0;

    @NotNull
    private final String description;

    @NotNull
    private final String mcicid;

    @NotNull
    private final String recommendedType;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String termsAndConditions;

    @NotNull
    private final String title;

    public CampaignDetails(@NotNull String mcicid, @NotNull String title, @NotNull String subtitle, @NotNull String description, @NotNull String termsAndConditions, @NotNull String recommendedType) {
        Intrinsics.checkNotNullParameter(mcicid, "mcicid");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(termsAndConditions, "termsAndConditions");
        Intrinsics.checkNotNullParameter(recommendedType, "recommendedType");
        this.mcicid = mcicid;
        this.title = title;
        this.subtitle = subtitle;
        this.description = description;
        this.termsAndConditions = termsAndConditions;
        this.recommendedType = recommendedType;
    }

    public static /* synthetic */ CampaignDetails copy$default(CampaignDetails campaignDetails, String str, String str2, String str3, String str4, String str5, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = campaignDetails.mcicid;
        }
        if ((i14 & 2) != 0) {
            str2 = campaignDetails.title;
        }
        if ((i14 & 4) != 0) {
            str3 = campaignDetails.subtitle;
        }
        if ((i14 & 8) != 0) {
            str4 = campaignDetails.description;
        }
        if ((i14 & 16) != 0) {
            str5 = campaignDetails.termsAndConditions;
        }
        if ((i14 & 32) != 0) {
            str6 = campaignDetails.recommendedType;
        }
        String str7 = str5;
        String str8 = str6;
        return campaignDetails.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getMcicid() {
        return this.mcicid;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getRecommendedType() {
        return this.recommendedType;
    }

    @NotNull
    public final CampaignDetails copy(@NotNull String mcicid, @NotNull String title, @NotNull String subtitle, @NotNull String description, @NotNull String termsAndConditions, @NotNull String recommendedType) {
        Intrinsics.checkNotNullParameter(mcicid, "mcicid");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(termsAndConditions, "termsAndConditions");
        Intrinsics.checkNotNullParameter(recommendedType, "recommendedType");
        return new CampaignDetails(mcicid, title, subtitle, description, termsAndConditions, recommendedType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CampaignDetails)) {
            return false;
        }
        CampaignDetails campaignDetails = (CampaignDetails) other;
        return Intrinsics.m123810e(this.mcicid, campaignDetails.mcicid) && Intrinsics.m123810e(this.title, campaignDetails.title) && Intrinsics.m123810e(this.subtitle, campaignDetails.subtitle) && Intrinsics.m123810e(this.description, campaignDetails.description) && Intrinsics.m123810e(this.termsAndConditions, campaignDetails.termsAndConditions) && Intrinsics.m123810e(this.recommendedType, campaignDetails.recommendedType);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getMcicid() {
        return this.mcicid;
    }

    @NotNull
    public final String getRecommendedType() {
        return this.recommendedType;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTermsAndConditions() {
        return this.termsAndConditions;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((this.mcicid.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.description.hashCode()) * 31) + this.termsAndConditions.hashCode()) * 31) + this.recommendedType.hashCode();
    }

    @NotNull
    public String toString() {
        return "CampaignDetails(mcicid=" + this.mcicid + ", title=" + this.title + ", subtitle=" + this.subtitle + ", description=" + this.description + ", termsAndConditions=" + this.termsAndConditions + ", recommendedType=" + this.recommendedType + ")";
    }
}
