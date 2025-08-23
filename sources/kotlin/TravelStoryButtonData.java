package kotlin;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelStoryVideoData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0019\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lv12/j;", "", "", "primary", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/l;", "analytics", "actionResource", "iconToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lke/l;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "getAccessibility", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/l;", "()Lke/l;", "e", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v12.j, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TravelStoryButtonData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String actionResource;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String iconToken;

    public TravelStoryButtonData(String str, String str2, ClientSideAnalytics clientSideAnalytics, String str3, String str4) {
        this.primary = str;
        this.accessibility = str2;
        this.analytics = clientSideAnalytics;
        this.actionResource = str3;
        this.iconToken = str4;
    }

    /* renamed from: a, reason: from getter */
    public final String getActionResource() {
        return this.actionResource;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getIconToken() {
        return this.iconToken;
    }

    /* renamed from: d, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelStoryButtonData)) {
            return false;
        }
        TravelStoryButtonData travelStoryButtonData = (TravelStoryButtonData) other;
        return Intrinsics.m123810e(this.primary, travelStoryButtonData.primary) && Intrinsics.m123810e(this.accessibility, travelStoryButtonData.accessibility) && Intrinsics.m123810e(this.analytics, travelStoryButtonData.analytics) && Intrinsics.m123810e(this.actionResource, travelStoryButtonData.actionResource) && Intrinsics.m123810e(this.iconToken, travelStoryButtonData.iconToken);
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        String str3 = this.actionResource;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iconToken;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TravelStoryButtonData(primary=" + this.primary + ", accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", actionResource=" + this.actionResource + ", iconToken=" + this.iconToken + ")";
    }
}
