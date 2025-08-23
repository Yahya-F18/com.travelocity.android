package bz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lbz1/d;", "", "", "analytics", "primary", "contentDescription", "actionUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCEButton {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String analytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String primary;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String actionUrl;

    public TCEButton(@NotNull String analytics, @NotNull String primary, @NotNull String contentDescription, @NotNull String actionUrl) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(actionUrl, "actionUrl");
        this.analytics = analytics;
        this.primary = primary;
        this.contentDescription = contentDescription;
        this.actionUrl = actionUrl;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActionUrl() {
        return this.actionUrl;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCEButton)) {
            return false;
        }
        TCEButton tCEButton = (TCEButton) other;
        return Intrinsics.m123810e(this.analytics, tCEButton.analytics) && Intrinsics.m123810e(this.primary, tCEButton.primary) && Intrinsics.m123810e(this.contentDescription, tCEButton.contentDescription) && Intrinsics.m123810e(this.actionUrl, tCEButton.actionUrl);
    }

    public int hashCode() {
        return (((((this.analytics.hashCode() * 31) + this.primary.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.actionUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "TCEButton(analytics=" + this.analytics + ", primary=" + this.primary + ", contentDescription=" + this.contentDescription + ", actionUrl=" + this.actionUrl + ")";
    }
}
