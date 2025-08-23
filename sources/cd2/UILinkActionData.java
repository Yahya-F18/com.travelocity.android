package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcd2/k3;", "", "", "resource", "accessibilityText", "Lke/l;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/l;", "()Lke/l;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.k3, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class UILinkActionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String resource;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics analytics;

    public UILinkActionData(@NotNull String resource, @NotNull String accessibilityText, @NotNull ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.resource = resource;
        this.accessibilityText = accessibilityText;
        this.analytics = analytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getResource() {
        return this.resource;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UILinkActionData)) {
            return false;
        }
        UILinkActionData uILinkActionData = (UILinkActionData) other;
        return Intrinsics.m123810e(this.resource, uILinkActionData.resource) && Intrinsics.m123810e(this.accessibilityText, uILinkActionData.accessibilityText) && Intrinsics.m123810e(this.analytics, uILinkActionData.analytics);
    }

    public int hashCode() {
        return (((this.resource.hashCode() * 31) + this.accessibilityText.hashCode()) * 31) + this.analytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "UILinkActionData(resource=" + this.resource + ", accessibilityText=" + this.accessibilityText + ", analytics=" + this.analytics + ")";
    }
}
