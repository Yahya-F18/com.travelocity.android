package q22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AncillaryCardData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lq22/l;", "", "", "expandedLabel", "expandedAccessibilityText", "collapsedLabel", "collapsedAccessibilityText", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "getExpandedAccessibilityText", "d", "getCollapsedAccessibilityText", "e", "Lke/l;", "()Lke/l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q22.l, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ExpandToggle {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String expandedLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String expandedAccessibilityText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String collapsedLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String collapsedAccessibilityText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    public ExpandToggle(String str, String str2, String str3, String str4, ClientSideAnalytics clientSideAnalytics) {
        this.expandedLabel = str;
        this.expandedAccessibilityText = str2;
        this.collapsedLabel = str3;
        this.collapsedAccessibilityText = str4;
        this.clientSideAnalytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getCollapsedLabel() {
        return this.collapsedLabel;
    }

    /* renamed from: c, reason: from getter */
    public final String getExpandedLabel() {
        return this.expandedLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpandToggle)) {
            return false;
        }
        ExpandToggle expandToggle = (ExpandToggle) other;
        return Intrinsics.m123810e(this.expandedLabel, expandToggle.expandedLabel) && Intrinsics.m123810e(this.expandedAccessibilityText, expandToggle.expandedAccessibilityText) && Intrinsics.m123810e(this.collapsedLabel, expandToggle.collapsedLabel) && Intrinsics.m123810e(this.collapsedAccessibilityText, expandToggle.collapsedAccessibilityText) && Intrinsics.m123810e(this.clientSideAnalytics, expandToggle.clientSideAnalytics);
    }

    public int hashCode() {
        String str = this.expandedLabel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.expandedAccessibilityText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.collapsedLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.collapsedAccessibilityText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        return iHashCode4 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExpandToggle(expandedLabel=" + this.expandedLabel + ", expandedAccessibilityText=" + this.expandedAccessibilityText + ", collapsedLabel=" + this.collapsedLabel + ", collapsedAccessibilityText=" + this.collapsedAccessibilityText + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
    }
}
