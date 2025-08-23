package com.p063eg.clickstream.schema_v5.recommendations_module_presented_v1_1_0;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendationsItem.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0002*+BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000fR \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006,"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationsItem;", "", "recommendationId", "", "recommendationPosition", "presentationDetailsPriceDisplayed", "presentationDetailsCurrencyCode", "presentationDetailsRecommendationName", "presentationDetailsBadgesShown", "presentationDetailsImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRecommendationId", "()Ljava/lang/String;", "setRecommendationId", "(Ljava/lang/String;)V", "getRecommendationPosition", "setRecommendationPosition", "getPresentationDetailsPriceDisplayed", "setPresentationDetailsPriceDisplayed", "getPresentationDetailsCurrencyCode", "setPresentationDetailsCurrencyCode", "getPresentationDetailsRecommendationName", "setPresentationDetailsRecommendationName", "getPresentationDetailsBadgesShown", "setPresentationDetailsBadgesShown", "getPresentationDetailsImageUrl", "setPresentationDetailsImageUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class RecommendationsItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("presentation_details_badges_shown")
    private String presentationDetailsBadgesShown;

    @InterfaceC55851c("presentation_details_currency_code")
    private String presentationDetailsCurrencyCode;

    @InterfaceC55851c("presentation_details_image_url")
    private String presentationDetailsImageUrl;

    @InterfaceC55851c("presentation_details_price_displayed")
    private String presentationDetailsPriceDisplayed;

    @InterfaceC55851c("presentation_details_recommendation_name")
    private String presentationDetailsRecommendationName;

    @InterfaceC55851c("recommendation_id")
    @NotNull
    private String recommendationId;

    @InterfaceC55851c("recommendation_position")
    @NotNull
    private String recommendationPosition;

    /* compiled from: RecommendationsItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003J\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationsItem$Builder;", "", "recommendationId", "", "recommendationPosition", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "presentationDetailsPriceDisplayed", "presentationDetailsCurrencyCode", "presentationDetailsRecommendationName", "presentationDetailsBadgesShown", "presentationDetailsImageUrl", "build", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationsItem;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        private String presentationDetailsBadgesShown;
        private String presentationDetailsCurrencyCode;
        private String presentationDetailsImageUrl;
        private String presentationDetailsPriceDisplayed;
        private String presentationDetailsRecommendationName;

        @NotNull
        private String recommendationId;

        @NotNull
        private String recommendationPosition;

        public Builder(@NotNull String recommendationId, @NotNull String recommendationPosition) {
            Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
            Intrinsics.checkNotNullParameter(recommendationPosition, "recommendationPosition");
            this.recommendationId = recommendationId;
            this.recommendationPosition = recommendationPosition;
        }

        @NotNull
        public final RecommendationsItem build() {
            return new RecommendationsItem(this.recommendationId, this.recommendationPosition, this.presentationDetailsPriceDisplayed, this.presentationDetailsCurrencyCode, this.presentationDetailsRecommendationName, this.presentationDetailsBadgesShown, this.presentationDetailsImageUrl);
        }

        @NotNull
        public final Builder presentationDetailsBadgesShown(String presentationDetailsBadgesShown) {
            this.presentationDetailsBadgesShown = presentationDetailsBadgesShown;
            return this;
        }

        @NotNull
        public final Builder presentationDetailsCurrencyCode(String presentationDetailsCurrencyCode) {
            this.presentationDetailsCurrencyCode = presentationDetailsCurrencyCode;
            return this;
        }

        @NotNull
        public final Builder presentationDetailsImageUrl(String presentationDetailsImageUrl) {
            this.presentationDetailsImageUrl = presentationDetailsImageUrl;
            return this;
        }

        @NotNull
        public final Builder presentationDetailsPriceDisplayed(String presentationDetailsPriceDisplayed) {
            this.presentationDetailsPriceDisplayed = presentationDetailsPriceDisplayed;
            return this;
        }

        @NotNull
        public final Builder presentationDetailsRecommendationName(String presentationDetailsRecommendationName) {
            this.presentationDetailsRecommendationName = presentationDetailsRecommendationName;
            return this;
        }

        @NotNull
        public final Builder recommendationId(@NotNull String recommendationId) {
            Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
            this.recommendationId = recommendationId;
            return this;
        }

        @NotNull
        public final Builder recommendationPosition(@NotNull String recommendationPosition) {
            Intrinsics.checkNotNullParameter(recommendationPosition, "recommendationPosition");
            this.recommendationPosition = recommendationPosition;
            return this;
        }
    }

    /* compiled from: RecommendationsItem.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007¨\u0006\t"}, m122960d2 = {"Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationsItem$Companion;", "", "<init>", "()V", "builder", "Lcom/eg/clickstream/schema_v5/recommendations_module_presented_v1_1_0/RecommendationsItem$Builder;", "recommendationId", "", "recommendationPosition", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull String recommendationId, @NotNull String recommendationPosition) {
            Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
            Intrinsics.checkNotNullParameter(recommendationPosition, "recommendationPosition");
            return new Builder(recommendationId, recommendationPosition);
        }

        private Companion() {
        }
    }

    public RecommendationsItem(@NotNull String recommendationId, @NotNull String recommendationPosition, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
        Intrinsics.checkNotNullParameter(recommendationPosition, "recommendationPosition");
        this.recommendationId = recommendationId;
        this.recommendationPosition = recommendationPosition;
        this.presentationDetailsPriceDisplayed = str;
        this.presentationDetailsCurrencyCode = str2;
        this.presentationDetailsRecommendationName = str3;
        this.presentationDetailsBadgesShown = str4;
        this.presentationDetailsImageUrl = str5;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull String str, @NotNull String str2) {
        return INSTANCE.builder(str, str2);
    }

    public static /* synthetic */ RecommendationsItem copy$default(RecommendationsItem recommendationsItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = recommendationsItem.recommendationId;
        }
        if ((i14 & 2) != 0) {
            str2 = recommendationsItem.recommendationPosition;
        }
        if ((i14 & 4) != 0) {
            str3 = recommendationsItem.presentationDetailsPriceDisplayed;
        }
        if ((i14 & 8) != 0) {
            str4 = recommendationsItem.presentationDetailsCurrencyCode;
        }
        if ((i14 & 16) != 0) {
            str5 = recommendationsItem.presentationDetailsRecommendationName;
        }
        if ((i14 & 32) != 0) {
            str6 = recommendationsItem.presentationDetailsBadgesShown;
        }
        if ((i14 & 64) != 0) {
            str7 = recommendationsItem.presentationDetailsImageUrl;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return recommendationsItem.copy(str, str2, str11, str4, str10, str8, str9);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getRecommendationPosition() {
        return this.recommendationPosition;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPresentationDetailsPriceDisplayed() {
        return this.presentationDetailsPriceDisplayed;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPresentationDetailsCurrencyCode() {
        return this.presentationDetailsCurrencyCode;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPresentationDetailsRecommendationName() {
        return this.presentationDetailsRecommendationName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPresentationDetailsBadgesShown() {
        return this.presentationDetailsBadgesShown;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPresentationDetailsImageUrl() {
        return this.presentationDetailsImageUrl;
    }

    @NotNull
    public final RecommendationsItem copy(@NotNull String recommendationId, @NotNull String recommendationPosition, String presentationDetailsPriceDisplayed, String presentationDetailsCurrencyCode, String presentationDetailsRecommendationName, String presentationDetailsBadgesShown, String presentationDetailsImageUrl) {
        Intrinsics.checkNotNullParameter(recommendationId, "recommendationId");
        Intrinsics.checkNotNullParameter(recommendationPosition, "recommendationPosition");
        return new RecommendationsItem(recommendationId, recommendationPosition, presentationDetailsPriceDisplayed, presentationDetailsCurrencyCode, presentationDetailsRecommendationName, presentationDetailsBadgesShown, presentationDetailsImageUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendationsItem)) {
            return false;
        }
        RecommendationsItem recommendationsItem = (RecommendationsItem) other;
        return Intrinsics.m123810e(this.recommendationId, recommendationsItem.recommendationId) && Intrinsics.m123810e(this.recommendationPosition, recommendationsItem.recommendationPosition) && Intrinsics.m123810e(this.presentationDetailsPriceDisplayed, recommendationsItem.presentationDetailsPriceDisplayed) && Intrinsics.m123810e(this.presentationDetailsCurrencyCode, recommendationsItem.presentationDetailsCurrencyCode) && Intrinsics.m123810e(this.presentationDetailsRecommendationName, recommendationsItem.presentationDetailsRecommendationName) && Intrinsics.m123810e(this.presentationDetailsBadgesShown, recommendationsItem.presentationDetailsBadgesShown) && Intrinsics.m123810e(this.presentationDetailsImageUrl, recommendationsItem.presentationDetailsImageUrl);
    }

    public final String getPresentationDetailsBadgesShown() {
        return this.presentationDetailsBadgesShown;
    }

    public final String getPresentationDetailsCurrencyCode() {
        return this.presentationDetailsCurrencyCode;
    }

    public final String getPresentationDetailsImageUrl() {
        return this.presentationDetailsImageUrl;
    }

    public final String getPresentationDetailsPriceDisplayed() {
        return this.presentationDetailsPriceDisplayed;
    }

    public final String getPresentationDetailsRecommendationName() {
        return this.presentationDetailsRecommendationName;
    }

    @NotNull
    public final String getRecommendationId() {
        return this.recommendationId;
    }

    @NotNull
    public final String getRecommendationPosition() {
        return this.recommendationPosition;
    }

    public int hashCode() {
        int iHashCode = ((this.recommendationId.hashCode() * 31) + this.recommendationPosition.hashCode()) * 31;
        String str = this.presentationDetailsPriceDisplayed;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.presentationDetailsCurrencyCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.presentationDetailsRecommendationName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.presentationDetailsBadgesShown;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.presentationDetailsImageUrl;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setPresentationDetailsBadgesShown(String str) {
        this.presentationDetailsBadgesShown = str;
    }

    public final void setPresentationDetailsCurrencyCode(String str) {
        this.presentationDetailsCurrencyCode = str;
    }

    public final void setPresentationDetailsImageUrl(String str) {
        this.presentationDetailsImageUrl = str;
    }

    public final void setPresentationDetailsPriceDisplayed(String str) {
        this.presentationDetailsPriceDisplayed = str;
    }

    public final void setPresentationDetailsRecommendationName(String str) {
        this.presentationDetailsRecommendationName = str;
    }

    public final void setRecommendationId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recommendationId = str;
    }

    public final void setRecommendationPosition(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.recommendationPosition = str;
    }

    @NotNull
    public String toString() {
        return "RecommendationsItem(recommendationId=" + this.recommendationId + ", recommendationPosition=" + this.recommendationPosition + ", presentationDetailsPriceDisplayed=" + this.presentationDetailsPriceDisplayed + ", presentationDetailsCurrencyCode=" + this.presentationDetailsCurrencyCode + ", presentationDetailsRecommendationName=" + this.presentationDetailsRecommendationName + ", presentationDetailsBadgesShown=" + this.presentationDetailsBadgesShown + ", presentationDetailsImageUrl=" + this.presentationDetailsImageUrl + ")";
    }

    public /* synthetic */ RecommendationsItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6, (i14 & 64) != 0 ? null : str7);
    }
}
