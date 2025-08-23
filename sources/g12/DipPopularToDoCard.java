package g12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DipData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001b\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b \u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\u001d\u0010\u000f¨\u0006\""}, m122960d2 = {"Lg12/f;", "", "", "dipCardTitle", "dipCardAccessibility", "dipCardImage", "dipCardAction", "Lke/l;", "dipCardActionAnalytics", "dipCardType", "dipCardSubtitle", "dipCardDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "g", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "d", "Lke/l;", "()Lke/l;", PhoneLaunchActivity.TAG, "h", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g12.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DipPopularToDoCard {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipCardTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipCardAccessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipCardImage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipCardAction;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics dipCardActionAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipCardType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipCardSubtitle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dipCardDescription;

    public DipPopularToDoCard(@NotNull String dipCardTitle, @NotNull String dipCardAccessibility, @NotNull String dipCardImage, @NotNull String dipCardAction, @NotNull ClientSideAnalytics dipCardActionAnalytics, @NotNull String dipCardType, @NotNull String dipCardSubtitle, @NotNull String dipCardDescription) {
        Intrinsics.checkNotNullParameter(dipCardTitle, "dipCardTitle");
        Intrinsics.checkNotNullParameter(dipCardAccessibility, "dipCardAccessibility");
        Intrinsics.checkNotNullParameter(dipCardImage, "dipCardImage");
        Intrinsics.checkNotNullParameter(dipCardAction, "dipCardAction");
        Intrinsics.checkNotNullParameter(dipCardActionAnalytics, "dipCardActionAnalytics");
        Intrinsics.checkNotNullParameter(dipCardType, "dipCardType");
        Intrinsics.checkNotNullParameter(dipCardSubtitle, "dipCardSubtitle");
        Intrinsics.checkNotNullParameter(dipCardDescription, "dipCardDescription");
        this.dipCardTitle = dipCardTitle;
        this.dipCardAccessibility = dipCardAccessibility;
        this.dipCardImage = dipCardImage;
        this.dipCardAction = dipCardAction;
        this.dipCardActionAnalytics = dipCardActionAnalytics;
        this.dipCardType = dipCardType;
        this.dipCardSubtitle = dipCardSubtitle;
        this.dipCardDescription = dipCardDescription;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDipCardAccessibility() {
        return this.dipCardAccessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getDipCardAction() {
        return this.dipCardAction;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getDipCardActionAnalytics() {
        return this.dipCardActionAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getDipCardDescription() {
        return this.dipCardDescription;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getDipCardImage() {
        return this.dipCardImage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DipPopularToDoCard)) {
            return false;
        }
        DipPopularToDoCard dipPopularToDoCard = (DipPopularToDoCard) other;
        return Intrinsics.m123810e(this.dipCardTitle, dipPopularToDoCard.dipCardTitle) && Intrinsics.m123810e(this.dipCardAccessibility, dipPopularToDoCard.dipCardAccessibility) && Intrinsics.m123810e(this.dipCardImage, dipPopularToDoCard.dipCardImage) && Intrinsics.m123810e(this.dipCardAction, dipPopularToDoCard.dipCardAction) && Intrinsics.m123810e(this.dipCardActionAnalytics, dipPopularToDoCard.dipCardActionAnalytics) && Intrinsics.m123810e(this.dipCardType, dipPopularToDoCard.dipCardType) && Intrinsics.m123810e(this.dipCardSubtitle, dipPopularToDoCard.dipCardSubtitle) && Intrinsics.m123810e(this.dipCardDescription, dipPopularToDoCard.dipCardDescription);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getDipCardSubtitle() {
        return this.dipCardSubtitle;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getDipCardTitle() {
        return this.dipCardTitle;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getDipCardType() {
        return this.dipCardType;
    }

    public int hashCode() {
        return (((((((((((((this.dipCardTitle.hashCode() * 31) + this.dipCardAccessibility.hashCode()) * 31) + this.dipCardImage.hashCode()) * 31) + this.dipCardAction.hashCode()) * 31) + this.dipCardActionAnalytics.hashCode()) * 31) + this.dipCardType.hashCode()) * 31) + this.dipCardSubtitle.hashCode()) * 31) + this.dipCardDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "DipPopularToDoCard(dipCardTitle=" + this.dipCardTitle + ", dipCardAccessibility=" + this.dipCardAccessibility + ", dipCardImage=" + this.dipCardImage + ", dipCardAction=" + this.dipCardAction + ", dipCardActionAnalytics=" + this.dipCardActionAnalytics + ", dipCardType=" + this.dipCardType + ", dipCardSubtitle=" + this.dipCardSubtitle + ", dipCardDescription=" + this.dipCardDescription + ")";
    }
}
