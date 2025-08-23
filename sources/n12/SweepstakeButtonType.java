package n12;

import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SweepstakesDashboardData.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001f"}, m122960d2 = {"Ln12/d;", "", "", "textButton", IconElement.JSON_PROPERTY_ICON, "", "disabled", "Lke/l;", "analytics", "isPrimary", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lke/l;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "d", "Lke/l;", "getAnalytics", "()Lke/l;", "e", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n12.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SweepstakeButtonType {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String textButton;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Boolean disabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Boolean isPrimary;

    public SweepstakeButtonType(String str, String str2, Boolean bool, ClientSideAnalytics clientSideAnalytics, Boolean bool2) {
        this.textButton = str;
        this.icon = str2;
        this.disabled = bool;
        this.analytics = clientSideAnalytics;
        this.isPrimary = bool2;
    }

    /* renamed from: a, reason: from getter */
    public final Boolean getDisabled() {
        return this.disabled;
    }

    /* renamed from: b, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* renamed from: c, reason: from getter */
    public final String getTextButton() {
        return this.textButton;
    }

    /* renamed from: d, reason: from getter */
    public final Boolean getIsPrimary() {
        return this.isPrimary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SweepstakeButtonType)) {
            return false;
        }
        SweepstakeButtonType sweepstakeButtonType = (SweepstakeButtonType) other;
        return Intrinsics.m123810e(this.textButton, sweepstakeButtonType.textButton) && Intrinsics.m123810e(this.icon, sweepstakeButtonType.icon) && Intrinsics.m123810e(this.disabled, sweepstakeButtonType.disabled) && Intrinsics.m123810e(this.analytics, sweepstakeButtonType.analytics) && Intrinsics.m123810e(this.isPrimary, sweepstakeButtonType.isPrimary);
    }

    public int hashCode() {
        String str = this.textButton;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.disabled;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        int iHashCode4 = (iHashCode3 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        Boolean bool2 = this.isPrimary;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SweepstakeButtonType(textButton=" + this.textButton + ", icon=" + this.icon + ", disabled=" + this.disabled + ", analytics=" + this.analytics + ", isPrimary=" + this.isPrimary + ")";
    }
}
