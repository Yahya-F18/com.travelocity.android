package n12;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SweepstakesDashboardData.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ln12/h0;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "linkUrl", "", "iconRes", "Lke/l;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILke/l;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n12.h0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SweepstakesSponsorAction {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkUrl;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int iconRes;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    public SweepstakesSponsorAction(@NotNull String text, @NotNull String linkUrl, int i14, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        this.text = text;
        this.linkUrl = linkUrl;
        this.iconRes = i14;
        this.analytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SweepstakesSponsorAction)) {
            return false;
        }
        SweepstakesSponsorAction sweepstakesSponsorAction = (SweepstakesSponsorAction) other;
        return Intrinsics.m123810e(this.text, sweepstakesSponsorAction.text) && Intrinsics.m123810e(this.linkUrl, sweepstakesSponsorAction.linkUrl) && this.iconRes == sweepstakesSponsorAction.iconRes && Intrinsics.m123810e(this.analytics, sweepstakesSponsorAction.analytics);
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + this.linkUrl.hashCode()) * 31) + Integer.hashCode(this.iconRes)) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode());
    }

    @NotNull
    public String toString() {
        return "SweepstakesSponsorAction(text=" + this.text + ", linkUrl=" + this.linkUrl + ", iconRes=" + this.iconRes + ", analytics=" + this.analytics + ")";
    }
}
