package dt2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db3.EGDSColorTheme;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsCollapsingAttachSavingsBanner.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001b\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b!\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b\u001a\u0010\u0015R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b%\u0010(R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010)\u001a\u0004\b#\u0010*¨\u0006+"}, m122960d2 = {"Ldt2/f;", "", "", "primary", "Ldb3/c;", "theme", "startIcon", "startIconContentDescription", "endIcon", "endIconContentDescription", "", "collapseDelaySeconds", "Lke/s3;", "link", "Ldt2/a;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ldb3/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILke/s3;Ldt2/a;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Ldb3/c;", "i", "()Ldb3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "h", "e", "I", "Lke/s3;", "()Lke/s3;", "Ldt2/a;", "()Ldt2/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dt2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TripsCollapsingAttachSavingsBannerData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSColorTheme theme;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String startIcon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String startIconContentDescription;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String endIcon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String endIconContentDescription;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int collapseDelaySeconds;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final UiLinkAction link;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final CollapsingAttachSavingsBannerImpressionAnalytics impressionAnalytics;

    public TripsCollapsingAttachSavingsBannerData(@NotNull String primary, @NotNull EGDSColorTheme theme, @NotNull String startIcon, @NotNull String startIconContentDescription, @NotNull String endIcon, @NotNull String endIconContentDescription, int i14, UiLinkAction uiLinkAction, @NotNull CollapsingAttachSavingsBannerImpressionAnalytics impressionAnalytics) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(startIcon, "startIcon");
        Intrinsics.checkNotNullParameter(startIconContentDescription, "startIconContentDescription");
        Intrinsics.checkNotNullParameter(endIcon, "endIcon");
        Intrinsics.checkNotNullParameter(endIconContentDescription, "endIconContentDescription");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        this.primary = primary;
        this.theme = theme;
        this.startIcon = startIcon;
        this.startIconContentDescription = startIconContentDescription;
        this.endIcon = endIcon;
        this.endIconContentDescription = endIconContentDescription;
        this.collapseDelaySeconds = i14;
        this.link = uiLinkAction;
        this.impressionAnalytics = impressionAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final int getCollapseDelaySeconds() {
        return this.collapseDelaySeconds;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEndIcon() {
        return this.endIcon;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEndIconContentDescription() {
        return this.endIconContentDescription;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final CollapsingAttachSavingsBannerImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final UiLinkAction getLink() {
        return this.link;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsCollapsingAttachSavingsBannerData)) {
            return false;
        }
        TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData = (TripsCollapsingAttachSavingsBannerData) other;
        return Intrinsics.m123810e(this.primary, tripsCollapsingAttachSavingsBannerData.primary) && Intrinsics.m123810e(this.theme, tripsCollapsingAttachSavingsBannerData.theme) && Intrinsics.m123810e(this.startIcon, tripsCollapsingAttachSavingsBannerData.startIcon) && Intrinsics.m123810e(this.startIconContentDescription, tripsCollapsingAttachSavingsBannerData.startIconContentDescription) && Intrinsics.m123810e(this.endIcon, tripsCollapsingAttachSavingsBannerData.endIcon) && Intrinsics.m123810e(this.endIconContentDescription, tripsCollapsingAttachSavingsBannerData.endIconContentDescription) && this.collapseDelaySeconds == tripsCollapsingAttachSavingsBannerData.collapseDelaySeconds && Intrinsics.m123810e(this.link, tripsCollapsingAttachSavingsBannerData.link) && Intrinsics.m123810e(this.impressionAnalytics, tripsCollapsingAttachSavingsBannerData.impressionAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getStartIcon() {
        return this.startIcon;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getStartIconContentDescription() {
        return this.startIconContentDescription;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.primary.hashCode() * 31) + this.theme.hashCode()) * 31) + this.startIcon.hashCode()) * 31) + this.startIconContentDescription.hashCode()) * 31) + this.endIcon.hashCode()) * 31) + this.endIconContentDescription.hashCode()) * 31) + Integer.hashCode(this.collapseDelaySeconds)) * 31;
        UiLinkAction uiLinkAction = this.link;
        return ((iHashCode + (uiLinkAction == null ? 0 : uiLinkAction.hashCode())) * 31) + this.impressionAnalytics.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final EGDSColorTheme getTheme() {
        return this.theme;
    }

    @NotNull
    public String toString() {
        return "TripsCollapsingAttachSavingsBannerData(primary=" + this.primary + ", theme=" + this.theme + ", startIcon=" + this.startIcon + ", startIconContentDescription=" + this.startIconContentDescription + ", endIcon=" + this.endIcon + ", endIconContentDescription=" + this.endIconContentDescription + ", collapseDelaySeconds=" + this.collapseDelaySeconds + ", link=" + this.link + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
