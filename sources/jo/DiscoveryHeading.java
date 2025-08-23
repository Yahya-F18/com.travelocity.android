package jo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryHeading.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\f¨\u0006\u001f"}, m122960d2 = {"Ljo/a5;", "Lma/m0;", "", "title", "titleAccessibilityLabel", "subTitle", "subTitleAccessibilityLabel", "highlight", "highlightAccessibilityLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.a5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DiscoveryHeading implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String titleAccessibilityLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String subTitle;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String subTitleAccessibilityLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String highlight;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String highlightAccessibilityLabel;

    public DiscoveryHeading(@NotNull String title, @NotNull String titleAccessibilityLabel, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibilityLabel, "titleAccessibilityLabel");
        this.title = title;
        this.titleAccessibilityLabel = titleAccessibilityLabel;
        this.subTitle = str;
        this.subTitleAccessibilityLabel = str2;
        this.highlight = str3;
        this.highlightAccessibilityLabel = str4;
    }

    /* renamed from: a, reason: from getter */
    public final String getHighlight() {
        return this.highlight;
    }

    /* renamed from: b, reason: from getter */
    public final String getHighlightAccessibilityLabel() {
        return this.highlightAccessibilityLabel;
    }

    /* renamed from: c, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* renamed from: d, reason: from getter */
    public final String getSubTitleAccessibilityLabel() {
        return this.subTitleAccessibilityLabel;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryHeading)) {
            return false;
        }
        DiscoveryHeading discoveryHeading = (DiscoveryHeading) other;
        return Intrinsics.m123810e(this.title, discoveryHeading.title) && Intrinsics.m123810e(this.titleAccessibilityLabel, discoveryHeading.titleAccessibilityLabel) && Intrinsics.m123810e(this.subTitle, discoveryHeading.subTitle) && Intrinsics.m123810e(this.subTitleAccessibilityLabel, discoveryHeading.subTitleAccessibilityLabel) && Intrinsics.m123810e(this.highlight, discoveryHeading.highlight) && Intrinsics.m123810e(this.highlightAccessibilityLabel, discoveryHeading.highlightAccessibilityLabel);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getTitleAccessibilityLabel() {
        return this.titleAccessibilityLabel;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.titleAccessibilityLabel.hashCode()) * 31;
        String str = this.subTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitleAccessibilityLabel;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.highlight;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.highlightAccessibilityLabel;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DiscoveryHeading(title=" + this.title + ", titleAccessibilityLabel=" + this.titleAccessibilityLabel + ", subTitle=" + this.subTitle + ", subTitleAccessibilityLabel=" + this.subTitleAccessibilityLabel + ", highlight=" + this.highlight + ", highlightAccessibilityLabel=" + this.highlightAccessibilityLabel + ")";
    }
}
