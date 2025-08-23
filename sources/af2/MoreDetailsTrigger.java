package af2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Laf2/x;", "", "", "accesibilityLabel", "Laf2/c;", "analytics", "iconToken", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Ljava/lang/String;Laf2/c;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Laf2/c;", "()Laf2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.x, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class MoreDetailsTrigger {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accesibilityLabel;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String iconToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    public MoreDetailsTrigger(@NotNull String accesibilityLabel, @NotNull ClientSideAnalytics analytics, String str, @NotNull String label) {
        Intrinsics.checkNotNullParameter(accesibilityLabel, "accesibilityLabel");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(label, "label");
        this.accesibilityLabel = accesibilityLabel;
        this.analytics = analytics;
        this.iconToken = str;
        this.label = label;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccesibilityLabel() {
        return this.accesibilityLabel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getIconToken() {
        return this.iconToken;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoreDetailsTrigger)) {
            return false;
        }
        MoreDetailsTrigger moreDetailsTrigger = (MoreDetailsTrigger) other;
        return Intrinsics.m123810e(this.accesibilityLabel, moreDetailsTrigger.accesibilityLabel) && Intrinsics.m123810e(this.analytics, moreDetailsTrigger.analytics) && Intrinsics.m123810e(this.iconToken, moreDetailsTrigger.iconToken) && Intrinsics.m123810e(this.label, moreDetailsTrigger.label);
    }

    public int hashCode() {
        int iHashCode = ((this.accesibilityLabel.hashCode() * 31) + this.analytics.hashCode()) * 31;
        String str = this.iconToken;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.label.hashCode();
    }

    @NotNull
    public String toString() {
        return "MoreDetailsTrigger(accesibilityLabel=" + this.accesibilityLabel + ", analytics=" + this.analytics + ", iconToken=" + this.iconToken + ", label=" + this.label + ")";
    }
}
