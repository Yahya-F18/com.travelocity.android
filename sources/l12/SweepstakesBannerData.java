package l12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SweepstakesBannerData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u0016\u0010 ¨\u0006!"}, m122960d2 = {"Ll12/c;", "", "", "imageUrl", "heading", "body", "Ll12/b;", "progressBar", "buttonLabel", "Ll12/a;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ll12/b;Ljava/lang/String;Ll12/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll12/b;", PhoneLaunchActivity.TAG, "()Ll12/b;", "Ll12/a;", "()Ll12/a;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l12.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SweepstakesBannerData {

    /* renamed from: g */
    public static final int f170331g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imageUrl;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String body;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ProgressBar progressBar;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String buttonLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    public SweepstakesBannerData(@NotNull String imageUrl, @NotNull String heading, @NotNull String body, ProgressBar progressBar, @NotNull String buttonLabel, @NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(buttonLabel, "buttonLabel");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.imageUrl = imageUrl;
        this.heading = heading;
        this.body = body;
        this.progressBar = progressBar;
        this.buttonLabel = buttonLabel;
        this.analytics = analytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SweepstakesBannerData)) {
            return false;
        }
        SweepstakesBannerData sweepstakesBannerData = (SweepstakesBannerData) other;
        return Intrinsics.m123810e(this.imageUrl, sweepstakesBannerData.imageUrl) && Intrinsics.m123810e(this.heading, sweepstakesBannerData.heading) && Intrinsics.m123810e(this.body, sweepstakesBannerData.body) && Intrinsics.m123810e(this.progressBar, sweepstakesBannerData.progressBar) && Intrinsics.m123810e(this.buttonLabel, sweepstakesBannerData.buttonLabel) && Intrinsics.m123810e(this.analytics, sweepstakesBannerData.analytics);
    }

    /* renamed from: f, reason: from getter */
    public final ProgressBar getProgressBar() {
        return this.progressBar;
    }

    public int hashCode() {
        int iHashCode = ((((this.imageUrl.hashCode() * 31) + this.heading.hashCode()) * 31) + this.body.hashCode()) * 31;
        ProgressBar progressBar = this.progressBar;
        return ((((iHashCode + (progressBar == null ? 0 : progressBar.hashCode())) * 31) + this.buttonLabel.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "SweepstakesBannerData(imageUrl=" + this.imageUrl + ", heading=" + this.heading + ", body=" + this.body + ", progressBar=" + this.progressBar + ", buttonLabel=" + this.buttonLabel + ", analytics=" + this.analytics + ")";
    }
}
