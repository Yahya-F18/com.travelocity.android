package ge;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsExpandoCard.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lge/z2;", "Lma/m0;", "", "expanded", "", "expandedLabel", "collapsedLabel", NotificationMessage.NOTIF_KEY_SUB_TITLE, "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", "b", "()Z", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.z2, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsExpandoCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean expanded;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String expandedLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collapsedLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String subtitle;

    public EgdsExpandoCard(boolean z14, @NotNull String expandedLabel, @NotNull String collapsedLabel, String str) {
        Intrinsics.checkNotNullParameter(expandedLabel, "expandedLabel");
        Intrinsics.checkNotNullParameter(collapsedLabel, "collapsedLabel");
        this.expanded = z14;
        this.expandedLabel = expandedLabel;
        this.collapsedLabel = collapsedLabel;
        this.subtitle = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCollapsedLabel() {
        return this.collapsedLabel;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getExpanded() {
        return this.expanded;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getExpandedLabel() {
        return this.expandedLabel;
    }

    /* renamed from: d, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsExpandoCard)) {
            return false;
        }
        EgdsExpandoCard egdsExpandoCard = (EgdsExpandoCard) other;
        return this.expanded == egdsExpandoCard.expanded && Intrinsics.m123810e(this.expandedLabel, egdsExpandoCard.expandedLabel) && Intrinsics.m123810e(this.collapsedLabel, egdsExpandoCard.collapsedLabel) && Intrinsics.m123810e(this.subtitle, egdsExpandoCard.subtitle);
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.expanded) * 31) + this.expandedLabel.hashCode()) * 31) + this.collapsedLabel.hashCode()) * 31;
        String str = this.subtitle;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EgdsExpandoCard(expanded=" + this.expanded + ", expandedLabel=" + this.expandedLabel + ", collapsedLabel=" + this.collapsedLabel + ", subtitle=" + this.subtitle + ")";
    }
}
