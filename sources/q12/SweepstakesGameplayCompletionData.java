package q12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SweepstakesGameplayCompletionData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\"¨\u0006#"}, m122960d2 = {"Lq12/b;", "", "", "headerImageUrl", "heading", "subheading", "description", "", "shareButtonIcon", "backButtonText", "Lq12/a;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lq12/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "e", "getDescription", "I", "getShareButtonIcon", PhoneLaunchActivity.TAG, "g", "Lq12/a;", "()Lq12/a;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q12.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SweepstakesGameplayCompletionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String headerImageUrl;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subheading;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int shareButtonIcon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String backButtonText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    public SweepstakesGameplayCompletionData(@NotNull String headerImageUrl, @NotNull String heading, @NotNull String subheading, @NotNull String description, int i14, @NotNull String backButtonText, @NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(headerImageUrl, "headerImageUrl");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(subheading, "subheading");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(backButtonText, "backButtonText");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.headerImageUrl = headerImageUrl;
        this.heading = heading;
        this.subheading = subheading;
        this.description = description;
        this.shareButtonIcon = i14;
        this.backButtonText = backButtonText;
        this.analytics = analytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getBackButtonText() {
        return this.backButtonText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getHeaderImageUrl() {
        return this.headerImageUrl;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSubheading() {
        return this.subheading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SweepstakesGameplayCompletionData)) {
            return false;
        }
        SweepstakesGameplayCompletionData sweepstakesGameplayCompletionData = (SweepstakesGameplayCompletionData) other;
        return Intrinsics.m123810e(this.headerImageUrl, sweepstakesGameplayCompletionData.headerImageUrl) && Intrinsics.m123810e(this.heading, sweepstakesGameplayCompletionData.heading) && Intrinsics.m123810e(this.subheading, sweepstakesGameplayCompletionData.subheading) && Intrinsics.m123810e(this.description, sweepstakesGameplayCompletionData.description) && this.shareButtonIcon == sweepstakesGameplayCompletionData.shareButtonIcon && Intrinsics.m123810e(this.backButtonText, sweepstakesGameplayCompletionData.backButtonText) && Intrinsics.m123810e(this.analytics, sweepstakesGameplayCompletionData.analytics);
    }

    public int hashCode() {
        return (((((((((((this.headerImageUrl.hashCode() * 31) + this.heading.hashCode()) * 31) + this.subheading.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.shareButtonIcon)) * 31) + this.backButtonText.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "SweepstakesGameplayCompletionData(headerImageUrl=" + this.headerImageUrl + ", heading=" + this.heading + ", subheading=" + this.subheading + ", description=" + this.description + ", shareButtonIcon=" + this.shareButtonIcon + ", backButtonText=" + this.backButtonText + ", analytics=" + this.analytics + ")";
    }
}
