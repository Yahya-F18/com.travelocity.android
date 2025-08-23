package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelStoryVideoData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u001c\u0010\r¨\u0006\u001f"}, m122960d2 = {"Lv12/u0;", "", "", "caption", "location", "Lv12/i;", "badge", "Lv12/e0;", "creator", "disclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lv12/i;Lv12/e0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv12/i;", "()Lv12/i;", "d", "Lv12/e0;", "()Lv12/e0;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v12.u0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TravelStoryOverlayData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String caption;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String location;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TravelStoryBadgeData badge;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TravelStoryCreatorData creator;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String disclaimer;

    public TravelStoryOverlayData(String str, String str2, TravelStoryBadgeData travelStoryBadgeData, @NotNull TravelStoryCreatorData creator, String str3) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.caption = str;
        this.location = str2;
        this.badge = travelStoryBadgeData;
        this.creator = creator;
        this.disclaimer = str3;
    }

    /* renamed from: a, reason: from getter */
    public final TravelStoryBadgeData getBadge() {
        return this.badge;
    }

    /* renamed from: b, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TravelStoryCreatorData getCreator() {
        return this.creator;
    }

    /* renamed from: d, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    /* renamed from: e, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelStoryOverlayData)) {
            return false;
        }
        TravelStoryOverlayData travelStoryOverlayData = (TravelStoryOverlayData) other;
        return Intrinsics.m123810e(this.caption, travelStoryOverlayData.caption) && Intrinsics.m123810e(this.location, travelStoryOverlayData.location) && Intrinsics.m123810e(this.badge, travelStoryOverlayData.badge) && Intrinsics.m123810e(this.creator, travelStoryOverlayData.creator) && Intrinsics.m123810e(this.disclaimer, travelStoryOverlayData.disclaimer);
    }

    public int hashCode() {
        String str = this.caption;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.location;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TravelStoryBadgeData travelStoryBadgeData = this.badge;
        int iHashCode3 = (((iHashCode2 + (travelStoryBadgeData == null ? 0 : travelStoryBadgeData.hashCode())) * 31) + this.creator.hashCode()) * 31;
        String str3 = this.disclaimer;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TravelStoryOverlayData(caption=" + this.caption + ", location=" + this.location + ", badge=" + this.badge + ", creator=" + this.creator + ", disclaimer=" + this.disclaimer + ")";
    }
}
